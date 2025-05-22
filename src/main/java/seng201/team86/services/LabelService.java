package seng201.team86.services;

import java.util.HashMap;

import javafx.scene.control.Label;
import javafx.scene.paint.Color;

/**
 * used for holding all the vaarious FXML labels in the race scene
 * Basically a very fancy dictionary
 */

public class LabelService {
    private final HashMap<String, Label> labelKey;

    public LabelService() {
        labelKey = new HashMap<String, Label>();
    }

    public LabelService addLabel(Label label, String key) {
        this.labelKey.put(key, label);
        return this;
    }

    public Label getLabel(String key) {
        Label label = labelKey.get(key);
        if (label == null){
            throw new RuntimeException(String.format("Label \"%s\" does not exist", key));
        }
        return labelKey.get(key);
    }

    public LabelService updateLabelText(String key, String text) {
        getLabel(key).setText(text);
        return this;
    }

    public LabelService setOpacity(String key, double opacity) {
        getLabel(key).setOpacity(opacity);
        return this;
    }

    public LabelService setFill(String key, Color color) {
        getLabel(key).setTextFill(color);
        return this;
    }

    public LabelService toFront(String key){
        getLabel(key).toFront();
        return this;
    }
}
