package kr.marklab.escapelab.dungeon;

import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;

public class RoomBuilder {

    private static final Material FLOOR = Material.DEEPSLATE_BRICKS;
    private static final Material WALL = Material.DEEPSLATE_BRICKS;
    private static final Material PILLAR = Material.POLISHED_BLACKSTONE_BRICKS;
    private static final Material LIGHT = Material.SOUL_LANTERN;

    public void buildStartRoom(Location location) {

        World world = location.getWorld();

        if (world == null) {
            return;
        }

        int width = 11;
        int height = 6;
        int depth = 11;

        int startX = location.getBlockX();
        int startY = location.getBlockY();
        int startZ = location.getBlockZ();

        // 바닥
        for (int x = 0; x < width; x++) {
            for (int z = 0; z < depth; z++) {
                world.getBlockAt(startX + x, startY, startZ + z)
                        .setType(FLOOR);
            }
        }

        // TODO : 다음 단계에서 벽과 천장을 추가합니다.
        // 벽
        for (int y = 1; y < height; y++) {

            for (int x = 0; x < width; x++) {

                world.getBlockAt(startX + x, startY + y, startZ)
                        .setType(WALL);

                world.getBlockAt(startX + x, startY + y, startZ + depth - 1)
                        .setType(WALL);
            }

            for (int z = 1; z < depth - 1; z++) {

                world.getBlockAt(startX, startY + y, startZ + z)
                        .setType(WALL);

                world.getBlockAt(startX + width - 1, startY + y, startZ + z)
                        .setType(WALL);
            }
        }

        // 천장
        for (int x = 0; x < width; x++) {
            for (int z = 0; z < depth; z++) {
                world.getBlockAt(startX + x, startY + height, startZ + z)
                        .setType(WALL);
            }
        }

        // 입구 (2칸 높이)
        int doorX = startX + (width / 2);

        world.getBlockAt(doorX, startY + 1, startZ).setType(Material.AIR);
        world.getBlockAt(doorX, startY + 2, startZ).setType(Material.AIR);

        world.getBlockAt(startX + 5, startY + 1, startZ + 5)
                .setType(Material.DIAMOND_BLOCK);

        // 영혼 랜턴
        world.getBlockAt(startX + 2, startY + height - 1, startZ + 2)
                .setType(Material.SEA_LANTERN);

        world.getBlockAt(startX + width - 3, startY + height - 1, startZ + 2)
                .setType(Material.SEA_LANTERN);

        world.getBlockAt(startX + 2, startY + height - 1, startZ + depth - 3)
                .setType(Material.SEA_LANTERN);

        world.getBlockAt(startX + width - 3, startY + height - 1, startZ + depth - 3)
                .setType(Material.SEA_LANTERN);
    }
}