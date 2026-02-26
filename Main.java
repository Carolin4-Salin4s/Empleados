public class Main{
    public static void main(String[] args){
        Padre padre = new Padre("Carlos",2000,150);
        padre.calcularSalario();
        System.out.println("-------------------------");
        Hija hija = new Hija("Juan",20000,200);
        hija.calcularSalario();
    }
}