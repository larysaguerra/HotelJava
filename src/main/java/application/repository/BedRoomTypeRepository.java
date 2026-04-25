package application.repository;

import application.domain.BedRoomType;
import application.domain.Guest;
import application.service.ports.BedRoomRepositoryPort;
import application.service.ports.BedRoomTypeRepositoryPort;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class BedRoomTypeRepository implements BedRoomTypeRepositoryPort {

    List<BedRoomType> bedRoomTypes = new ArrayList<>(
            Arrays.asList(
                    new BedRoomType(1, "Single"),
                    new BedRoomType(2, "Doble"),
                    new BedRoomType(3, "suit"),
                    new BedRoomType(4, "Grupal")

            )
    );

    // save
    @Override
    public BedRoomType saveBedRoomType(BedRoomType bedRoomType){
        bedRoomTypes.add(bedRoomType);
        return bedRoomType;
    }

    // findAll
    @Override
    public List<BedRoomType> findAllBedRoomTypes(){
        return bedRoomTypes;
    }

    // findById
    @Override
    public Optional<BedRoomType> findBedRoomTypeById(int id) {
        for(BedRoomType bedRoomType : bedRoomTypes){
            if(id == bedRoomType.getIdType()){
                return Optional.of(bedRoomType);
            }
        }
        return Optional.empty();
    }

    // update
    @Override
    public BedRoomType updateBedRoomType(int id, BedRoomType bedRoomType){
        for(int i = 0; i < bedRoomTypes.size(); i++){
            if(bedRoomTypes.get(i).getIdType() == id){
                bedRoomTypes.set(i, bedRoomType);
                return bedRoomType;
            }
        }
        throw new IllegalArgumentException("BedRoomType con Id " + id + " no encontrada");
    }

    // delete
    @Override
    public void deleteBedRoomTypeById(int id){
        boolean removed = bedRoomTypes.removeIf(t -> t.getIdType() == id);
        if(removed){
            System.out.println("BedRoomType con id " + id + " ha sido eliminada.");
        } else {
            System.out.println("BedRoomType con id " + id + " no encontrada.");
        }
    }

}
