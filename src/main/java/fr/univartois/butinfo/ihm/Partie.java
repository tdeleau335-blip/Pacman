package fr.univartois.butinfo.ihm;

import java.util.Random;

import javafx.fxml.FXMLLoader;

public class Partie {
	private Player player;
	private boolean statue;
	
	public boolean getStatue() {
		return statue;
	}
	
	public void setStatue(boolean statue) {
		this.statue=statue;
	}
	
	private PacManController controller;
	private GameMap map;
	
public GameMap getMap() {
		return map;
	}


	public void initGame() {
		map=GameMapFactory.createMapWithRegularIntermediateWall(36, 28);
		controller.setMap(map);
		player = new Player(this);
		controller.addCharacter(player);
	}

	public void setController(PacManController controller) {
		
		this.controller=controller;
		
	}
	
}
