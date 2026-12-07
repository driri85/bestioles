package org.sebsy.bestioles.rest;

import org.sebsy.bestioles.model.Animal;
import org.sebsy.bestioles.model.Person;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.rest.core.config.RepositoryRestConfiguration;
import org.springframework.data.rest.webmvc.config.RepositoryRestConfigurer;
import org.springframework.http.HttpMethod;
import org.springframework.web.servlet.config.annotation.CorsRegistry;

@Configuration
public class RestConfig implements RepositoryRestConfigurer {

    @Override
    public void configureRepositoryRestConfiguration(RepositoryRestConfiguration config, CorsRegistry cors) {
        // l'id des animaux apparaît dans le corps JSON
        config.exposeIdsFor(Animal.class);

        // plus de DELETE sur une personne (ressource élément /api/persons/{id})
        config.getExposureConfiguration()
                .forDomainType(Person.class)
                .withItemExposure((metadata, methods) -> methods.disable(HttpMethod.DELETE));
    }
}
