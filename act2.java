abstract class Objects {
    abstract void showShape();

    public void shape() {
        System.out.println("This is a shape.");
    }
}

class Sphere extends Objects {
    void showShape() {
        System.out.println("This is a sphere.");
    }
}

class Cuboid extends Objects {
    void showShape() {
        System.out.println("This is a cuboid.");
    }
}

class Prism extends Objects {
    void showShape(){
        System.out.println("This is a Prism");
    }
}

public class act2 {
    public static void main(String[] args) {
        Objects obj = new Sphere();
        obj.shape();
        obj.showShape();
        
        obj = new Cuboid();
        obj.shape();
        obj.showShape();
        
        obj = new Prism();
        obj.shape();
        obj.showShape();
    }
}