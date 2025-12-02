import java.util.ArrayList;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        ArrayList<Vehiculo> vehiculos =  new ArrayList<>();

        Coche c = new Coche(4,true,"Verde", 4);
        Moto m = new Moto(2, true, "Azul");
        Moto m2 = new Moto(2, true, "Verde", false);
        Conductor conductor = new Conductor(50, "Elías");


        vehiculos.add(c);
        vehiculos.add(m);
        vehiculos.add(m2);


        for (Vehiculo v : vehiculos){
            conductor.addVehiculos(v);
            v.setConductor(conductor);
            System.out.println(v.getConductor().getNombre());
        }

        System.out.println(conductor);
    }
}