public abstract class DeviceDecorator implements Device {
    protected final Device device;
    protected DeviceDecorator(Device device) { this.device = device; }
    @Override public String name() { return device.name(); }
    @Override public void on()     { device.on(); }
    @Override public void off()    { device.off(); }
}