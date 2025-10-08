public class Main {
    public static void main(String[] args) {

        Device baseLight = new Light("Living Room");
        Device baseMusic = new MusicSystem("Hall");


        VoiceControlDecorator voiceLight = new VoiceControlDecorator(baseLight);
        Device smartLight = new EnergySavingDecorator(voiceLight); // итоговый свет

        EnergySavingDecorator ecoMusic = new EnergySavingDecorator(baseMusic);
        VoiceControlDecorator voiceMusic = new VoiceControlDecorator(ecoMusic);
        Device smartMusic = voiceMusic;


        voiceLight.voiceCommand("turn on light");
        voiceMusic.voiceCommand("play favorite song");


        SmartHomeFacade home = new SmartHomeFacade(smartLight, smartMusic);
        home.startPartyMode();
        home.activateNightMode();
        home.leaveHome();
    }
}