package com.example.cursosweb.model;

/** Curso tal como lo devuelve el servicio web (incluye inscritos y lugares disponibles). */
public class Curso {

    private Long id;
    private String nombre;
    private String descripcion;
    private String instructor;
    private int cupo;
    private long inscritos;
    private long cuposDisponibles;

    public Curso() {
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public String getInstructor() { return instructor; }
    public void setInstructor(String instructor) { this.instructor = instructor; }

    public int getCupo() { return cupo; }
    public void setCupo(int cupo) { this.cupo = cupo; }

    public long getInscritos() { return inscritos; }
    public void setInscritos(long inscritos) { this.inscritos = inscritos; }

    public long getCuposDisponibles() { return cuposDisponibles; }
    public void setCuposDisponibles(long cuposDisponibles) { this.cuposDisponibles = cuposDisponibles; }

    /** ¿Ya no queda ningún lugar? */
    public boolean isLleno() {
        return cuposDisponibles <= 0;
    }

    /** Quedan pocos lugares: una cuarta parte del cupo o menos (pero todavía hay). */
    public boolean isPocosLugares() {
        return !isLleno() && cuposDisponibles * 4 <= cupo;
    }

    /** Porcentaje del cupo ya ocupado (0 a 100), para dibujar la barra de lugares. */
    public int getPorcentajeOcupado() {
        if (cupo <= 0) {
            return 0;
        }
        return (int) Math.min(100, inscritos * 100 / cupo);
    }
}
