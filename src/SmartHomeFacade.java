public class SmartHomeFacade {
    private final Device light;
    private final Device music;

    public SmartHomeFacade(Device light, Device music) {
        this.light = light;
        this.music = music;
    }

    public void startPartyMode() {
        System.out.println("\n=== Party Mode ===");
        light.on();
        music.on();
    }

    public void activateNightMode() {
        System.out.println("\n=== Night Mode ===");
        music.off();
        light.off();
    }

    public void leaveHome() {
        System.out.println("\n=== Leave Home ===");
        light.off();
        music.off();
    }
}