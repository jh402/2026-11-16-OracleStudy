package com.sist.client;

import java.net.*;
import java.util.*;
import java.util.List;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.LineBorder;
import javax.swing.table.*;

import com.sist.vo.*;
import com.sist.dao.*;
import com.sist.commons.*;

public class HomePanel extends JPanel implements ActionListener, MouseListener{
	ControllerPanel cp;
	JPanel pan=new JPanel();
	JButton b1, b2;
	JLabel la=new JLabel("0 page / 0 pages");
	JLabel[] imgs=new JLabel[12];
	FoodDAO dao=FoodDAO.getInstance();
	
	private int curpage=1;
	private int totalpage=0;
	
	JTable table;
	DefaultTableModel model;
	TableColumn column;
	JLabel titleLa=new JLabel("인기 맛집 Top10", JLabel.CENTER);
	
	public HomePanel(ControllerPanel cp) {
		this.cp=cp;
		
		setLayout(null);
		pan.setLayout(new GridLayout(3, 4, 5, 5));
		pan.setBounds(20, 15, 550, 500);
		
		add(pan);
		b1=new JButton("이전");
		b2=new JButton("다음");
		
		JPanel p=new JPanel();
		p.add(b1);p.add(la);p.add(b2);
		p.setBounds(20, 530, 550, 35);
		add(p);
		
		//인기 순위
		String[] col= {"", "업체명", "조회수"};
		Object[][] row=new Object[0][3];
		model=new DefaultTableModel(row, col) {
			//편집 방지
			@Override
			public boolean isCellEditable(int row, int column) {
				return false;
			}
			//이미지 출력
			@Override
			public Class<?> getColumnClass(int columnIndex) {
				return getValueAt(0, columnIndex).getClass();
			}
		};
		
		table=new JTable(model);
		table.getTableHeader().setReorderingAllowed(false);
		table.getTableHeader().setResizingAllowed(false);
		table.setRowHeight(38);
		JScrollPane js=new JScrollPane(table);
		
		for(int i=0;i<col.length;i++) {
			column=table.getColumnModel().getColumn(i);
			if(i==0) {
				column.setPreferredWidth(100);
			}
			else if(i==1) {
				column.setPreferredWidth(200);
			}
			else if(i==2) {
				column.setPreferredWidth(80);
			}
		}
		titleLa.setBounds(580, 15, 230, 45);
		titleLa.setFont(new Font("맑은 고딕", Font.BOLD, 25));
		add(titleLa);
		
		js.setBounds(580, 70, 230, 450);
		add(js);
		
		b1.addActionListener(this);
		b2.addActionListener(this);
		
		print();
	}
	//이미지 초기화
	public void init() {
		for(int i=0;i<imgs.length;i++) {
			imgs[i]=new JLabel("");
		}
		pan.removeAll();//전체 삭제
		pan.validate();//재배치
	}
	//이미지 출력
	public void print() {
		totalpage=dao.foodTotalPage();
		//DB read
		List<FoodVO> list=dao.foodListData(curpage);
		for(int i=0;i<list.size();i++) {
			FoodVO vo=list.get(i);
			try {
				URI uri=new URI("https://www.menupan.com"+vo.getPoster());
				URL url=uri.toURL();
				
				Image image=ImageChange.getImage(new ImageIcon(url), 130, 180);
				imgs[i]=new JLabel(new ImageIcon(image));
				imgs[i].setToolTipText(vo.getName()+" ("+vo.getNo()+")");
				pan.add(imgs[i]);
				imgs[i].addMouseListener(this);
			}catch(Exception e) {
				e.printStackTrace();
			}
		}
		la.setText(curpage+" page / "+totalpage+" pages");
		topPrint();
	}
	
	public void topPrint() {
		//테이블
		for(int i=model.getRowCount()-1;i>=0;i--) {
			model.removeRow(i);
		}
		
		List<FoodVO> tList=dao.foodTop10();
		for(FoodVO vo:tList) {
			try {
				URI uri=new URI("https://www.menupan.com"+vo.getPoster());
				URL url=uri.toURL();
				
				Image image=ImageChange.getImage(new ImageIcon(url), 35, 35);
				Object[] data= {
						new ImageIcon(image),
						vo.getName(),
						vo.getHit()
				};
				model.addRow(data);
			}catch(Exception e) {
				e.printStackTrace();
			}
		}
	}
	
	@Override
	public void mouseClicked(MouseEvent e) {
		for(int i=0;i<imgs.length;i++) {
			if(e.getSource()==imgs[i]) {
				if(e.getClickCount()==2) {
					String no=imgs[i].getToolTipText();
					no=no.substring(no.lastIndexOf("(")+1, no.lastIndexOf(")"));
					FoodVO vo=dao.foodDetailData(Integer.parseInt(no));
					cp.fdp.detailPrint(1, vo);
					//상세보기
					cp.card.show(cp, "FOODDETAIL");
				}
			}
		}
	}
	@Override
	public void mousePressed(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}
	@Override
	public void mouseReleased(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}
	@Override
	public void mouseEntered(MouseEvent e) {
		for(int i=0;i<imgs.length;i++) {
			if(e.getSource()==imgs[i]) {
				imgs[i].setBorder(new LineBorder(Color.green, 5));
			}
		}
	}
	@Override
	public void mouseExited(MouseEvent e) {
		for(int i=0;i<imgs.length;i++) {
			if(e.getSource()==imgs[i]) {
				imgs[i].setBorder(new LineBorder(null));
			}
		}
		
	}
	@Override
	public void actionPerformed(ActionEvent e) {
		if(e.getSource()==b1) {
			if(curpage>1) {
				curpage--;
				init();
				print();
			}
		}
		else if(e.getSource()==b2) {
			if(curpage<totalpage) {
				curpage++;
				init();
				print();
			}
		}
	}
}
