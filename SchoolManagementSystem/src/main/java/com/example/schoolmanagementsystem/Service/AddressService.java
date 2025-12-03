package com.example.schoolmanagementsystem.Service;

import com.example.schoolmanagementsystem.Api.ApiException;
import com.example.schoolmanagementsystem.DTO.AddressDTO;
import com.example.schoolmanagementsystem.Model.Address;
import com.example.schoolmanagementsystem.Model.Teacher;
import com.example.schoolmanagementsystem.Repository.AddressRepository;
import com.example.schoolmanagementsystem.Repository.TeacherRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AddressService {
    private final AddressRepository addressRepository;
    private final TeacherRepository teacherRepository;

    public void addAddress(AddressDTO addressDTO){
        Teacher teacher = teacherRepository.findTeacherById(addressDTO.getTeacher_id());

        if(teacher == null){
            throw new ApiException("Couldn't find teacher with id: "+ addressDTO.getTeacher_id());
        }

        Address address = new Address(null,addressDTO.getStreet(),addressDTO.getBuildingNumber(),teacher);


        addressRepository.save(address);
    }

    public void updateAddress(AddressDTO addressDTO){
        Address address = addressRepository.findAddressById(addressDTO.getTeacher_id());

        if(address == null){
            throw new ApiException("Couldn't find address with id: "+ addressDTO.getTeacher_id());
        }

        address.setStreet(addressDTO.getStreet());
        address.setBuildingNumber(addressDTO.getBuildingNumber());

        addressRepository.save(address);
    }


    public void deleteAddress(Integer id){
        Address address = addressRepository.findAddressById(id);

        if(address == null){
            throw new ApiException("Couldn't find address with id: "+ id);
        }

        addressRepository.delete(address);
    }

    public Teacher getTeacherDetails(Integer id){
        Teacher teacher = teacherRepository.findTeacherById(id);
        if(teacher == null){
            throw new ApiException("Couldn't find teacher with id: "+ id);
        }

        return teacher;
    }
}
