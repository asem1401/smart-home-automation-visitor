public class EnergySavingDecorator extends DeviceDecorator {

    public EnergySavingDecorator(Device device) {
        super(device);
    }

    @Override
    public void on() {
        System.out.println("[EnergySaving] Optimizing power for " + name());
        super.on();
    }

    @Override
    public void off() {
        System.out.println("[EnergySaving] Shutting down efficiently " + name());
        super.off();
    }

    @Override
    public void accept(DeviceVisitor visitor) {
        visitor.visit(this);
    }
}