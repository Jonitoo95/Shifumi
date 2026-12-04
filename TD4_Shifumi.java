import java.util.Scanner;

public class TD4_Shifumi {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		String pierre, feuille, ciseau, symboleJoueur;
		int partie, choix, nb = 0, alea, nbsec = 1, scoreJoueur = 0, scoreOrdi = 0;
		Scanner masaisie = new Scanner(System.in);
		
		System.out.println("En combien de points se déroule la partie ? 3 ; 5 ; 10");
		partie = masaisie.nextInt();
		while (scoreJoueur < partie && scoreOrdi < partie)
		{
			System.out.println("Que souhaitez vous choisir ? 1 : Pierre ; 2 : Feuille ; 3 : Ciseau");
			choix = masaisie.nextInt();
			alea = (int)(Math.random()*3)+1;
			System.out.println("l'ordinateur réfléchit");
			Thread.sleep(nbsec*3);
			if (choix == 1) symboleJoueur = "¤";
			if (choix == 2) symboleJoueur = "__";
			if (choix == 3) symboleJoueur = ">";
		
			if (choix == alea)
			{
				System.out.println("Égalité !");
			}
			else if ((choix == 1 && alea == 3) || (choix == 2 && alea == 1) || (choix == 3 && alea == 2))
			{
				System.out.println("Vous gagnez la manche");
				scoreJoueur+=1;
			}
			else
			{
				System.out.println("L'ordinateur gagne la manche !");
				scoreOrdi+=1;
			}
		}
		
		System.out.println("La partie est terminée !");
		System.out.println("Le score du Joueur est "+scoreJoueur+" et le score de l'ordinateur est "+scoreOrdi );

	}

}