/* Implementing different types of Access Modifiers */
class Box{
    public int pub = 1;
    protected int pro = 2;
    int def = 3;
    private int pri = 4;
    public void showall(){
        System.out.println(pub + "," + pro + "," + def + "," + pri );
    }
}

class SubBox extends Box{
    void showsub(){
        System.out.println(pub + "," + pro + "," + def ); /* Private cannot be accessed */
    }
}

public class Main_3 {
    public static void main(String[] args){
        Box b = new Box();
        SubBox s = new SubBox();
        b.showall();
        s.showsub();
        System.out.println(b.pub + "," + b.pro + "," + b.def ); /* Private cannot be accessed */
    }
    
}
