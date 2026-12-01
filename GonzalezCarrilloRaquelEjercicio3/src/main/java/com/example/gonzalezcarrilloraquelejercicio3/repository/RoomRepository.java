package com.example.gonzalezcarrilloraquelejercicio3.repository;

import com.example.gonzalezcarrilloraquelejercicio3.model.Room;
import org.springframework.stereotype.Repository;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class RoomRepository {
    private final Map<Long, Room> roomMap = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong();

    public List<Room> findAll(){
        return roomMap
                .values()
                .stream()
                .sorted(Comparator.comparing(Room::id))
                .toList();
    }
    public Optional<Room> findById(Long id){
        return Optional.ofNullable(roomMap.get(id));
    }
    public boolean existsById(Long id){
        return roomMap.containsKey(id);
    }
    public void deleteByid(Long id){
        roomMap.remove(id);
    }
    public Room save(Room room){
        Long id = room.id() != null ? room.id() : idGenerator.incrementAndGet();
        Room saved = new Room(id, room.name(), room.capacity(),room.projector());
        roomMap.put(id, saved);
        return saved;
    }
    public int getCount(){
        return roomMap.size();
    }
    public boolean isNameDuplicated(String name){
        return roomMap
                .values()
                .stream()
                .anyMatch(n -> n.name().equalsIgnoreCase(name));
    }
}
