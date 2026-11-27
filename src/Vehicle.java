public class Vehicle {

    int passengers, wheels, maxspeed, burnup;

    //declaram metoda, care calculeaza distanta parcursa
    //metoda primeste parametrul interval, care seteaza timpul
    //si nu returneaza nici o valoare (void)

    void distance(double interval) {
        double value = maxspeed * interval;
        System.out.println("Va parcurge o distanta egala cu " + value + " km.");
    } //distanta(double interval)
    //Vehicle class

    public static void main(String[] args) {

        Vehicle masina = new Vehicle();
        masina.passengers = 2;
        masina.wheels = 4;
        masina.maxspeed = 130;
        masina.burnup = 30;

        //alt exemplu al clasei Vehicle
        Vehicle autobuz =  new Vehicle();
        autobuz.passengers = 45;
        autobuz.wheels = 4;
        autobuz.maxspeed = 100;
        autobuz.burnup = 25;

        //calcularea traseului parcurs in 0.5 ore
        double time = 0.5;

        System.out.println("Automobilul cu " + masina.passengers + " pasageri");
        masina.distance(time);
        System.out.println("Autobuzul cu " + autobuz.passengers + " pasageri");
        autobuz.distance(time);
    }
}
