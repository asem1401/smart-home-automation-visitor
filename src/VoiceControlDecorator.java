public class VoiceControlDecorator extends DeviceDecorator {

    public VoiceControlDecorator(Device device) {
        super(device);
    }

    public void voiceCommand(String command) {
        System.out.println("[VoiceControl] Command: " + command + " -> " + name());
    }

    @Override
    public void on() {
        System.out.println("[VoiceControl] Turning ON " + name());
        super.on();
    }

    @Override
    public void off() {
        System.out.println("[VoiceControl] Turning OFF " + name());
        super.off();
    }

    @Override
    public void accept(DeviceVisitor visitor) {
        visitor.visit(this);
        super.accept(visitor);
    }
}