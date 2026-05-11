package com.project.`mail-service`.api

import com.project.`mail-service`.service.MailService
import org.slf4j.LoggerFactory
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping(value = ["/mail"])
class MailController(
    private val service: MailService
) {

    private val logger = LoggerFactory.getLogger(javaClass)

    @GetMapping(value = ["/sample"])
    fun receiveMail(): String {
        try {
            val result = service.sendMail()
            return result
        } catch(e: Exception) {
            logger.info("Mail service error", e)
            return e.message.toString()
        }
    }

    @GetMapping(value = ["/attach"])
    fun receiveMailAttach(): String {
        try {
            val result = service.sendAttachment()
            return result
        } catch(e: Exception) {
            logger.info("Mail service error", e)
            return e.message.toString()
        }
    }

    @GetMapping(value = ["/html"])
    fun receiveMailHtml(): String {
        try {
            val result = service.sendHTML()
            return result
        } catch(e: Exception) {
            logger.info("Mail service error", e)
            return e.message.toString()
        }
    }
}