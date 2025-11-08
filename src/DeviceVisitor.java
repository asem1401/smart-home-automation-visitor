public abstract class DeviceVisitor {
    public abstract void visit(Light light);
    public abstract void visit(MusicSystem music);
    public abstract void visit(EnergySavingDecorator decorator);
    public abstract void visit(VoiceControlDecorator decorator);
}