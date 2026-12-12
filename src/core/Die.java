package core;

import java.util.Observable;
import util.Randomizer;

@SuppressWarnings("deprecation")
public class Die extends Observable {
    private int faceValue = 1;

    public Die() {
        this.faceValue = 1;
    }

    public void roll() {
        this.faceValue = Randomizer.getInstance().getValue();
        setChanged();
        notifyObservers(this.faceValue);
    }

    public int getFaceValue() {
        return faceValue;
    }
}