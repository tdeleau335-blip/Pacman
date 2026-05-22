/**
 * Ce logiciel est distribué à des fins éducatives.
 *
 * Il est fourni "tel quel", sans garantie d'aucune sorte, explicite
 * ou implicite, notamment sans garantie de qualité marchande, d'adéquation
 * à un usage particulier et d'absence de contrefaçon.
 * En aucun cas, les auteurs ou titulaires du droit d'auteur ne seront
 * responsables de tout dommage, réclamation ou autre responsabilité, que ce
 * soit dans le cadre d'un contrat, d'un délit ou autre, en provenance de,
 * consécutif à ou en relation avec le logiciel ou son utilisation, ou avec
 * d'autres éléments du logiciel.
 *
 * (c) 2022-2026 Romain Wallon - Université d'Artois.
 * Tous droits réservés.
 */

package fr.univartois.butinfo.ihm;

import java.net.URL;
import java.util.List;
import java.util.NoSuchElementException;

import javafx.beans.binding.Bindings;
import javafx.beans.property.IntegerProperty;
import javafx.beans.value.ChangeListener;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.RowConstraints;

import java.util.Random;

public class PacManController {
	private static final Random RANDOM=new Random();
	private int hauteur=36;
	private int lageur=28;
	private ImageView[][] carte;
	ImageView printPlayer; 
	String img1="/fr/univartois/butinfo/ihm/images/wall.png";
	String img2="/fr/univartois/butinfo/ihm/images/path.png";
	
	public void getHauteur(int hauteur) {
		this.hauteur=hauteur;
	}
	public void getLageur(int lageur) {
		this.lageur=lageur;
	}
	
	Random r = new Random();
	public int gethauteur() {
		return hauteur;
	}
	
	public void sethauteur(int hauteur) {
		this.hauteur=hauteur;
	}
	
	public int getlageur() {
		return lageur;
	}
	
	public void setlageur(int lageur) {
		this.lageur=lageur;
	}
	
	private Image loadImage(String imagename) {
	    try {
	        URL url = getClass().getResource("images/" + imagename + ".png");
	        return new Image(url.toExternalForm(), 16, 16, true, true);

	    } catch (NullPointerException | IllegalArgumentException e) {
	        throw new NoSuchElementException("Could not load image", e);
	    }
	}

    public void setMap(GameMap map ) {
    	
		int height=map.getHeight();
		int width=map.getWidth();
		for(int y=0;y<width;y++) {
    		GameGrid1.getColumnConstraints().add(new ColumnConstraints(16));
    	}
		carte= new ImageView[height][width];
		for(int i=0;i<height;i++) {
			GameGrid1.getRowConstraints().add(new RowConstraints(16));
			for(int j=0;j<width;j++) {
		    	

				Tile tile = map.get(i,j);
				ImageView tuile=new ImageView();
				tuile.setImage(loadImage(tile.getContent().getName()));
				tuile.imageProperty().bind(
					    Bindings.createObjectBinding(() -> loadImage(tile.getContent().getName()),
					                                 tile.getContentProperty())  // ferme createObjectBinding
					); 
				carte[i][j]=tuile;
				GameGrid.add(tuile, j, i);
			}
		}
				
    }
    @FXML
    private GridPane GameGrid;
    @FXML
    private GridPane GameGrid1;
    @FXML
    private Label Lifeindicator;
    
	private Partie partie;

    @FXML
    void Restart(ActionEvent event) {
    	
    }
    
	@FXML
    void initialize() {
		
	}
	public void setPartie(Partie partie) {
		this.partie=partie;
		
	}
	

	public void linkPlayerGridPane(Player joueur, ImageView printPlayer) {
		IntegerProperty col = joueur.getColumnPropitie(); 
		IntegerProperty row = joueur.getRowPropitie();    
		col.addListener((column, oldCollumn, newCollumn) -> {
		
			GridPane.setColumnIndex(printPlayer, (Integer) newCollumn);
		});
		row.addListener((rows, oldRow, newRow) -> {
			GridPane.setRowIndex(printPlayer, (Integer) newRow);
		});
	    
	   
	}
	
	
	public void addCharacter(Player player) {
		List<Tile> list=partie.getMap().getEmptyTiles();
		Tile tile = list.get(RANDOM.nextInt(list.size()));
		player.setPosition(tile.getRow(),tile.getColumn());
		ImageView playerView=new ImageView();
		playerView.setImage(loadImage(player.getName()));
		GameGrid1.add(playerView, tile.getColumn(), tile.getRow());
		

		
	}
    
    
}
