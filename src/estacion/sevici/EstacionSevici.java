package estacion.sevici;

public interface EstacionSevici {

    //string nombre de la estacion, basica, consultable

    String getNombre();

    //Integer numero total de bornetas de la estacion, basica, consultable

    Integer getBornetas();

    //Integer numero de bornetas vacias, basica, consultable, mutable

    Integer getBornetasVacias();
    void setBornetasVacias(Integer bornetasVacias);

    //Integer numero de bicicletas disponibles, derivada, consultable

    Integer getBicisDisponibles();

    //Double latitud, basica, consultable

    Double getLatitud();

    //Double longitud, basica, consultable

    Double getLongitud();


}
