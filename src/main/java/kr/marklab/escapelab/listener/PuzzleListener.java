package kr.marklab.escapelab.listener;

import kr.marklab.escapelab.dungeon.DungeonManager;
import kr.marklab.escapelab.puzzle.ButtonPuzzle;
import org.bukkit.Location;
import org.bukkit.block.Block;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;

/**
 * 퍼즐 관련 이벤트 처리
 */
public class PuzzleListener implements Listener {

    @EventHandler
    public void onButtonPress(PlayerInteractEvent event) {

        // 우클릭이 아니면 종료
        if (event.getAction() != Action.RIGHT_CLICK_BLOCK) {
            return;
        }

        Block block = event.getClickedBlock();

        if (block == null) {
            return;
        }

        Location clicked = block.getLocation();

        // 등록된 모든 버튼 퍼즐 검사
        for (ButtonPuzzle puzzle : DungeonManager.getInstance().getPuzzles()) {

            if (puzzle.getButtonLocation().equals(clicked)) {

                puzzle.solve();

                event.getPlayer().sendMessage("§a문이 열렸습니다!");

                break;
            }
        }
    }
}