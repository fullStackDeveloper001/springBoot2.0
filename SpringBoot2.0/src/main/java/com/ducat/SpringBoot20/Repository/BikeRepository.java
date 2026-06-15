package com.ducat.SpringBoot20.Repository;
import com.ducat.SpringBoot20.Model.Bike;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
// import java.util.List;s


@Repository
public interface BikeRepository extends JpaRepository<Bike,Integer> {
     
}
