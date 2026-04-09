package ru.luna.config

import com.zaxxer.hikari.HikariDataSource
import net.ttddyy.dsproxy.listener.logging.SLF4JLogLevel
import net.ttddyy.dsproxy.support.ProxyDataSourceBuilder
import org.springframework.boot.jdbc.autoconfigure.DataSourceProperties
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.context.annotation.Primary

// Переопределенный dataSource для метрик БД

@Configuration
class DataSourceConfig {
    @Bean
    @Primary
    fun dataSource(realDataSource: HikariDataSource) =
        ProxyDataSourceBuilder.create()
            .dataSource(realDataSource)
            .logQueryBySlf4j(SLF4JLogLevel.INFO)
            .multiline()
            .build()

    @Bean
    fun realDataSource(properties: DataSourceProperties) =
        HikariDataSource().apply {
            jdbcUrl = properties.url
            username = properties.username
            password = properties.password
            maximumPoolSize = 10
            minimumIdle = 5
        }
}