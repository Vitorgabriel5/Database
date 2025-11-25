package com.ms.user.pruducers;

import com.ms.user.dto.EmailDto;
import com.ms.user.models.UserModel;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class UserProducer {

     final RabbitTemplate rabbitTemplate;

     public UserProducer(RabbitTemplate rabbitTemplate) {
         this.rabbitTemplate = rabbitTemplate;
     }

     @Value(value = "${broker.queue.email.name}")
     private String routingKey;

     public void publishMessageEmail(UserModel userModel) {
         var emailDto = new EmailDto();
         emailDto.setUserId(userModel.getUserid());
         emailDto.setEmailTo(userModel.getEmail());
         emailDto.setSubject("Cadastro Realizado com sucesso");
         emailDto.setText(userModel.getName() + ", vai tomar no seu cu \nTe amo muito minha delicia <3");

         rabbitTemplate.convertAndSend("", routingKey, emailDto);
     }


}
