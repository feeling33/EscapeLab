package kr.marklab.escapelab.dungeon.room;

import org.bukkit.Location;

/**
 * EscapeLab 시작 방
 */
public class StartRoom extends Room {

    /**
     * 시작 방 생성
     *
     * @param location 시작 위치
     */
    public StartRoom(Location location) {
        super(location);
    }

    /**
     * 시작 방 생성
     *
     * 아직은 RoomBuilder가 실제 생성을 담당한다.
     * 다음 단계부터 기능을 하나씩 옮긴다.
     */
    @Override
    public void build() {

        // TODO: RoomBuilder의 방 생성 코드를 단계적으로 이동

    }
}