public class App {
    public static void main(String[] args) throws Exception {
        int []numero=new int[12];
        int []cuadrado=new int[12];
        int []cubo=new int[12];
        
        for (int i=0;i<numero.length;i++){
            numero[i]=(int)(Math.random()*100)+1;
            cuadrado[i]=(int)Math.pow(numero[i], 2);
            cubo[i]=(int)Math.pow(numero[i], 3);
        }

        System.out.println("   n  |   n2   |   n3   ");
        System.out.println("------------------------");
        for (int i=0;i<numero.length;i++){
            System.out.printf("%4d  |%6d  |%8d  %n",numero[i], cuadrado[i],cubo[i]);
        }
    }
}
