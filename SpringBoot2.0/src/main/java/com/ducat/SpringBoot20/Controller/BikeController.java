package com.ducat.SpringBoot20.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
// import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
// import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ducat.SpringBoot20.Model.Bike;

import com.ducat.SpringBoot20.Service.BikeService;
import com.ducat.SpringBoot20.dto.BikeDTO;

// import jakarta.websocket.server.PathParam;
@RestController
public class BikeController {
    private BikeService service;

    public BikeController(BikeService bikeService) {
        this.service = bikeService;
    }

    //Add Bike Controller-----------
    // @PostMapping("/add-bike")
    // public void addBikeController(@RequestBody Bike bike) {
    //     System.out.println("Data saved successfully..." + bike);
    //     service.addBike(bike);
    // }
    
    // @PostMapping("/add-bike/owner-id/{owner_id}")
    // public void addBikeController(@RequestBody Bike bike,@PathVariable int owner_id){
    //     System.out.println("Data receive in springbooot "+bike);
    //     service.addBike(bike,owner_id);
    // }
    @PostMapping("/add-bike/owner-id/{owner_id}")
    public void addBikeController(@RequestBody BikeDTO bikeDTO,@PathVariable int owner_id){
        System.out.println("Data receive in springbooot "+bikeDTO);
        service.addBike(bikeDTO,owner_id);
    }

    //GET All Bike controller-----
    @GetMapping("/get-All-bike")
    public List<Bike> getBikeController() {
        return service.getAllBike();
    }

    //Get Specific Bike by id--------
    @GetMapping("/get-bike/{id}")
    public Bike getBikeController(@PathVariable("id") int id){
    return service.getSpecificBike(id);
    }

    //Delete Bike Controller by id----
    @DeleteMapping("/del-bike/{id}")
    public String removeBikeController(@PathVariable("id") int id){
   if ( service.removeSpecificBike(id)) {
    return "Deleted successfull";
    
   }
   else{
    return "Bike not found";
   }
    }

    @PutMapping("/update-bike/{id}")
    public Boolean updateBikeController(@PathVariable int id, @RequestBody Bike updateBikeData) {
        return service.updateBikeService(id, updateBikeData);
    }
}


