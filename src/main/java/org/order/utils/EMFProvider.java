//package org.order.utils;
//
//import jakarta.persistence.EntityManagerFactory;
//import org.hibernate.cfg.AvailableSettings;
//import org.hibernate.jpa.HibernatePersistenceProvider;
//
//import java.util.HashMap;
//import java.util.Map;
//
//public class EMFProvider {
//
//    public static EntityManagerFactory createEntityManagerFactory() {
//        Map<String, Object> settings = new HashMap<>();
//        settings.put(AvailableSettings.JAKARTA_JDBC_DRIVER, "org.h2.Driver");
//        settings.put(AvailableSettings.JAKARTA_JDBC_URL, "jdbc:h2:mem:orderdb;DB_CLOSE_DELAY=-1");
//        settings.put(AvailableSettings.JAKARTA_JDBC_USER, "sa");
//        settings.put(AvailableSettings.JAKARTA_JDBC_PASSWORD, "");
//        settings.put(AvailableSettings.HBM2DDL_AUTO, "update");
//        settings.put(AvailableSettings.SHOW_SQL, "true");
//        settings.put(AvailableSettings.FORMAT_SQL, "true");
//
//        return new HibernatePersistenceProvider()
//                .createEntityManagerFactory("myPU", settings);
//    }
//}
