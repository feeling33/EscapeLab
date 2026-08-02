package kr.marklab.escapelab.dungeon;

import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;

import org.bukkit.block.data.Bisected;
import org.bukkit.block.data.type.Door;
import org.bukkit.block.Block;

import kr.marklab.escapelab.puzzle.ButtonPuzzle;

public class RoomBuilder {

        private static final Material FLOOR = Material.DEEPSLATE_BRICKS;
        private static final Material WALL = Material.DEEPSLATE_BRICKS;
        private static final Material PILLAR = Material.POLISHED_BLACKSTONE_BRICKS;
        private static final Material LIGHT = Material.SOUL_LANTERN;

        /** 시작 방 크기 */
        private static final int ROOM_WIDTH = 11;
        private static final int ROOM_HEIGHT = 6;
        private static final int ROOM_DEPTH = 11;

        /** 테스트 방 삭제 여유 공간 */
        private static final int CLEAR_MARGIN = 3;

        public void buildStartRoom(Location location) {

                buildBasicRoom(location);

                World world = location.getWorld();

                if (world == null) {
                        return;
                }

                int width = ROOM_WIDTH;
                int height = ROOM_HEIGHT;
                int depth = ROOM_DEPTH;

                int startX = location.getBlockX();
                int startY = location.getBlockY();
                int startZ = location.getBlockZ();

                // TODO : 다음 단계에서 벽과 천장을 추가합니다.

                // 입구 (2칸 높이)
                int entranceX = startX + width / 2;

                world.getBlockAt(entranceX, startY + 1, startZ).setType(Material.AIR);
                world.getBlockAt(entranceX, startY + 2, startZ).setType(Material.AIR);

                // 출구(벽으로 막아두기)
                int exitX = startX + width / 2;
                int exitZ = startZ + depth - 1;

                // 철문 설치
                Block bottomDoor = world.getBlockAt(exitX, startY + 1, exitZ);
                Block topDoor = world.getBlockAt(exitX, startY + 2, exitZ);

                // 아래쪽 문
                Door bottomData = (Door) Material.IRON_DOOR.createBlockData();
                bottomData.setHalf(Bisected.Half.BOTTOM);

                bottomDoor.setType(Material.IRON_DOOR, false);
                bottomDoor.setBlockData(bottomData, false);

                // 위쪽 문
                Door topData = (Door) Material.IRON_DOOR.createBlockData();
                topData.setHalf(Bisected.Half.TOP);

                topDoor.setType(Material.IRON_DOOR, false);
                topDoor.setBlockData(topData, false);

                // 퍼즐 블록
                int puzzleX = startX + width / 2;
                int puzzleY = startY + 1;
                int puzzleZ = startZ + depth / 2;

                world.getBlockAt(puzzleX, puzzleY, puzzleZ)
                                .setType(Material.DIAMOND_BLOCK);

                // 퍼즐등록
                Location buttonLocation = new Location(world, puzzleX, puzzleY, puzzleZ);

                Location doorLocation = new Location(world, exitX, startY + 1, exitZ);

                ButtonPuzzle puzzle = new ButtonPuzzle(buttonLocation, doorLocation);

                DungeonManager.getInstance().registerPuzzle(puzzle);

                Location corridor = location.clone().add(4, 0, ROOM_DEPTH);

                buildCorridor(corridor);

                Location nextRoom = location.clone().add(0, 0, ROOM_DEPTH + 6);

                buildPuzzleRoom(nextRoom);
        }

        private void buildBasicRoom(Location location) {

                int width = ROOM_WIDTH;
                int height = ROOM_HEIGHT;
                int depth = ROOM_DEPTH;

                World world = location.getWorld();

                if (world == null) {
                        return;
                }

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

        /**
         * 테스트용 방 영역을 초기화합니다.
         */
        public void clearArea(Location location) {

                World world = location.getWorld();

                if (world == null) {
                        return;
                }

                int startX = location.getBlockX() - CLEAR_MARGIN;
                int startY = location.getBlockY() - 2;
                int startZ = location.getBlockZ() - CLEAR_MARGIN;

                int width = ROOM_WIDTH + CLEAR_MARGIN * 2;
                int height = ROOM_HEIGHT + 6;
                int depth = ROOM_DEPTH + CLEAR_MARGIN * 2;

                for (int x = 0; x < width; x++) {
                        for (int y = 0; y < height; y++) {
                                for (int z = 0; z < depth; z++) {

                                        world.getBlockAt(
                                                        startX + x,
                                                        startY + y,
                                                        startZ + z).setType(Material.AIR);

                                }
                        }
                }
        }

        public void buildPuzzleRoom(Location location) {

                buildBasicRoom(location);

                World world = location.getWorld();

                if (world == null) {
                        return;
                }

                int startX = location.getBlockX();
                int startY = location.getBlockY();
                int startZ = location.getBlockZ();

                // 입구 생성
                int entranceX = startX + ROOM_WIDTH / 2;

                world.getBlockAt(entranceX, startY + 1, startZ)
                                .setType(Material.AIR);

                world.getBlockAt(entranceX, startY + 2, startZ)
                                .setType(Material.AIR);
        }

        /**
         * 시작방과 다음 방을 연결하는 복도 생성
         */
        public void buildCorridor(Location location) {

                World world = location.getWorld();

                if (world == null) {
                        return;
                }

                int width = 3;
                int height = 4;
                int length = 5;

                int startX = location.getBlockX();
                int startY = location.getBlockY();
                int startZ = location.getBlockZ();

                // 바닥
                for (int x = 0; x < width; x++) {
                        for (int z = 0; z < length; z++) {
                                world.getBlockAt(startX + x, startY, startZ + z)
                                                .setType(FLOOR);
                        }
                }

                // 벽
                for (int y = 1; y <= height; y++) {
                        for (int z = 0; z < length; z++) {

                                world.getBlockAt(startX, startY + y, startZ + z)
                                                .setType(WALL);

                                world.getBlockAt(startX + width - 1, startY + y, startZ + z)
                                                .setType(WALL);
                        }
                }

                // 천장
                for (int x = 0; x < width; x++) {
                        for (int z = 0; z < length; z++) {
                                world.getBlockAt(startX + x, startY + height + 1, startZ + z)
                                                .setType(WALL);
                        }
                }
        }
}