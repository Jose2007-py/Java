package Semana_7.Proyecto;

import java.time.LocalDateTime;

public class Alerta {
    private String identificador;
    private String mensaje;
    private NivelSeveridad severidad;
    private LocalDateTime fecha;

    public Alerta(String identificador, String mensaje, NivelSeveridad severidad) {
        validarIdentificador(identificador);
        validarMensaje(mensaje);
        validarNivelSeveridad(severidad);
        this.fecha = LocalDateTime.now();

    }

    public String getIdentificador() {
        return identificador;
    }

    public String getMensaje() {
        return mensaje;
    }

    public NivelSeveridad getSeveridad() {
        return severidad;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

 private void  validarIdentificador(String identificador) {
        if(identificador==null || identificador.isBlank()){
            throw new IllegalArgumentException("El identificador es obligatorio");
        }
        this.identificador = identificador;
    }
   private void validarMensaje(String mensaje) {
        if(mensaje==null || mensaje.isBlank()){
            throw new IllegalArgumentException("El mensaje es obligatorio");
        }
        this.mensaje = mensaje;
    }
  private void validarNivelSeveridad(NivelSeveridad nivel){
        if(nivel==null){
            throw new IllegalArgumentException("El nivel es obligatorio");
        }
        this.severidad = nivel;
    }


}
