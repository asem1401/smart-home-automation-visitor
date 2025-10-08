public class Light implements Device {
    private final String room;
    public Light(String room) { this.room = room; }
    @Override public String name() { return "Light(" + room + ")"; }
    @Override public void on()  { System.out.println(name() + " ON"); }
    @Override public void off() { System.out.println(name() + " OFF"); }
}