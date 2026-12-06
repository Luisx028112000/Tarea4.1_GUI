package principal;

public class ProcesarDatos {

    private String matricula;
    private String nombres;
    private String apellidos;
    private String cuatrimestre;
    private boolean guardado = false;

    public void capturarDatos(String matricula, String nombres, String apellidos, String cuatrimestre) {
        this.matricula = matricula.trim();
        this.nombres = nombres.trim();
        this.apellidos = apellidos.trim();
        this.cuatrimestre = cuatrimestre.trim();
        this.guardado = true;
    }

    public String presentarDatos() {
        if (!guardado) {
            return "Primero debes llenar los campos y presionar 'Capturar'.";
        }
        return "Matrícula: " + matricula + "\n"
             + "Nombres: " + nombres + "\n"
             + "Apellidos: " + apellidos + "\n"
             + "Cuatrimestre cursado: " + cuatrimestre;
    }
}