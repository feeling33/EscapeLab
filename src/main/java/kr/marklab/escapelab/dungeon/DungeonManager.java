package kr.marklab.escapelab.dungeon;

import kr.marklab.escapelab.puzzle.ButtonPuzzle;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.WorldCreator;
import org.bukkit.entity.Player;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

/**
 * EscapeLab 던전 전체를 관리하는 클래스
 *
 * 역할
 * 1. 테스트 월드 생성 및 초기화
 * 2. 시작 방 생성
 * 3. 플레이어 이동
 * 4. 퍼즐 등록 및 관리
 */
public class DungeonManager {

    /** 테스트 월드 이름 */
    private static final String WORLD_NAME = "escapelab_dev";

    /** 시작 방 좌표 */
    private static final int START_X = 100;
    private static final int START_Y = -60;
    private static final int START_Z = 100;

    /** 싱글톤 */
    private static final DungeonManager instance = new DungeonManager();

    public static DungeonManager getInstance() {
        return instance;
    }

    private DungeonManager() {
    }

    /** 방 생성기 */
    private final RoomBuilder roomBuilder = new RoomBuilder();

    /** 현재 등록된 퍼즐 */
    private final List<ButtonPuzzle> puzzles = new ArrayList<>();

    /**
     * 테스트 월드를 가져온다.
     * 없으면 새로 생성한다.
     */
    public World getDungeonWorld() {

        World world = Bukkit.getWorld(WORLD_NAME);

        if (world == null) {
            world = Bukkit.createWorld(new WorldCreator(WORLD_NAME));
        }

        return world;
    }

    /**
     * 테스트 월드를 삭제 후 새로 생성한다.
     */
    public World resetDungeonWorld() {

        World world = Bukkit.getWorld(WORLD_NAME);

        if (world != null) {

            File folder = world.getWorldFolder();

            Bukkit.unloadWorld(world, false);

            deleteFolder(folder);
        }

        return Bukkit.createWorld(new WorldCreator(WORLD_NAME));
    }

    /**
     * 시작 방 생성
     */
    public void create(Player player) {

        World world = getDungeonWorld();

        Location start = new Location(
                world,
                START_X,
                START_Y,
                START_Z);

        clearPuzzles();

        roomBuilder.buildStartRoom(start);

        teleport(player);
    }

    /**
     * 테스트 월드를 초기화한 뒤 시작 방 생성
     */
    public void reset(Player player) {

        // 플레이어를 기본 월드로 잠시 이동
        World defaultWorld = Bukkit.getWorlds().get(0);

        player.teleport(defaultWorld.getSpawnLocation());

        World world = resetDungeonWorld();

        Location start = new Location(
                world,
                START_X,
                START_Y,
                START_Z);

        clearPuzzles();

        roomBuilder.buildStartRoom(start);

        teleport(player);
    }

    /**
     * 테스트 방으로 이동
     */
    public void teleport(Player player) {

        World world = getDungeonWorld();

        Location location = new Location(
                world,
                START_X + 5.5,
                START_Y + 1,
                START_Z + 5.5);

        player.teleport(location);
    }

    /**
     * 퍼즐 등록
     */
    public void registerPuzzle(ButtonPuzzle puzzle) {
        puzzles.add(puzzle);
    }

    /**
     * 퍼즐 목록 반환
     */
    public List<ButtonPuzzle> getPuzzles() {
        return puzzles;
    }

    /**
     * 퍼즐 목록 초기화
     */
    public void clearPuzzles() {
        puzzles.clear();
    }

    /**
     * 폴더를 재귀적으로 삭제
     */
    private void deleteFolder(File file) {

        if (!file.exists()) {
            return;
        }

        if (file.isDirectory()) {

            File[] files = file.listFiles();

            if (files != null) {
                for (File child : files) {
                    deleteFolder(child);
                }
            }
        }

        file.delete();
    }
}