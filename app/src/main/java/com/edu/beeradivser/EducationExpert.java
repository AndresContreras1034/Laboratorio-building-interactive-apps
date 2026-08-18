package com.edu.beeradivser;

import java.util.ArrayList;
import java.util.List;

public class EducationExpert {

    public List<String> getServices(String category) {

        List<String> services = new ArrayList<>();

        if (category.equals("foro")) {
            services.add("Foro técnico");
            services.add("Foro social");
            services.add("Foro de aclaración de dudas");

        } else if (category.equals("clases")) {
            services.add("Clase virtual en vivo");
            services.add("Clase grabada");
            services.add("Tutoría personalizada");

        } else if (category.equals("evaluaciones")) {
            services.add("Exámenes virtuales");
            services.add("Cuestionarios");
            services.add("Pruebas de práctica");

        } else if (category.equals("recursos")) {
            services.add("Material de estudio");
            services.add("Videos educativos");
            services.add("Documentos y guías");
        }

        return services;
    }
}