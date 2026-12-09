package com.sist.board;

import java.util.*;
import java.util.List;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

import com.sist.dao.BoardDAO;
import com.sist.dao.BoardVO;

public class BoardMain extends JFrame implements ActionListener, MouseListener{
	BoardList bList=new BoardList();
	BoardInsert bInsert=new BoardInsert();
	BoardDetail bDetail=new BoardDetail();
	BoardUpdate bUpdate=new BoardUpdate();
	BoardDelete bDelete=new BoardDelete();
	
	CardLayout card=new CardLayout();
	
	//페이지
	int curpage=1;
	int totalpage=0;
	
	
	public BoardMain() {
		setLayout(card);
		add("LIST", bList);
		add("INSERT", bInsert);
		add("DETAIL", bDetail);
		add("UPDATE", bUpdate);
		add("DELETE", bDelete);
		
		listPrint();
		
		setSize(800, 640);
		setVisible(true);
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		bList.prevBtn.addActionListener(this);
		bList.nextBtn.addActionListener(this);
		bList.inBtn.addActionListener(this);
		bInsert.b2.addActionListener(this);
		bInsert.b1.addActionListener(this);
		
		bDetail.b1.addActionListener(this);
		bDetail.b2.addActionListener(this);
		bDetail.b3.addActionListener(this);
		
		bDelete.b1.addActionListener(this);
		bDelete.b2.addActionListener(this);
		
		bUpdate.b1.addActionListener(this);
		bUpdate.b2.addActionListener(this);
		
		bList.table.addMouseListener(this);
	}
	
	public void listPrint() {
		BoardDAO dao=BoardDAO.getInstance();
		
		for(int i=bList.model.getRowCount()-1;i>=0;i--) {
			bList.model.removeRow(i);
		}
		
		List<BoardVO> list=dao.boardList(curpage);
		
		totalpage=dao.boardTotalPage();
		
		for(BoardVO vo:list) {
			String[] data= {
					String.valueOf(vo.getNo()),
					vo.getSubject(),
					vo.getName(),
					vo.getRegdate().toString(),
					String.valueOf(vo.getHit())
			};
			bList.model.addRow(data);
		}
		bList.pageLa.setText(curpage+" page / "+totalpage+" pages");
	}
	
	@Override
	public void actionPerformed(ActionEvent e) {
		//이전 버튼
		if(e.getSource()==bList.prevBtn) {
			if(curpage>1) {
				curpage--;
				listPrint();
			}
		}
		//다음 버튼
		else if(e.getSource()==bList.nextBtn) {
			if(curpage<totalpage) {
				curpage++;
				listPrint();
			}
		}
		//글쓰기 버튼
		else if(e.getSource()==bList.inBtn) {
			bInsert.nameTf.setText("");
			bInsert.subTf.setText("");
			bInsert.ta.setText("");
			bInsert.pwdPf.setText("");
			card.show(getContentPane(), "INSERT");
		}
		//글쓰기 취소
		else if(e.getSource()==bInsert.b2) {
			card.show(getContentPane(), "LIST");
		}
		//글쓰기
		else if(e.getSource()==bInsert.b1) {
			String name=bInsert.nameTf.getText();
			if(name.trim().length()<1) {
				bInsert.nameTf.requestFocus();
				return;
			}
			String subject=bInsert.subTf.getText();
			if(subject.trim().length()<1) {
				bInsert.subTf.requestFocus();
				return;
			}
			String content=bInsert.ta.getText();
			if(content.trim().length()<1) {
				bInsert.ta.requestFocus();
				return;
			}
			String pwd=String.valueOf(bInsert.pwdPf.getPassword());
			if(pwd.trim().length()<1) {
				bInsert.pwdPf.requestFocus();
				return;
			}
			
			BoardVO vo=new BoardVO();
			vo.setName(name);
			vo.setSubject(subject);
			vo.setContent(content);
			vo.setPwd(pwd);
			
			BoardDAO dao=BoardDAO.getInstance();
			int result=dao.boardInsert(vo);
			
			if(result==0) {
				JOptionPane.showMessageDialog(this, "데이터 추가에 오류가 발생하였습니다.");
			}
			else {
				listPrint();
				card.show(getContentPane(), "LIST");
			}
		}
		//상세보기-목록
		else if(e.getSource()==bDetail.b3) {
			listPrint();
			card.show(getContentPane(), "LIST");
		}
		//상세보기-삭제
		else if(e.getSource()==bDetail.b2) {
			bDelete.pf.setText("");
			card.show(getContentPane(), "DELETE");
		}
		//상세보기-수정
		else if(e.getSource()==bDetail.b1) {
			String no=bDetail.no.getText();
			BoardDAO dao=BoardDAO.getInstance();
			BoardVO vo=dao.boardUpdateData(Integer.parseInt(no));
			
			bUpdate.nameTf.setText(vo.getName());
			bUpdate.subTf.setText(vo.getSubject());
			bUpdate.ta.setText(vo.getContent());
			bUpdate.pwdPf.setText("");
			//화면 이동
			card.show(getContentPane(), "UPDATE");
		}
		else if(e.getSource()==bDelete.b2) {
			listPrint();
			card.show(getContentPane(), "LIST");
		}
		else if(e.getSource()==bDelete.b1) {
			//비밀번호
			String pwd=String.valueOf(bDelete.pf.getPassword());
			if(pwd.trim().length()<1) {
				bDelete.pf.requestFocus();
				return;
			}
			//번호
			String no=bDetail.no.getText();
			
			//DAO연결
			BoardDAO dao=BoardDAO.getInstance();
			boolean bCheck=dao.boardDelete(Integer.parseInt(no), pwd);
			if(bCheck==true) {
				listPrint();
				card.show(getContentPane(), "LIST");
			}
			else {
				JOptionPane.showMessageDialog(this, "비밀번호가 틀립니다.");
				bDelete.pf.setText("");
				bDelete.pf.requestFocus();
			}
		}
		//UPDATE
		else if(e.getSource()==bUpdate.b2) {
			card.show(getContentPane(), "DETAIL");
		}
		else if(e.getSource()==bUpdate.b1) {
			String name=bUpdate.nameTf.getText();
			if(name.trim().length()<1) {
				bUpdate.nameTf.requestFocus();
				return;
			}
			String subject=bUpdate.subTf.getText();
			if(subject.trim().length()<1) {
				bUpdate.subTf.requestFocus();
				return;
			}
			String content=bUpdate.ta.getText();
			if(content.trim().length()<1) {
				bUpdate.ta.requestFocus();
				return;
			}
			String pwd=String.valueOf(bUpdate.pwdPf.getPassword());
			if(pwd.trim().length()<1) {
				bUpdate.pwdPf.requestFocus();
				return;
			}
			
			BoardVO vo=new BoardVO();
			vo.setName(name);
			vo.setSubject(subject);
			vo.setContent(content);
			vo.setPwd(pwd);
			vo.setNo(Integer.parseInt(bDetail.no.getText()));
			
			BoardDAO dao=BoardDAO.getInstance();
			boolean bCheck=dao.boardUpdate(vo);
			
			if(bCheck==true) {
				detailPrint(vo.getNo());
				card.show(getContentPane(), "DETAIL");
				
			}
			else {
				JOptionPane.showMessageDialog(this, "비밀번호가 틀립니다.");
				bUpdate.pwdPf.setText("");
				bUpdate.pwdPf.requestFocus();
			}
		}
	}
	
	public void detailPrint(int no) {
		BoardDAO dao=BoardDAO.getInstance();
		BoardVO vo=dao.boardDetailData(no);
		
		//BoardDetail에 출력
		bDetail.no.setText(String.valueOf(vo.getNo()));
		bDetail.name.setText(vo.getName());
		bDetail.sub.setText(vo.getSubject());
		bDetail.day.setText(vo.getRegdate().toString());
		bDetail.ta.setText(vo.getContent());
		bDetail.hit.setText(String.valueOf(vo.getHit()));
		
		card.show(getContentPane(), "DETAIL");
	}
	
	@Override
	public void mouseClicked(MouseEvent e) {
		if(e.getSource()==bList.table) {
			if(e.getClickCount()==2) {
				int row=bList.table.getSelectedRow();
				String no=bList.model.getValueAt(row, 0).toString();
				detailPrint(Integer.parseInt(no));
			}
		}
	}

	@Override
	public void mousePressed(MouseEvent e) {}

	@Override
	public void mouseReleased(MouseEvent e) {}

	@Override
	public void mouseEntered(MouseEvent e) {}

	@Override
	public void mouseExited(MouseEvent e) {}

	public static void main(String[] args) {
		try {
			UIManager.setLookAndFeel("com.jtattoo.plaf.mcwin.McWinLookAndFeel");
		}catch(Exception ex) {
			ex.printStackTrace();
		}
		new BoardMain();
	}
}
