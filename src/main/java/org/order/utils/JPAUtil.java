//package org.order.utils;
//
//import jakarta.persistence.EntityManagerFactory;
//import jakarta.persistence.Persistence;
//
//public class JPAUtil {
//
//    private static final EntityManagerFactory emf =
//            Persistence.createEntityManagerFactory("myPU");
//
//    public static EntityManagerFactory getEntityManagerFactory() {
//        return emf;
//    }
//
//    public static void shutdown() {
//        if (emf != null && emf.isOpen()) {
//            emf.close();
//        }
//    }
//}
