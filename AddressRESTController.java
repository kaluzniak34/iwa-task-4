package pl.lodz.p.edu.springbootjsp_2026.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pl.lodz.p.edu.springbootjsp_2026.model.Address;
import pl.lodz.p.edu.springbootjsp_2026.model.Student;
import pl.lodz.p.edu.springbootjsp_2026.repository.AddressRepository;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/addresses")
public class AddressRESTController {
    private AddressRepository addressRepository;

    @Autowired
    public AddressRESTController(AddressRepository addressRepository){
        this.addressRepository = addressRepository;
    }

    @GetMapping
    public List<Address> findAllAddresses(){return addressRepository.findAll();}

    @GetMapping("/{id}")
    public Optional<Address> findAddressById(@PathVariable long id){return addressRepository.findById(id);}

    @PostMapping
    public ResponseEntity<Address> addAddress(@RequestBody Address address) {
        addressRepository.save(address);
        return new ResponseEntity<>(address, HttpStatus.CREATED);
    }

    @DeleteMapping
    public ResponseEntity<Void> deleteAllAddresses() {
        addressRepository.deleteAll();
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Address> deleteAddress(@PathVariable long id) {
        Optional<Address> address = addressRepository.findById(id);
        if(address.isEmpty()){
            System.out.println("Address not found");
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        addressRepository.deleteById(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @PutMapping
    public ResponseEntity<Void> replaceAddressCollection(@RequestBody List<Address> addresses) {
        addressRepository.deleteAll();
        addressRepository.saveAll(addresses);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Address> updateAddress(@RequestBody Address address,
                                                 @PathVariable long id) {

        Optional<Address> optionalAddress = addressRepository.findById(id);

        if (optionalAddress.isPresent()) {
            Address existingAddress = optionalAddress.get();
            existingAddress.setCity(address.getCity());
            existingAddress.setNumber(address.getNumber());
            existingAddress.setStreet(address.getStreet());
            existingAddress.setPostalCode(address.getPostalCode());
            existingAddress.setStudentList(address.getStudentList());
            addressRepository.save(existingAddress);

            return new ResponseEntity<>(existingAddress, HttpStatus.OK);
        } else {
            addressRepository.save(address);

            return new ResponseEntity<>(address, HttpStatus.CREATED);
        }
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Address> updatePartOfAddress(@RequestBody Map<String, Object> updates, @PathVariable long id) {
        Optional<Address> optionalAddress = addressRepository.findById(id);
        if(optionalAddress.isEmpty()){
            System.out.println("Address not found");
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        Address existingAddress = optionalAddress.get();
        partialUpdate(existingAddress,updates);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    private void partialUpdate(Address address, Map<String, Object> updates) {
        if(updates.containsKey("city")) {
            address.setCity((String) updates.get("city"));
        }
        if(updates.containsKey("number")){
            address.setNumber((String) updates.get("number"));
        }
        if(updates.containsKey("street")) {
            address.setStreet((String) updates.get("street"));
        }
        if(updates.containsKey("postalCode")){
            address.setPostalCode((String) updates.get("postalCode"));
        }
        if(updates.containsKey("studentList")){
            address.setStudentList((List<Student>) updates.get("studentList"));
        }
        addressRepository.save(address);
    }
}
