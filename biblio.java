import java.util.Scanner;

public class biblio {
    private String [] lesouvrages;
    private String [] ouvragesEmpruntes;

    private int nbrouvrage=0;
    private int nbrempruntes=0;


   public biblio(int taille){
        Scanner input= new Scanner(System.in);
        System.out.println("donner la taille:");
        taille=input.nextInt();

        lesouvrages=new String[taille];
        ouvragesEmpruntes=new String[taille];

    }
    public void ajouteouvrage(String titre,String auteur){

        if(taille<=nbrouvrage)
            System.out.println("votre biblio est");
        else{
            taille ouvrage[brouvrage]=new ouvrage(titre, auteur);
            nbrouvrage++;
        }

    }
    public void affichetous(){
        for(int i=0;i<nbrouvrage;i++){
            System.out.println(lesouvrages[i]);
        }

    }
    public void afficheempruntes()
    {
        for (int i=0;i<nbrempruntes;i++){
            System.out.println(ouvragesEmpruntes[i]);
        }

    }
    public ouvrage get(String code)
    {
        for (int i=0;i<nbrouvrage;i++){
            if(lesouvrages[i].getcode().equals(code){
                return lesouvrages[i];
            }else{
                return null;
            }

        }

    }

    public boolean estEmprunte( ouvrage o)
    {
        for(int i=0;i<nbrempruntes;i++)
        {
            if(ouvragesEmpruntes[i]==o){
                return true;
            }
        }
        return false;

    }

    public void emprunte(String code){
       ouvragesEmpruntes[nbrempruntes]=o;
       nbrempruntes++;


    }



}
