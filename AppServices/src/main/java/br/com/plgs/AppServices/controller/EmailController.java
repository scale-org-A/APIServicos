package br.com.plgs.AppServices.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import br.com.plgs.AppServices.service.EmailService;
import br.com.plgs.AppServices.utils.EmailResponse;

@RestController
@RequestMapping("/email")
public class EmailController {

    @Autowired
    private EmailService emailService;

    @PostMapping("/sendEmail")
    public ResponseEntity<Object> sendEmail(@RequestParam("email") String email, @RequestParam("subject") String subject,
            								@RequestParam("message") String message, @RequestParam("file") MultipartFile file) {

        try {
            String fileName = file.getOriginalFilename();
            byte[] fileBytes = file.getBytes(); 
            emailService.sendEmail(email, subject, message, fileName, fileBytes);
            return ResponseEntity.ok(new EmailResponse("E-mail enviado com sucesso!"));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                                 .body(new EmailResponse("Erro ao enviar e-mail."));
        }
    }
}
