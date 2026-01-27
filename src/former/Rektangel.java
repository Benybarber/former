package former;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author benba02
 */
public class Rektangel extends Form {
    private int bas;
    private int höjd;
    private boolean fylld;
    private int startx;
    private int starty;
    public Rektangel(int x, int y, int bas, int höjd, boolean fylld){
        super(x, y);
        this.bas=bas;
        this.höjd=höjd;
        this.fylld=fylld;
    }
    public void Draw(){
        System.out.println("Vi ritar en rektangel");
    }
    
    public String whatAmI(){
        return "rektangel";      
    }
}
