class SevenWonders{
    void location(){
        System.out.println("Location is:");
    }

    void famousfor(){
        System.out.println("Famous For:");
    }
}

class TajMahal extends SevenWonders{
    void location(){
        System.out.println("Taj Mahal is located in Agra, Uttar Pradesh, India.");
    }

    void famousfor(){
        System.out.println("It is famous for its beautiful architecture and romantic history.");
    }
}

class GreatWall extends SevenWonders{
    void location(){
        System.out.println("Great Wall of China is located in Northern China.");
    }

    void famousfor(){
        System.out.println("It is famous for being the longest man-made structure in the world.");
    }
}

class MachuPicchu extends SevenWonders{
    void location(){
        System.out.println("Machu Picchu is located in Peru.");
    }

    void famousfor(){
        System.out.println("It is famous for its ancient Incan ruins.");
    }
}

class ChristTheRedeemer extends SevenWonders{
    void location(){
        System.out.println("Christ the Redeemer is located in Rio de Janeiro, Brazil.");
    }

    void famousfor(){
        System.out.println("It is famous for its giant statue of Jesus Christ.");
    }
}

class Petra extends SevenWonders{
    void location(){
        System.out.println("Petra is located in Jordan.");
    }

    void famousfor(){
        System.out.println("It is famous for its rock-cut architecture.");
    }
}

class ChichenItza extends SevenWonders{
    void location(){
        System.out.println("Chichen Itza is located in Mexico.");
    }

    void famousfor(){
        System.out.println("It is famous for its Mayan pyramids and temples.");
    }
}

class Colosseum extends SevenWonders{
    void location(){
        System.out.println("Colosseum is located in Rome, Italy.");
    }

    void famousfor(){
        System.out.println("It is famous as the largest ancient amphitheater.");
    }
}

public class act3{
    public static void main(String[] args){

        SevenWonders A = new SevenWonders();
        SevenWonders B = new TajMahal();
        SevenWonders C = new GreatWall();
        SevenWonders D = new MachuPicchu();
        SevenWonders E = new ChristTheRedeemer();
        SevenWonders F = new Petra();
        SevenWonders G = new ChichenItza();
        SevenWonders H = new Colosseum();

        A.location();
        A.famousfor();

        B.location();
        B.famousfor();

        C.location();
        C.famousfor();

        D.location();
        D.famousfor();

        E.location();
        E.famousfor();

        F.location();
        F.famousfor();

        G.location();
        G.famousfor();

        H.location();
        H.famousfor();
    }
}