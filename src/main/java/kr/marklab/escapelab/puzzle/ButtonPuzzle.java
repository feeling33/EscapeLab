package kr.marklab.escapelab.puzzle;

import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;

public class ButtonPuzzle {

    private final Location buttonLocation;
    private final Location doorLocation;

    private boolean solved = false;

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

    public boolean isSolved() {
        return solved;
    }

    public void setSolved(boolean solved) {
        this.solved = solved;
    }

    public void solve() {

        if (solved) {
            return;
        }

        World world = doorLocation.getWorld();

        if (world == null) {
            return;
        }

        world.getBlockAt(doorLocation).setType(Material.AIR);
        world.getBlockAt(doorLocation.clone().add(0, 1, 0)).setType(Material.AIR);

        solved = true;
    }
}