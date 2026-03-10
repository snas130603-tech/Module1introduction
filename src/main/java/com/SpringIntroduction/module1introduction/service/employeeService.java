package com.SpringIntroduction.module1introduction.service;

import com.SpringIntroduction.module1introduction.DTO.employeeDTO;
import com.SpringIntroduction.module1introduction.entities.employeeEntity;
import com.SpringIntroduction.module1introduction.exceptions.resourceNotFoundException;
import org.aspectj.util.Reflection;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import com.SpringIntroduction.module1introduction.repository.employeeRepository;
import org.springframework.util.ReflectionUtils;

import javax.swing.text.html.Option;
import java.lang.reflect.Field;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class employeeService {
    private final employeeRepository employeeRepo;
    private final ModelMapper modelMapper;

    public employeeService(employeeRepository employeeRepo, ModelMapper modelMapper){
        this.employeeRepo = employeeRepo;
        this.modelMapper = modelMapper;
    }

    public employeeDTO getEmployeeByID(Long id){
        employeeEntity entity = employeeRepo.findById(id).orElse(null);
        return modelMapper.map(entity, employeeDTO.class);
    }

    public Optional<employeeDTO> getEmployeeDetailsByID(Long id){
//        Optional<employeeEntity> entity = employeeRepo.findById(id);
//        return modelMapper.map(entity, employeeDTO.class);
//        return entity.map(employeeEntity1 -> modelMapper.map(employeeEntity1, employeeDTO.class));

        return employeeRepo.findById(id).map(employeeEntity -> modelMapper.map(employeeEntity, employeeDTO.class));
    }

    public List<employeeDTO> getAllEmployees(){
        List<employeeEntity> employeeEntities = employeeRepo.findAll();

        return employeeEntities
                .stream()
                .map(employeeEntity -> modelMapper.map(employeeEntity, employeeDTO.class))
                .collect(Collectors.toList());
    }

    public employeeDTO createNewEmployee(employeeDTO newEmployee){
        employeeEntity toSaveEntity = modelMapper.map(newEmployee, employeeEntity.class);
        employeeEntity saveEntity   =  employeeRepo.save(toSaveEntity);

        return modelMapper.map(saveEntity, employeeDTO.class);
    }

    public employeeDTO updateEmployee(Long employeeId, employeeDTO employeeData){
        boolean isExist  = isExistById(employeeId);

        if(!isExist) throw new resourceNotFoundException("Employee not found with id " + employeeId);
        employeeEntity entity = modelMapper.map(employeeData, employeeEntity.class);

        entity.setEmployeeId(employeeId);

        employeeEntity saveEntity = employeeRepo.save(entity);

        return modelMapper.map(saveEntity, employeeDTO.class);
    }

    public List<employeeDTO> saveAll(List<employeeDTO> employees){

        List<employeeEntity> entities = employees.stream()
                .map(dto -> modelMapper.map(dto, employeeEntity.class))
                .collect(Collectors.toList());

        List<employeeEntity> saved = employeeRepo.saveAll(entities);

        return saved.stream()
                .map(entity -> modelMapper.map(entity, employeeDTO.class))
                .collect(Collectors.toList());

    }

    public boolean deleteEmployee(Long employeeId){
        boolean isExist = isExistById(employeeId);

        if(!isExist)  throw new resourceNotFoundException("Employee not found with id " + employeeId);

        employeeRepo.deleteById(employeeId);

        return true;
    }

    public employeeDTO updatePartialEmployeeById(Long employeeId, Map<String, Object> updates){
        boolean isExist = isExistById(employeeId);

        if(!isExist) throw new resourceNotFoundException("Employee not found with id " + employeeId);

        employeeEntity entity = employeeRepo.findById(employeeId).get();

        updates.forEach((key,value) ->{
            Field fieldToupdate = ReflectionUtils.findField(employeeEntity.class, key);

            fieldToupdate.setAccessible(true);

            ReflectionUtils.setField(fieldToupdate, entity, value);
        });

        return modelMapper.map(employeeRepo.save(entity), employeeDTO.class);
    }

    public boolean isExistById(Long id){
        return employeeRepo.existsById(id);
    }

}
