package kr.marklab.escapelab.dungeon.room;

import org.bukkit.Location;

/**
 * 모든 방의 부모 클래스
 *
 * 모든 방은 Room을 상속받아 생성된다.
 */
public abstract class Room {

    /**
     * 방의 시작 위치
     */
    protected final Location location;

    /**
     * 생성자
     *
     * @param location 방 시작 위치
     */
    protected Room(Location location) {
        this.location = location;
    }

    /**
     * 방 생성
     */
    public abstract void build();

    /**
     * 방 시작 위치 반환
     */
    public Location getLocation() {
        return location;
    }
}