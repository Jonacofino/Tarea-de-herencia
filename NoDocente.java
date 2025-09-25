public class NoDocente extends Trabajador {
    private int feriadosTrabajados;

    public NoDocente(){
        super();
        feriadosTrabajados = 0;
    }
    
    public NoDocente(String nombre, String nit, String direccion, double salarioBase, int horasAusencias, int feriadosTrabajados){
        super(nombre, nit, direccion, salarioBase, horasAusencias);
        this.feriadosTrabajados = feriadosTrabajados;
    }

    public int getFeriadosTrabajados(){
        return feriadosTrabajados;
    }
    
    public void setFeriadosTrabajados(int feriadosTrabajados){
        this.feriadosTrabajados = feriadosTrabajados;
    }

    public double extraPorFeriados(){
        double extra = feriadosTrabajados * tarifaHoraria() * 8 * 1.5;
        return extra;
    }
    
    @Override
    public double calcularSalario(){
        double salario = salarioBase - descuentoPorAusencias() + extraPorFeriados();
        return salario;
    }
    
    @Override
    public String toString(){
        String info = super.toString() + // Incluye la info del trabajador
                     "\nFeriados Trabajados: " + feriadosTrabajados + 
                     "\nExtra por Feriados: Q" + String.format("%.2f", extraPorFeriados()) + 
                     "\nSalario Final con Extra: Q" + String.format("%.2f", calcularSalario());
        return info;
    }
}
