package kr.marklab.escapelab;

import kr.marklab.escapelab.command.EscapeCommand;
import kr.marklab.escapelab.listener.PuzzleListener;
import org.bukkit.command.PluginCommand;
import org.bukkit.plugin.java.JavaPlugin;

/**
 * EscapeLab 플러그인 메인 클래스
 */
public final class EscapeLabPlugin extends JavaPlugin {

    @Override
    public void onEnable() {

        getLogger().info("=================================");
        getLogger().info(" EscapeLab 플러그인 활성화");
        getLogger().info("=================================");

        registerCommands();
        registerListeners();
    }

    @Override
    public void onDisable() {

        getLogger().info("=================================");
        getLogger().info(" EscapeLab 플러그인 비활성화");
        getLogger().info("=================================");
    }

    /**
     * 명령어 등록
     */
    private void registerCommands() {

        PluginCommand command = getCommand("escapelab");

        if (command == null) {
            getLogger().severe("plugin.yml에 escapelab 명령어가 없습니다.");
            return;
        }

        command.setExecutor(new EscapeCommand());
    }

    /**
     * 이벤트 리스너 등록
     */
    private void registerListeners() {

        getServer().getPluginManager().registerEvents(
                new PuzzleListener(),
                this);
    }
}