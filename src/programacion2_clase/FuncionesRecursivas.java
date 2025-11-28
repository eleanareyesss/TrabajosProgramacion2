
package programacion2_clase;


public class FuncionesRecursivas {
    
    public static void main(String[] args) {
        int base=5;
        int fila=1;
        int col=1;
        piramide(base, fila, col);
    }
    
    public static int sumaUP(int num){
        if(num>=1)
            return sumaUP(num-1)+num;
        return 0;
    }
    private static int sumaDOWN(int num, int total){
        if(num>=1)
            return sumaDOWN(num-1, total+num);
        return total;
    }        
    public static int sumaDOWN(int num){
        return sumaDOWN(num, 0);
    }       
      
    private static boolean esPalindromo(String palabra, int posInicio, int posFin){
        if(posFin>=posInicio){
            if(palabra.charAt(posInicio)==palabra.charAt(posFin))
                return esPalindromo(palabra, posInicio+1, posFin-1);
        return false;
        }
        return true;
    }
    public static boolean esPalindromo(String palabra){
        return esPalindromo(palabra, 0, palabra.length()-1);
    } 
    
    public static void piramide(int base, int fila, int col){
       if(fila<=base){
           if(col<=fila){
               System.out.print("*");
               piramide(base, fila, col+1);
           }else{
               System.out.println("");
               piramide(base, fila+1, 1);

           }
       } 
    }
            
}
