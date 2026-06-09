public class Main  {
    public static void main(String[] args) {
    Lutador l[] = new Lutador[6];

        l[0] = new Lutador("Pretty Boy", 31, "França", "Masculino", 68.9f, 1.75f, 11, 2, 1);

        l[1] = new Lutador("Putscript", 29, "Brasil", "Masculino", 57.8f, 1.68f, 14, 2, 3 );

        l[2] = new Lutador("Snapschadow", 35, "EUA", "Masculino", 80.9f, 1.65f, 12, 2, 1 );

        l[3] = new Lutador("Dead Code", 28, "Austrália", "Masculino", 81.6f, 1.93f, 13, 0, 2 );

        l[4] = new Lutador("UdoCobol", 37, "Brasil", "Masculino", 119.3f, 1.70f, 5, 4, 3 );

        l[5] = new Lutador("Nerdaart", 30, "EUA", "Masculino", 105.7f, 1.81f, 12, 2, 4 );

        System.out.println(" ");
        l[0].status();
        System.out.println(" ");
         l[1].status();
        System.out.println(" ");
         l[2].status();
        System.out.println(" ");
         l[3].status();
        System.out.println(" ");
         l[4].status();
        System.out.println(" ");
         l[5].status();

         Luta Uec1=new Luta ();
         Uec1.marcarLuta(l[0], l [1]);
         Uec1.lutar();
         l[1].status();



    }}