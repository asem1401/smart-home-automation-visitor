public class CostVisitor extends DeviceVisitor {
    private int total = 0;
    public int getTotal() {
        return total;
    }

    @Override
    public void visit(Light light) {
        System.out.println(light.name() + " visited");
        total += 50;
    }

    @Override
    public void visit(MusicSystem music) {
        System.out.println(music.name() + " visited");
        total += 100;
    }

    @Override
    public void visit(EnergySavingDecorator decorator) {
        System.out.println("energy saved");
        total += 20;
    }

    @Override
    public void visit(VoiceControlDecorator deco) {
        System.out.println("Voice added");
        total += 30;
    }
}