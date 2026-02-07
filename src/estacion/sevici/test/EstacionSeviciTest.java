package estacion.sevici.test;


import estacion.sevici.EstacionSeviciInmutable;
import estacion.sevici.EstacionSeviciMutable;



public class EstacionSeviciTest {
    public static void main(String[] args) {

        EstacionSeviciMutable e1 = new EstacionSeviciMutable("E1", 12, 0, 13.23, 56.2);
        EstacionSeviciInmutable e2 = new EstacionSeviciInmutable("E2", 11, 11, 762.98, 923.08);

        System.out.println(e1);
        System.out.println(e2);
}
}
