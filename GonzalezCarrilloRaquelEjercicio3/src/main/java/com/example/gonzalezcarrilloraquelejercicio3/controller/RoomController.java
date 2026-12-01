package com.example.gonzalezcarrilloraquelejercicio3.controller;

import com.example.gonzalezcarrilloraquelejercicio3.dto.RoomRequest;
import com.example.gonzalezcarrilloraquelejercicio3.model.Room;
import com.example.gonzalezcarrilloraquelejercicio3.service.RoomService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/rooms")
public class RoomController {
    private final RoomService roomService;

    public RoomController ( RoomService roomService){
        this.roomService= roomService;
    }
    @GetMapping
    public List<Room> findAll(@RequestParam (required = false) Integer minCapacity){
        return roomService.findAll(minCapacity);
    }
    @GetMapping("/{id}")
    public Room findById( @PathVariable Long id){
        return roomService.findById(id);
    }
    @PostMapping
    public ResponseEntity<Room> create (@Valid @RequestBody RoomRequest roomRequest){
        Room created = roomService.create(roomRequest);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(created.id())
                .toUri();
        return ResponseEntity.created(location).body(created);
    }
    @PutMapping("/{id}")
    public Room update ( @PathVariable Long id, @Valid @RequestBody RoomRequest roomRequest){
        return roomService.update(id,roomRequest);
    }
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        roomService.deleteById(id);
    }

}
