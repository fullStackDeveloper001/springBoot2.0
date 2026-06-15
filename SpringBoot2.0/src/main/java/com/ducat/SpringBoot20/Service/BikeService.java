package com.ducat.SpringBoot20.Service;

import com.ducat.SpringBoot20.Model.Bike;
import com.ducat.SpringBoot20.Model.Owner;
import com.ducat.SpringBoot20.Repository.BikeRepository;
import com.ducat.SpringBoot20.Repository.OwnerRepository;
import com.ducat.SpringBoot20.dto.BikeDTO;

import java.util.*;

import org.springframework.stereotype.Service;

@Service
public class BikeService {
    // private List<Bike> inventory =new ArrayList<>();
    private final BikeRepository bikeRepository;
    private final OwnerRepository ownerRepository;

    

    // public void addBike(Bike bike) {
    //     bikeRepository.save(bike);

    public BikeService(BikeRepository bikeRepository, OwnerRepository ownerRepository) {
        this.bikeRepository = bikeRepository;
        this.ownerRepository = ownerRepository;
    }

     // }
    //  public void addBike(Bike bike,int owner_id){
    //     //find the owner by id --> 
    //     Optional<Owner> box=ownerRepository.findById(owner_id);//
    //     if(box.isPresent()){
    //         Owner saveOwnerObject=box.get();
    //         bike.setOwner(saveOwnerObject);
    //         bikeRepository.save(bike);
    //     }
     public void addBike(BikeDTO bikeDTO,int owner_id){
        //find the owner by id --> 
        Optional<Owner> box=ownerRepository.findById(owner_id);//
        if(box.isPresent()){
            Owner saveOwnerObject=box.get();
            Bike bike = getBikeFromDto(bikeDTO);
            bike.setOwner(saveOwnerObject);
            bikeRepository.save(bike);
        }
       // throw new Custome excepiton owner not found ! 
        // bike k object me owner ko fit karenge then bike object ko save kra denge 
      
    }

    public Bike getSpecificBike(int id) {

        Optional<Bike> box = bikeRepository.findById(id);
        if (box.isPresent()) {
            return box.get();

        } else {
            return null;
        }

    }

    public List<Bike> getAllBike() {
        return bikeRepository.findAll();
    }
    

    public boolean updateBikeService(int bike_id, Bike updatedBikeData) {
        Optional<Bike> box = bikeRepository.findById(bike_id);
        if (box.isPresent()) {
            Bike oldBikeData = box.get();
            oldBikeData.setBikeModel(updatedBikeData.getBikeModel());
            bikeRepository.save(oldBikeData);
            return true;
        }
        return false;
    }

    public boolean removeSpecificBike(int id) {
        // bikeRepository.deleteById(id);
         Optional<Bike> box = bikeRepository.findById(id);
        if (box.isPresent()) {
           bikeRepository.deleteById(id);
            return true;
        }
        return false;

    }

    public static Bike getBikeFromDto(BikeDTO bikeDTO){
        Bike obj = new Bike();
        obj.setBikeModel(bikeDTO.getBikeModel());
        obj.setBikeName((bikeDTO.getBikeName());
        obj.setPrice(bikeDTO.getPrice());
        obj.setColor(bikeDTO.getColor());
        return obj;
    }
    // }
    // public Bike getSpecificBike(String bikeModel){
    // Optional <Bike> box=
    // inventory.stream().filter(bike->bike.getBikeModel().equals(bikeModel)).findFirst();
    // if(box.isPresent()){
    // return box.get();

    // }
    // else{
    // return null;
    // }

    // }
    // public void removeSpecificBike(String bikeModel){
    // Optional <Bike> box=
    // inventory.stream().filter(bike->bike.getBikeModel().equals(bikeModel)).findFirst();
    // if(box.isPresent()){
    // inventory.remove(box.get());
    // }

    // }

}
