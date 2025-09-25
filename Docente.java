import java.util.*;

public class Docente extends Trabajador {
    private int aniosAntiguedad;
    private String gradoCientifico;

    public Docente(){
        super();
        aniosAntiguedad = 0;
        gradoCientifico = "";
    }
    public Docente(String nombre, String nit, String direccion, double salarioBase, int horasAusencias, int aniosAntiguedad, String gradoCientifico){
        super(nombre, nit, direccion, salarioBase, horasAusencias);
        this.aniosAntiguedad = aniosAntiguedad;
        this.gradoCientifico = gradoCientifico;
    }

    public int getAniosAntiguedad(){
        return aniosAntiguedad;
    }
    public void setAniosAntiguedad(int aniosAnt){
        this.aniosAntiguedad = aniosAnt;
    }
    public String getGradoCientifico(){
        return gradoCientifico;
    }
    public void setGradoCientifico(String gc){
        this.gradoCientifico = gc;
    }

    /*Calcula el plus por antigüedad del docente */
    public double plusAntiguedad(){
        double plus = 0.0;
        plus = Math.floor((double)aniosAntiguedad/5)*20;
        return plus;
    }

    public int plusGradoCientifico(){
        int plus = 0;
        if (gradoCientifico.equals("Master")){
            plus = 80;
        }
        if (gradoCientifico.equals("Doctor")){
            plus = 120;
        }
        return plus;
    }

    @Override
    public double calcularSalario(){
        double salarioBase = super.calcularSalario();
        double salarioFinal = salarioBase + plusAntiguedad() + plusGradoCientifico();
        return salarioFinal;
    }
    
}
