package former;

import java.awt.Color;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author benba02
 */
public abstract class Form {

    protected int xpos;
    protected int ypos;
  

    public Form(int xpos, int ypos) {
        this.xpos=xpos;
        this.ypos=ypos;
    }
    
    public int getXpos(){
       return xpos; 
    }
    
    public int getYpos(){
        return ypos;
    }
    
    

    
}
