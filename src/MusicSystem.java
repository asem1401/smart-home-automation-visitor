public class MusicSystem implements Device {
    private final String place;

    public MusicSystem(String place) {
        this.place = place;
    }

    @Override
    public String name() {
        return "MusicSystem(" + place + ")";
    }

    @Override
    public void on() {
        System.out.println(name() + " PLAYING");
    }

    @Override
    public void off() {
        System.out.println(name() + " STOPPED");
    }

    @Override
    public void accept(DeviceVisitor visitor) {
        visitor.visit(this);
    }
}