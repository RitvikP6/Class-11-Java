class HillStations{
    void location(){
        System.out.println("Location is: ");
    }
    void famousfor(){
        System.out.println("Famous For:");
    }
}

class Mannali extends HillStations{
    void location(){
        System.out.println("Manali is located in Himachal Pradesh.");
    }
    void famousfor(){
        System.out.println("It is famous for Hadimba Temple and adventure sports.");
    }
}

class Mussorie extends HillStations{
    void location(){
        System.out.println("Mussorie is located in Uttarakhand.");
    }
    void famousfor(){
        System.out.println("It is famous for educational institutions.");
    }
}

class Gulmarg extends HillStations{
    void location(){
        System.out.println("Gulmarg is located in Jammu and Kashmir.");
    }
    void famousfor(){
        System.out.println("It is famous for skiing and scenic beauty.");
    }
}

public class act1{
    public static void main(String[] args){
        
        HillStations A = new HillStations();
        HillStations B = new Mannali();
        HillStations C = new Mussorie();
        HillStations D = new Gulmarg();

        A.location();
        A.famousfor();

        B.location();
        B.famousfor();

        C.location();
        C.famousfor();

        D.location();
        D.famousfor();

    }
}