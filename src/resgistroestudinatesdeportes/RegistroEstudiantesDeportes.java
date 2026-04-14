package resgistroestudinatesdeportes;
import javax.swing.JOptionPane;

//@SuppressWarnings("unused")
public class RegistroEstudiantesDeportes {

  
    public static void main(String[] args) {
        // TODO code application logic here
        int estudiantes = 29;
        int contadorNinguno=0;
        int contadorBaloncesto=0;
        int contadorFutbol=0;
        int contadorPatinaje=0;
        double estaturaEstudiantesBaloncesto=0;
        
        for (int i=0;i<estudiantes;i++){
            String menu="""
                        Seleccione su deporte
                        1.Baloncesto
                        2.Futbol
                        3.Patinaje
                        4.Ninguno
                        5.Finalizar""";
            int option=Integer.parseInt(JOptionPane.showInputDialog(null,menu,"Uts deportes",JOptionPane.QUESTION_MESSAGE));
            if (option==1){
                contadorBaloncesto++;
                double estatura = Double.parseDouble(JOptionPane.showInputDialog("Indique su estatura en metros ej(1.80)",JOptionPane.QUESTION_MESSAGE));
                estaturaEstudiantesBaloncesto+=estatura;
            }
            else if (option==2){
                contadorFutbol++;
            }
            else if (option==3){
                contadorPatinaje++;
            }
            else if (option==4){
                contadorNinguno++;
            }
            else if (option==5){
                break;
            }
            else{
                JOptionPane.showMessageDialog(null,"Opcion no valida");
                i--;
            }
        }
        
        double promedioEstaturaBaloncesto = estaturaEstudiantesBaloncesto / contadorBaloncesto;
        int totalEstudiantes = contadorBaloncesto + contadorFutbol + contadorPatinaje + contadorNinguno;
        String deporteMasSeleccionado;
        if (contadorBaloncesto > contadorFutbol) {
            deporteMasSeleccionado = "Baloncesto";
        } else if (contadorFutbol > contadorBaloncesto) {
            deporteMasSeleccionado = "Futbol";
        } else {
            deporteMasSeleccionado = "Empate entre Baloncesto y Futbol";
        }
        
        String resultados="Baloncesto: "+contadorBaloncesto+"\n"+"Estatura promedio: "+promedioEstaturaBaloncesto+"\n"+"Futbol: "+contadorFutbol+"\n"+"Patinaje: "+contadorPatinaje+"\n"+"Ninguno: "+contadorNinguno+"\n"+"Deporte mas seleccionado: "+deporteMasSeleccionado+"\n"+"Total de Estudiantes: "+totalEstudiantes;
            JOptionPane.showMessageDialog(null,resultados,"Uts deportes",JOptionPane.WARNING_MESSAGE);
    }
}