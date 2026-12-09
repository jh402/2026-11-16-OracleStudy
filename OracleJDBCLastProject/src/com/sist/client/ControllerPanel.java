package com.sist.client;

import java.awt.CardLayout;
import java.awt.Color;
import javax.swing.*;


public class ControllerPanel extends JPanel{
	HomePanel hp;
	FoodDetailPanel fdp;
	FoodFindPanel ffp;
	RecipePanel rp;
	RecipeDetailPanel rdp;
	JoinPanel jp;
	LoginPanel lp;
	
	CardLayout card=new CardLayout();
	
	public ControllerPanel() {
		setLayout(card);
		lp=new LoginPanel(this);
		add("LOGIN", lp);
		
		hp=new HomePanel(this);
		add("HOME", hp);
		
		fdp=new FoodDetailPanel(this);
		add("FOODDETAIL", fdp);
		
		ffp=new FoodFindPanel(this);
		add("FOODFIND",ffp);
		
		rp=new RecipePanel(this);
		add("RECIPE", rp);
		
		rdp=new RecipeDetailPanel(this);
		add("RECIPEDETAIL", rdp);
		
		jp=new JoinPanel(this);
		add("JOIN", jp);
	}
	public void cardChange(String type) {
		card.show(this, type);
	}
}
