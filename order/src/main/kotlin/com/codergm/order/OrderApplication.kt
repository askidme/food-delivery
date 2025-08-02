package com.codergm.order

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication
import org.springframework.cloud.client.loadbalancer.LoadBalanced
import org.springframework.context.annotation.Bean
import org.springframework.web.client.RestTemplate

@SpringBootApplication
class OrderApplication {
    @Bean
    @LoadBalanced
    fun restTemplate(): RestTemplate = RestTemplate()

}

fun main(args: Array<String>) {
    runApplication<OrderApplication>(*args)
}

