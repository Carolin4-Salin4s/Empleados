public class Hija{

    protected int bono;
    int total;

    //Contructor
    public Hija(String nombre; int salario, int bono){
        //llamar contructor del Padre
        super(nombre,salario);

        //constructor Hija
        this.bono=bono;
    }
    @Override
    public void calcularSalario(){
        total=salario+bono;
        System.out.println("Nombre: "+nombre);
        System.out.println("Salario: "+salario);
        System.out.println("Bono: "+bono);
        System.out.println("Total: "+total);
    }
}