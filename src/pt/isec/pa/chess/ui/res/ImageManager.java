package pt.isec.pa.chess.ui.res;

import javafx.scene.image.Image;

import java.util.HashMap;

public class ImageManager {
    private ImageManager() {}
    private static final HashMap<String, Image> images = new HashMap<>();
    public static Image getImage(String filename) {
        Image image = images.get(filename);
        if (image == null)
            try (var is = ImageManager.class.getResourceAsStream("images/" + filename)) {
                if (is == null) return null;
                image = new Image(is);
                images.put(filename, image);
            } catch (Exception e) {
                return null;
            }
        return image;
    }

    public static Image getExternalImage(String filename) {
        Image image = images.get(filename);
        if (image == null)
            try {
                image = new Image(filename);
                images.put(filename,image);
            } catch (Exception e) {
                return null;
            }
        return image;
    }
    public static void purgeImage(String filename) { images.remove(filename); }
}
