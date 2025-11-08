public abstract class DeviceDecorator implements Device {
    protected Device device;

    public DeviceDecorator(Device device) {
        this.device = device;
    }

    @Override
    public void on() {
        device.on();
    }

    @Override
    public void off() {
        device.off();
    }

    @Override
    public String name() {
        return device.name();
    }

    @Override
    public void accept(DeviceVisitor visitor) {
        device.accept(visitor);
    }
}