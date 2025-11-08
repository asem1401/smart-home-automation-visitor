public class Light implements Device {
    private String name;

    public Light(String name) {
        this.name = name;
    }

    @Override
    public void on() {
        System.out.println(name + " light is ON");
    }

    @Override
    public void off() {
        System.out.println(name + " light is OFF");
    }

    @Override
    public void accept(DeviceVisitor visitor) {
        visitor.visit(this);
    }

    @Override
    public String name() {
        return "Light(" + name + ")";
    }
}