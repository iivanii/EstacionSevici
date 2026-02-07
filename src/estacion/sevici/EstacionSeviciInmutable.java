package estacion.sevici;

public record EstacionSeviciInmutable(String nombre, Integer bornetas, Integer bornetasVacias, 
    Double latitud, Double longitud) implements EstacionSevici {

    public String getNombre() {
        return nombre;
    }

    public Integer getBornetas() {
        return bornetas;
    }

    
    public Integer getBornetasVacias() {
        return bornetasVacias;
    }

    
    public void setBornetasVacias(Integer newbornetasVacias) {
        throw new UnsupportedOperationException();
    }

    public Integer getBicisDisponibles() {
        Integer bicisDisponibles = bornetas - bornetasVacias;
        return bicisDisponibles;
    }


    public Double getLatitud() {
        return latitud;
    }

    public Double getLongitud() {
        return latitud;
    }

    public String getCoordenadas(Double longitud, Double latitud){
        String coordenadas="(" + latitud.toString() + ", " + longitud.toString() + ")";
        return coordenadas;

    }

    public String toString() {
        return nombre + ": " + "Bornetas: " + bornetas + " " + "Bornetas vacias: " + bornetasVacias + " " +
        "Bicis Disponibles: " + getBicisDisponibles() + " " + getCoordenadas(longitud, latitud);
    }


}
