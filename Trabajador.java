/*    
*Calcula la tarifa horaria del trabajador
*@return (double) con la tarifa horaria
*/
public class Trabajador {
    private String nombre;
    private String nit;
    private String direccion;
    protected double salarioBase;
    private int horasAusencias;

    public Trabajador(){
        nombre = " ";
        nit = "";
        direccion = "";
        salarioBase = 0.0;
        horasAusencias = 0;
    }
    public Trabajador (String nombre, String nit, String direccion, double salarioBase, int horasAusencias){
    this.nombre = nombre;
    this.nit = nit;
    this.direccion = direccion;
    this.salarioBase = salarioBase;
    this.horasAusencias = horasAusencias;
    }

    public String getNombre(){
        return nombre;
    }

    public void setNombre(String nombre){
        this.nombre = nombre;
    }
    public String getNIT(){
        return nit;
    }
    public void setNIT(String nit){
        this.nit = nit;
    }
    public String getdireccion(){
        return direccion;
    }
    public void setDireccion(String direccion){
        this.direccion = direccion;
    }
    public double getSalarioBase(){
        return salarioBase;
    }
    public void setSalarioB(double salarioBase){
        this.salarioBase = salarioBase;
    }
    public int getHoraAusencia(){
        return horasAusencias;
    }
    public void getHorasAusencia(int horasAusencias){
        this.horasAusencias = horasAusencias;
    }

    public double tarifaHoraria(){
        double tarifa = salarioBase/192;
        return tarifa;
    }

    public double descuentoPorAusencias(){
        double desc = tarifaHoraria() * horasAusencias;
        return desc;
    }
    public double calcularSalario(){
        double Salario = salarioBase - descuentoPorAusencias();
        return Salario;
    }
    @Override
    public String toString(){
        String info = "Nombre: " + nombre + 
                    "\nNIT: " + nit + 
                    "\nSalario Base: Q" + salarioBase +
                    "\nHoras de Ausencia: " + horasAusencias +
                    "\nTarifa Horaria: Q" + String.format("%.2f", tarifaHoraria()) +
                    "\nDescuento por Ausencias: Q" + String.format("%.2f", descuentoPorAusencias()) + 
                    "\nSalario Final: Q" + String.format("%.2f", calcularSalario());
    }
}
