public class main
static void main(){
    Mascota m1 = new Mascota("Rex", "Perro", "3", "8.5");
    Mascota m2 = new Mascota("Michi", "Gato", "5", "6.5");



    m1.mostrarInfo();
    m2.mostrarInfo();

    m1.comer();
    m1.banarse();


    System.out.println("Peso actual: "+ m1.getPeso());
    m1.setPeso (9.0);
    System.out.println("Nuevo peso: " + m1.getPeso());


}