package com.sist.client;

import java.io.*;
import java.util.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class ClientMainFrame extends JFrame implements ActionListener{
	MenuPanel mp=new MenuPanel();
	ControllerPanel cp=new ControllerPanel();
	
	public ClientMainFrame() {
		setLayout(null);//직접 배치
		mp.setBounds(10, 15, 800, 50);add(mp);
		cp.setBounds(10, 75, 820, 570);add(cp);
		
		setSize(850, 700);
		setVisible(true);
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		
		mp.b1.addActionListener(this);
		mp.b2.addActionListener(this);
		mp.b3.addActionListener(this);
		mp.b4.addActionListener(this);
		
//		login.cancelBtn.addActionListener(this);
//		login.joinBtn.addActionListener(this);
//		login.loginBtn.addActionListener(this);
	}
	
	
	public static void main(String[] args) {
		try {
			UIManager.setLookAndFeel("com.jtattoo.plaf.mcwin.McWinLookAndFeel");
		}catch(Exception ex) {
			ex.printStackTrace();
		}
		new ClientMainFrame();
	}


	@Override
	public void actionPerformed(ActionEvent e) {
		if(e.getSource()==mp.b1) {
			cp.cardChange("HOME");
		}
		else if(e.getSource()==mp.b2) {
			cp.cardChange("JOIN");
		}
		else if(e.getSource()==mp.b3) {
			cp.cardChange("FOODFIND");
		}
		else if(e.getSource()==mp.b4) {
			cp.cardChange("RECIPE");
		}
//		//로그인 후 화면 이동
//		else if(e.getSource()==login.joinBtn) {
//			login.setVisible(false);
//			setVisible(true);
//			cp.cardChange("JOIN");
//		}
//		//로그인 화면 종료
//		else if(e.getSource()==login.cancelBtn) {
//			System.exit(0);
//		}
	}
}
