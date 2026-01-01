package com.example.BRFT.Controller;

import com.example.BRFT.POJOS.BFTEntity;
import com.example.BRFT.POJOS.RequestBodyBRFT;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api")
public class MainCntroller {

    Logger log = LoggerFactory.getLogger(MainCntroller.class);


    List<BFTEntity> Blists = Arrays.asList(new BFTEntity(1L,"amol@gmail.com","amol" , false, null,0),
            new BFTEntity(2L,"amol1@gmail.com","amol1" , false, null,0),
            new BFTEntity(3L,"amol2@gmail.com","amol2" , false, null,0));

    @PostMapping("/login")
    public ResponseEntity<?> auth(@RequestBody RequestBodyBRFT brftReq){
        Optional<BFTEntity> bFTEntity=Blists.stream().filter(n->n.getUsername().equalsIgnoreCase(brftReq.getUsername())).findFirst();

        if(bFTEntity.isPresent()){
           BFTEntity DBFTEntity = bFTEntity.get();
            log.info(DBFTEntity.toString());
           if(DBFTEntity.getPassword().equalsIgnoreCase(brftReq.getPassword())){
               DBFTEntity.setBanned(false);
               DBFTEntity.setBannedDate(null);
               DBFTEntity.setIncorrectPasssWordAttempt(0);
               log.info(DBFTEntity.toString());
               return new ResponseEntity<>("authenticated", HttpStatus.ACCEPTED);

           } else {
               if(DBFTEntity.getIncorrectPasssWordAttempt() > 5){
                   DBFTEntity.setBanned(true);
                   DBFTEntity.setBannedDate(new Date());
                   DBFTEntity.setIncorrectPasssWordAttempt(DBFTEntity.getIncorrectPasssWordAttempt()+1);
                   log.info(DBFTEntity.toString());
                   return new ResponseEntity<>("user not found" , HttpStatus.TOO_MANY_REQUESTS);
               }
               log.info(DBFTEntity.toString());
               DBFTEntity.setIncorrectPasssWordAttempt(DBFTEntity.getIncorrectPasssWordAttempt()+1);
               return new ResponseEntity<>("Invalid credentials" , HttpStatus.BAD_REQUEST);
           }
        } else {
            return new ResponseEntity<>("user not found" , HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/test")
    public String test(){
        return "teted";
    }
}
