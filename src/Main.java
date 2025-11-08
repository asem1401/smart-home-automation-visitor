public class Main {
    public static void main(String[] args) {
        Device light = new EnergySavingDecorator(new Light("Living Room"));
        Device music = new VoiceControlDecorator(new MusicSystem("Bedroom"));

        CostVisitor visitor = new CostVisitor();

        light.accept(visitor);
        music.accept(visitor);

        System.out.println("Total price: " + visitor.getTotal());
    }
}