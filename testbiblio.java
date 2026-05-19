public class testbiblio {
    public static void main(String[] args){
        biblio b=new biblio();

        b.ajouteouvrage("the fine print","lauren asher");
        b.ajouteouvrage("terms and conditions","lauren asher");
        b.ajouteouvrage("finals offer","lauren asher");
        b.ajouteouvrage("king of wrath","Ana huang");

        b.emprunte("2lau");
        b.emprunte("4ana");

        b.affichetous();
        b.afficheempruntes();
    }

}
