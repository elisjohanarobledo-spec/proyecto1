
package cpacheco.proyecto2;

import javax.swing.JOptionPane;


public class Proyecto2 {

    public static void main(String[] args) {
     //tipo de dato y variable
   int x,y;
  
   // se asigna un valor a cada variable 
        
       x=2;
       y=4;
       
       
      // imprim
       boolean condition = true;
  
        System.out.println(x>y);
        System.out.println(x<y);
        System.out.println(x>=y);
        System.out.println(x<=y);
        System.out.println(x==y);
       
        

        
    String nombre="chala";
     String apellido="chala";
     
     System.out.println( nombre==apellido);
     
     int a,b,c,d;
     
     a=10; b=1; c=10; d=8;
     
     System.out.println(a>b || c>d);
     System.out.println(a>b && c<d);
     
     String Usuario,Contrasena;
     
     Usuario="elis";
     Contrasena="chala";
     
      JOptionPane.showInputDialog(null,"ingrese su Usuario");
      JOptionPane.showInputDialog(null,"ingrese su Contrasena");
     
     
     String Usuario2;
     String contrasena2;
     
Usuario2 = (JOptionPane.showInputDialog(null,"ingrese su usuario2"));
contrasena2 = (JOptionPane.showInputDialog(null,"ingrese su contrasena2"));

        JOptionPane.showMessageDialog(null, Usuario.equals(Usuario2)&& Contrasena.equals(contrasena2));
     
     
    if ( Usuario.equals(Usuario2)&& Contrasena.equals(contrasena2)||Usuario.equals(Usuario2)&& Contrasena.equals(contrasena2))
        
    {
    
    JOptionPane.showMessageDialog(null,"Bienvenida Señora  Usuario:"+ Usuario2);
    
    }  
       
    else 
        
    {
            
            
    JOptionPane.showMessageDialog(null, "Usuario o Contrasena incorrecta ");      
            
         } 
    
    
                
    }
}
