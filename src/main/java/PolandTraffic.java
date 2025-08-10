public class PolandTraffic implements CentralTraffic {

    @Override
    public void greenGo() {
        System.out.println("Zielone światło: Możesz jechać teraz!");
        // Additional logic for green light can be added here
    }

    @Override
    public void redStop() {
        System.out.println("Czerwone światło: Proszę zatrzymać pojazd!");
        // Additional logic for red light can be added here
    }

    @Override
    public void yellowCaution() {
        System.out.println("Żółte światło: Proszę zwolnić i przygotować się do zatrzymania!");
        // Additional logic for yellow light can be added here
    }

}
