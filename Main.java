class Hillstations{
    void location(){
        System.out.println("Location is:");
    }

    void famousfor(){
        System.out.println("Famous for:");
    }
}
class Manali extends Hillstations{
    void location(){
        System.out.println("Manali is in Himachap pradesh");
    }
        void famousfor(){
            System.out.println("it is famous for Hadimba Temple");

        
    }
}


class Mussoorie extends Hillstations {
    void location() {
        System.out.println("Mussoorie in Uttatakhand ");
    }
    void famousfor() {
        System.out.println("it is famous for Educational");
    }

}

class Gulmarg extends Hillstations {
    void location() {
        System.out.println("Gulmarg in J&K");
    }

    void famousfor() {
        System.out.println("it is famous for Skiing");
    }

}
class Main{
    public static void main(String args[]){
        Hillstations A = new Hillstations();
        Hillstations M = new Manali();
        Hillstations Mu = new Mussoorie();
        Hillstations G = new Gulmarg();

        A.location();
        A.famousfor();

        M.location();
        M.famousfor();

        Mu.location();
        Mu.famousfor();

        G.location();
        G.famousfor();
    }
}



