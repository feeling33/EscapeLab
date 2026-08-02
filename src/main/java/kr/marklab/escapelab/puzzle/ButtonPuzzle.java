package kr.marklab.escapelab.puzzle;

import org.bukkit.Location;

public class ButtonPuzzle {

    private final Location buttonLocation;
    private final Location doorLocation;

    public ButtonPuzzle(Location buttonLocation, Location doorLocation) {
        this.buttonLocation = buttonLocation;
        this.doorLocation = doorLocation;
    }

    public Location getButtonLocation() {
        return buttonLocation;
    }

    public Location getDoorLocation() {
        return doorLocation;
    }
}