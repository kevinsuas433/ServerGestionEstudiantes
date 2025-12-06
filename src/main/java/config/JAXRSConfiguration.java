package config;

import jakarta.ws.rs.ApplicationPath;
import jakarta.ws.rs.core.Application;

/*
 * Author: Kevin Suasnavas
 * Fecha: 5-12-2025
 * Version: 1.0
 * Descripción: Clase de configuración para JAX-RS que define la ruta base "/api"
 * para todos los endpoints REST de la aplicación.
 */

@ApplicationPath("/api")
public class JAXRSConfiguration extends Application {  }
