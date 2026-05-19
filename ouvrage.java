public class ouvrage {
    private String titre;
    private  String auteur;
    private String code;
    private int c=1;

    public ouvrage(String titre,String auteur){
        this.titre=titre;
        this.auteur=auteur;

        String T;
        if(auteur.length()>3 ){
            T=auteur.substring(0,3);
        } else if (auteur.length()<3 ) {
            T=auteur;

        }else{
            T="?";

        }


       this.code=c+T;
        c++;

    }
    public String getCode(){
        return code;

    }

    public String toString(){
        return titre+"---"+code;

    }
}
