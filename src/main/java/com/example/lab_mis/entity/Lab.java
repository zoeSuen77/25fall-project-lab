package com.example.lab_mis.entity;
import java.util.Objects;

public class Lab {
    private Long id;//编号
    private String name;//姓名
    private String building;//哪栋楼
    private String room;//哪个教室
    private Integer capacity;//容纳用户数量
    private Integer status;//是否空闲：可以使用1，不可以使用0

    // 空构造方法
    public Lab() {}

    // 全参数构造方法
    public Lab(Long id, String name, String building, String room, Integer capacity, Integer status) {
        this.id = id;
        this.name = name;
        this.building = building;
        this.room = room;
        this.capacity = capacity;
        this.status = status;
    }

    // Getter 和 Setter 方法
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getBuilding() { return building; }
    public void setBuilding(String building) { this.building = building; }

    public String getRoom() { return room; }
    public void setRoom(String room) { this.room = room; }

    public Integer getCapacity() { return capacity; }
    public void setCapacity(Integer capacity) { this.capacity = capacity; }

    public Integer getStatus() { return status; }
    public void setStatus(Integer status) { this.status = status; }

    // toString 方法
    @Override
    public String toString() {
        return "Lab{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", building='" + building + '\'' +
                ", room='" + room + '\'' +
                ", capacity=" + capacity +
                ", status=" + status +
                '}';
    }

    // equals 和 hashCode 方法
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Lab)) return false;
        Lab lab = (Lab) o;
        return Objects.equals(id, lab.id) &&
                Objects.equals(name, lab.name) &&
                Objects.equals(building, lab.building) &&
                Objects.equals(room, lab.room) &&
                Objects.equals(capacity, lab.capacity) &&
                Objects.equals(status, lab.status);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, building, room, capacity, status);
    }
}