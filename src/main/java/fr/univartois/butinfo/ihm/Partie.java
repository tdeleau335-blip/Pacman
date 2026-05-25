package fr.univartois.butinfo.ihm;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import javafx.fxml.FXMLLoader;

public class Partie {
	private Player player;
	private boolean statue;
	private List<Ghost> ghosts= new ArrayList<>();
	public boolean getStatue() {
		return statue;
	}
	private static final int NB_GHOSTS = 4;

	public void setStatue(boolean statue) {
		this.statue=statue;
	}
	
	private PacManController controller;
	private GameMap map;
	
public GameMap getMap() {
		return map;
	}

	public static int getNbGhosts() {
		return NB_GHOSTS;
	}

	public void initGame() {
		map=GameMapFactory.createMapWithRegularIntermediateWall(36, 28);
		controller.setMap(map);
		ghosts.clear();
		String[] colors = {"red", "pink", "blue", "orange"};
		for (int i = 0; i < NB_GHOSTS; i++) {
			Ghost ghost = new Ghost(colors[i], this);
			ghosts.add(ghost);
			controller.addCharacter(ghost); // à adapter (voir ci-dessous)
		}
		player = new Player(this);
		controller.addCharacter(player);
		controller.animate();
	}

	public void setController(PacManController controller) {
		
		this.controller=controller;
		
	}

	public void mooveUp(AbstractCharacter  player){
		int newRow=player.getRow()-1;
		int col=player.getColumn();
		if(map.isOnMap(newRow, col) && map.get(newRow, col).isEmpty()){
			player.setPosition(newRow,col);
		}
	}

	public void mooveDown(AbstractCharacter  player){
		int newRow=player.getRow()+1;
		int col=player.getColumn();
		if(map.isOnMap(newRow, col) && map.get(newRow, col).isEmpty()){
			player.setPosition(newRow,col);
		}
	}

	public void mooveRight(AbstractCharacter  player){
		int row=player.getRow();
		int newCol=player.getColumn()+1;
		if(map.isOnMap(row, newCol) && map.get(row, newCol).isEmpty()){
			player.setPosition(row,newCol);
		}
	}

	public void mooveLeft(AbstractCharacter  player){
		int row=player.getRow();
		int newCol=player.getColumn()-1;
		if(map.isOnMap(row, newCol) && map.get(row, newCol).isEmpty()){
			player.setPosition(row,newCol);
		}
	}

	public void playerToUp(){
	mooveUp(player);
	}
	public void playerToDown(){
	mooveDown(player);
	}
	public void playerToRight(){
	mooveRight(player);
	}
	public void playerToLeft(){
	mooveLeft(player);
	}

	public void moveGhosts() {
		for (Ghost ghost : ghosts) {
			ghost.moveRandomly(player);
		}
	}
}



