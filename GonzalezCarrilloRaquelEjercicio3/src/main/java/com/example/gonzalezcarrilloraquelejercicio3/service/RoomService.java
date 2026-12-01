package com.example.gonzalezcarrilloraquelejercicio3.service;

import com.example.gonzalezcarrilloraquelejercicio3.dto.RoomRequest;
import com.example.gonzalezcarrilloraquelejercicio3.exception.DuplicateNameException;
import com.example.gonzalezcarrilloraquelejercicio3.exception.RoomNotFoundException;
import com.example.gonzalezcarrilloraquelejercicio3.model.Room;
import com.example.gonzalezcarrilloraquelejercicio3.repository.RoomRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RoomService {
    private final RoomRepository roomRepository;
    public RoomService(RoomRepository roomRepository){
        this.roomRepository=roomRepository;
    }

    public List<Room> findAll(Integer minCapacity){
        List<Room> rooms = roomRepository.findAll();
        if(minCapacity == null){
            return rooms;
        }else {
            return rooms
                    .stream()
                    .filter(r -> r.capacity() == minCapacity)
                    .toList();
        }
    }
    public Room create(RoomRequest roomRequest){
        if(roomRepository.isNameDuplicated(roomRequest.name())){
            throw new DuplicateNameException(roomRequest.name());
        }
        Room room = new Room(null, roomRequest.name(), roomRequest.capacity(), roomRequest.projector());
        return roomRepository.save(room);
    }
    public Room update(Long id, RoomRequest roomRequest){
        Optional<Room> aux = roomRepository.findById(id);
        String name = "";
        if(aux.isEmpty()){
           throw new RoomNotFoundException(id);
        }else {
            name = aux.get().name();
        }
        Room room = new Room(id, roomRequest.name(), roomRequest.capacity(), roomRequest.projector());
        return roomRepository.save(room);
    }
    public void deleteById(Long id){
        if(!roomRepository.existsById(id)){
            throw new RoomNotFoundException(id);
        }
        roomRepository.deleteByid(id);
    }
    public Room findById(Long id){

        return roomRepository.findById(id).orElseThrow(() -> new RoomNotFoundException(id));
    }

}
