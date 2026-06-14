package com.ducat.SpringBoot20.Service;

import org.springframework.stereotype.Service;

import com.ducat.SpringBoot20.Model.Owner;
import com.ducat.SpringBoot20.Repository.OwnerRepository;

@Service
public class OwnerService {
    private  final OwnerRepository ownerRepository;

    public OwnerService(OwnerRepository ownerRepository){
         this.ownerRepository=ownerRepository;
    }
    public Owner saveOwner(Owner ownerData){
        return ownerRepository.save(ownerData);
    }
}
