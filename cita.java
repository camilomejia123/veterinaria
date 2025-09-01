public class cita {
    String fecha;
    String hora;
    String motivo;
    mascota mascota;

    public cita(String fecha, String hora, String motivo, mascota mascota) {
        this.fecha = fecha;
        this.hora = hora;
        this.motivo = motivo;
        this.mascota = mascota;
    }    
    
    public String mostrarCita() {
        return "Cita programada para:  "+ mascota.nombre +"(" +mascota.tipo +")" + " el " + fecha + " a las " + hora + " por " + motivo;
    }

}
