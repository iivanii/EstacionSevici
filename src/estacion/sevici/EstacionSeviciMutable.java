package estacion.sevici;

public class EstacionSeviciMutable implements EstacionSevici{

    private String nombre;
    private Integer bornetas;
    private Integer bornetasVacias;
    
    private Double latitud;
    private Double longitud;

    public EstacionSeviciMutable(String nombre, Integer bornetas, Integer bornetasVacias, 
        Double latitud, Double longitud){
        
        super();
        this.nombre = nombre;
        this.bornetas = bornetas;
        this.bornetasVacias = bornetasVacias;
        this.latitud= latitud;
        this.longitud = longitud;
    }


    


    public String getNombre(){
        return nombre;
    }



    public Integer getBornetas(){
        return bornetas;
    }


    public Integer getBornetasVacias(){
        return bornetasVacias;
    }

    public void setBornetasVacias(Integer newBornetasVacias){
        this.bornetasVacias = newBornetasVacias;
    }

    public Integer getBicisDisponibles(){
        Integer bicisDisponibles = bornetas - bornetasVacias;
        return bicisDisponibles;
    }

    public Double getLatitud(){
        return latitud;
    }


    public Double getLongitud(){
        return longitud;
    } 

    public String getCoordenadas(Double latitud, Double longitud){
        String coordenadas="(" + latitud.toString() + ", " + longitud.toString() + ")";
        return coordenadas;
    }

    public String toString() {
        return nombre + ": " + "Bornetas: " + bornetas + " " + "Bornetas vacias: " + bornetasVacias + " " +
        "Bicis Disponibles: " + getBicisDisponibles() + " " + getCoordenadas(latitud, longitud);
    }

    
   

}
