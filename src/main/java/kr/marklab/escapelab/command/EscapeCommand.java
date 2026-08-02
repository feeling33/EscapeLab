package kr.marklab.escapelab.command;

import kr.marklab.escapelab.dungeon.DungeonManager;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

/**
 * EscapeLab 명령어 처리
 *
 * /escapelab
 * /escapelab reset
 * /escapelab tp
 */
public class EscapeCommand implements CommandExecutor {

    @Override
    public boolean onCommand(
            CommandSender sender,
            Command command,
            String label,
            String[] args) {

        if (!(sender instanceof Player player)) {
            sender.sendMessage("플레이어만 사용할 수 있습니다.");
            return true;
        }

        DungeonManager dungeon = DungeonManager.getInstance();

        // /escapelab
        if (args.length == 0) {
            dungeon.create(player);
            player.sendMessage("§a테스트 방을 생성했습니다.");
            return true;
        }

        switch (args[0].toLowerCase()) {

            case "reset":
                dungeon.reset(player);
                player.sendMessage("§a테스트 월드를 초기화했습니다.");
                return true;

            case "tp":
                dungeon.teleport(player);
                player.sendMessage("§a테스트 방으로 이동했습니다.");
                return true;

            default:
                player.sendMessage("§c사용법");
                player.sendMessage("§7/escapelab");
                player.sendMessage("§7/escapelab reset");
                player.sendMessage("§7/escapelab tp");
                return true;
        }
    }
}