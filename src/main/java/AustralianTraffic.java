public class AustralianTraffic implements CentralTraffic {
    public static void main(String[] args) {
        AustralianTraffic traffic = new AustralianTraffic();
        traffic.greenGo();
        traffic.redStop();
        traffic.yellowCaution();

        PolandTraffic polandTraffic = new PolandTraffic();
        polandTraffic.greenGo();
        polandTraffic.redStop();
        polandTraffic.yellowCaution();

    }
    @Override
    public void greenGo() {
        System.out.println("Green light: You can go now!");
        // Additional logic for green light can be added here
    }

    @Override
    public void redStop() {
        System.out.println("Red light: Please stop your vehicle!");
        // Additional logic for red light can be added here
    }

    @Override
    public void yellowCaution() {
        System.out.println("Yellow light: Please slow down and prepare to stop!");
        // Additional logic for yellow light can be added here
    }
}
