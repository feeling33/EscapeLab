package kr.marklab.escapelab;

import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;
import org.jetbrains.annotations.NotNull;
import kr.marklab.escapelab.dungeon.RoomBuilder;

public final class EscapeLabPlugin extends JavaPlugin {

    @Override
    public void onEnable() {
        getLogger().info("마크연구소 EscapeLab 플러그인이 활성화되었습니다.");
    }

    @Override
    public void onDisable() {
        getLogger().info("마크연구소 EscapeLab 플러그인이 종료되었습니다.");
    }

    @Override
    public boolean onCommand(
            @NotNull CommandSender sender,
            @NotNull Command command,
            @NotNull String label,
            @NotNull String[] args
    ) {
        if (!command.getName().equalsIgnoreCase("escapelab")) {
            return false;
        }

        if (!(sender instanceof Player player)) {
            sender.sendMessage("이 명령어는 게임 안에서 실행해 주세요.");
            return true;
        }

        World world = player.getWorld();

        int x = player.getLocation().getBlockX() + 20;
        int z = player.getLocation().getBlockZ();

        int y = world.getHighestBlockYAt(x, z);

        Location start = new Location(world, x, y + 1, z);

        RoomBuilder roomBuilder = new RoomBuilder();
        roomBuilder.buildStartRoom(start);

        player.sendMessage("§aEscapeLab 시작 방 생성!");

        return true;
    }

}