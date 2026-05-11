package com.project.`mail-service`.service

import jakarta.mail.internet.MimeMessage
import org.springframework.mail.SimpleMailMessage
import org.springframework.mail.javamail.JavaMailSender
import org.springframework.mail.javamail.MimeMessageHelper
import org.springframework.stereotype.Service
import java.io.File
import java.nio.charset.StandardCharsets

@Service
class MailService(
    private val mailSender: JavaMailSender
) {
    fun sendMail(): String {
        val message = SimpleMailMessage()
        message.from = "geoleonardo18@gmail.com"
        message.setTo("geoleonardo18@gmail.com")
        message.subject = "Test Mail"
        message.text = "Welcome to squer mail services!"

        mailSender.send(message)
        return "success!"
    }

    fun sendAttachment(): String {
        val message: MimeMessage = mailSender.createMimeMessage()
        val helper: MimeMessageHelper = MimeMessageHelper(message, true)

        helper.setFrom("geoleonardo18@gmail.com")
        helper.setTo("geoleonardo18@gmail.com")
        helper.setSubject("Squer attachments.")
        helper.setText("This is sample mail attachment by squer.")

        helper.addAttachment("04-no-starch-linux-basics.pdf", File("/home/abhishek/Documents/resources/kali/04-no-starch-linux-basics.pdf"))

        mailSender.send(message)
        return "success!"
    }

    fun sendHTML(): String {
        val message: MimeMessage = mailSender.createMimeMessage()
        val helper: MimeMessageHelper = MimeMessageHelper(message, true)

        helper.setFrom("geoleonardo18@gmail.com")
        helper.setTo("geoleonardo18@gmail.com")
        helper.setSubject("Squer html.")

//        val fileLocation = ClassPathResource("templates/sample.html")
//        val html = fileLocation.inputStream.bufferedReader(Charsets.UTF_8).use { it.readText() }
//        helper.setText(html, true)

        val htmlDoc = MailService::class.java.getResourceAsStream("/templates/sample.html")!!
        helper.setText(
            String(htmlDoc.readAllBytes(), StandardCharsets.UTF_8), true
        )
        helper.addInline("apple.png", File("src/main/resources/static/apple.png"))
        mailSender.send(message)
        return "success for html!"
    }
}