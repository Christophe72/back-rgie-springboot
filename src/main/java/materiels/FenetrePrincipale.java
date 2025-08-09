package materiels;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class FenetrePrincipale   {

	public static void main(String[] args) {
		Alimentations alim=new Alimentations();	
		JFrame fenetre = new JFrame();
		fenetre.setTitle("Ma première fenêtre Java");
		fenetre.setSize(400, 100);
		fenetre.setLocationRelativeTo(null);
		fenetre.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		fenetre.setVisible(true);
		JPanel panneau = new JPanel();
		fenetre.add(panneau);
        JLabel etiquette = new JLabel(alim.toString());
        panneau.add(etiquette);
	}

}
