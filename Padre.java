public class Padre{

    protected String nombre;
    protected int salario;

    public Padre(String nombre, int salario){
        this.nombre=nombre;
        this.salario=salario;
    }

    //Metodo del Padre
    public void mostrarInfo(){
        System.out.println("Nombre: "+this.nombre);
        System.out.println("Salario: "+this.salario);
    }
}