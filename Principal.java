public class Principal {
    private static Scanner scanner = new Scanner(System.in);
    private static ArrayList<Trabajador> trabajadores = new ArrayList<>();

    public static void main(String[] args) {
        int opcion;
        
        do {
            mostrarMenu();
            opcion = leerOpcion();
            
            switch (opcion) {
                case 1:
                    registrarDocente();
                    return;
                case 2:
                    registrarNoDocente();
                    return;
                case 3:
                    mostrarTodosTrabajadores();
                    return;
                case 4:
                    System.out.println("Saliendo del programa...");
                    return;
                default:
                    System.out.println("Opción inválida.");
                    return;
            }
            
        } while (opcion != 4);
        
        scanner.close();
    }
    
    private static void mostrarMenu() {
        System.out.println("\n--- MENÚ ---");
        System.out.println("1. Registrar Docente");
        System.out.println("2. Registrar No Docente");
        System.out.println("3. Mostrar trabajadores");
        System.out.println("4. Salir");
        System.out.print("Opción: ");
    }
    
    private static int leerOpcion() {
        try {
            int opcion = Integer.parseInt(scanner.nextLine());
            return opcion;
        } catch (NumberFormatException e) {
            return -1;
        }
    }
    
    private static void registrarDocente() {
        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();
        
        System.out.print("NIT: ");
        String nit = scanner.nextLine();
        
        System.out.print("Dirección: ");
        String direccion = scanner.nextLine();
        
        System.out.print("Salario Base: ");
        double salarioBase = Double.parseDouble(scanner.nextLine());
        
        System.out.print("Horas de Ausencias: ");
        int horasAusencias = Integer.parseInt(scanner.nextLine());
        
        System.out.print("Años de Antigüedad: ");
        int aniosAntiguedad = Integer.parseInt(scanner.nextLine());
        
        System.out.print("Grado Científico (Ninguno/Master/Doctor): ");
        String gradoCientifico = scanner.nextLine();
        
        Docente docente = new Docente(nombre, nit, direccion, salarioBase, horasAusencias, aniosAntiguedad, gradoCientifico);
        trabajadores.add(docente);
    }
    
    private static void registrarNoDocente() {
        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();
        
        System.out.print("NIT: ");
        String direccion = scanner.nextLine();
        
        System.out.print("Dirección: ");
        String direccion = scanner.nextLine();
        
        System.out.print("Salario Base: ");
        double salarioBase = Double.parseDouble(scanner.nextLine());
        
        System.out.print("Horas de Ausencias: ");
        int horasAusencias = Integer.parseInt(scanner.nextLine());
        
        System.out.print("Feriados Trabajados: ");
        int feriadosTrabajados = Integer.parseInt(scanner.nextLine());
        
        NoDocente noDocente = new NoDocente(nombre, nit, direccion, salarioBase, horasAusencias, feriadosTrabajados);
        trabajadores.add(noDocente);
    }
    
    private static void mostrarTodosTrabajadores() {
        if (trabajadores.isEmpty()) {
            System.out.println("No hay trabajadores registrados.");
            return;
        }
        
        for (int i = 0; i < trabajadores.size(); i++) {
            System.out.println("\nTrabajador " + (i + 1) + ":");
            System.out.println(trabajadores.get(i).toString());
        }
    }
}