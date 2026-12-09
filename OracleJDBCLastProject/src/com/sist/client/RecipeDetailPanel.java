package com.sist.client;

import java.awt.*;
import java.awt.event.*;
import java.net.URI;
import java.net.URL;

import javax.swing.*;

import com.sist.commons.ImageChange;
import com.sist.dao.*;
import com.sist.vo.*;

public class RecipeDetailPanel extends JPanel
implements ActionListener{
     JLabel poster;
     JLabel titleLa,chefLa,linkLa;
     JLabel title,chef,link;
     JLabel themeLa;
     JButton b1,b2,b3;
     int mode=0;
     ControllerPanel cp;
     
     public RecipeDetailPanel(ControllerPanel cp){
    	 this.cp=cp;
    	 setLayout(null);
    	 
    	 poster=new JLabel("");
    	 poster.setBounds(20, 20, 300, 500);
    	 add(poster);
    	 
    	 titleLa=new JLabel("제목");
    	 title=new JLabel();
    	 
    	 titleLa.setBounds(330, 20, 80, 30);
    	 title.setBounds(415, 20, 250, 30);
    	 add(titleLa);add(title);
    	 
    	 chefLa=new JLabel("셰프");
    	 chef=new JLabel();
    	 chefLa.setBounds(330, 55, 80, 30);
    	 chef.setBounds(415, 55, 250, 30);
    	 add(chefLa);add(chef);
    	 
    	 linkLa=new JLabel("링크");
    	 link=new JLabel();
    	 
    	 linkLa.setBounds(330, 90, 80, 30);
    	 link.setBounds(415, 90, 350, 30);
    	 add(linkLa);add(link);
    	 
    	 b1=new JButton("찜하기");
    	 b2=new JButton("예약하기");
    	 b3=new JButton("목록");
    	 
    	 JPanel p=new JPanel();
    	 p.add(b1);p.add(b2);p.add(b3);
    	 p.setBounds(330, 525, 435, 35);
    	 add(p);
    	 
    	 b3.addActionListener(this);
     }
     //mode: 어떤 화면인지
     public void detailPrint(int mode, RecipeVO vo) {
    	 this.mode=mode;
    	 try {
    		 URI uri=new URI(vo.getPoster());
    		 URL url=uri.toURL();
    		 Image img=ImageChange.getImage(new ImageIcon(url), 300, 500);
    		 
    		 poster.setIcon(new ImageIcon(img));
    		 title.setText(vo.getTitle());
    		 chef.setText(vo.getChef());
    		 link.setText(vo.getLink());
    	}catch(Exception e) {
  			e.printStackTrace();
  		}
     }
      
	  @Override
	  public void actionPerformed(ActionEvent e) {
		  if(e.getSource()==b3) {
			  cp.hp.topPrint();
			  cp.card.show(cp, "RECIPE");
		  }
		
	  }
}