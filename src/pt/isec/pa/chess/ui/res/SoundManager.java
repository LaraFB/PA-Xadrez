package pt.isec.pa.chess.ui.res;

import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.util.Duration;
import java.util.List;

public class SoundManager {
    private SoundManager() {}

    private static MediaPlayer mp;
    private static boolean soundOn = true;

    public static void setSoundOnOff(boolean on) {
        soundOn = on;
    }
    public static boolean isSoundOn() {
        return soundOn;
    }

    public static boolean play(String filename) {
        if (!soundOn) return false;
        try {
            var url = SoundManager.class.getResource("sounds/" + filename);
            if (url == null) return false;
            Media music = new Media(url.toExternalForm());
            stop();
            mp = new MediaPlayer(music);
            mp.setStartTime(Duration.ZERO);
            mp.setStopTime(music.getDuration());
            mp.setAutoPlay(true);

        } catch (Exception e) {
            return false;
        }
        return true;
    }
    public static void playSoundSequence(List<String> sounds, int i) {
        if (i >= sounds.size())
            return;

        var url = SoundManager.class.getResource("sounds/" + sounds.get(i));
        if (url == null) {
            playSoundSequence(sounds, i + 1);
            return;
        }
        Media media =new Media(url.toExternalForm());
        mp = new MediaPlayer(media);
        mp.setOnReady(() -> {
            mp.setStopTime(media.getDuration());
            mp.play();
        });

        mp.setOnEndOfMedia(() -> {
            mp.dispose();
            playSoundSequence(sounds, i + 1);
        });
    }

    public static boolean isPlaying() {
        return mp != null && mp.getStatus() == MediaPlayer.Status.PLAYING;
    }

    public static void stop() {
        if (mp != null && mp.getStatus() == MediaPlayer.Status.PLAYING) {
            mp.stop();
            mp.dispose();
        }
    }
}