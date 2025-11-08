public interface Device {
    void on();
    void off();
    void accept(DeviceVisitor visitor);
    String name();
}