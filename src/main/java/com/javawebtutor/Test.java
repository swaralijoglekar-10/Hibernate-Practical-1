package com.javawebtutor;

import org.hibernate.Session;
import org.hibernate.query.NativeQuery;

import java.util.Date;

public class Test {
    public static void main(String[] args) {
        Session session = HibernateUtil.getSessionFactory().openSession();

        session.beginTransaction();

        User user = createRecord(1, "Emma", "");
        session.save(user);

        // Update record with id = 1

        User user2 = new User();
        user2.setUsername("Swarali");
        user2.setUserId(1);

        String hql = "UPDATE User SET USERNAME = ? WHERE USER_ID = ?";
//        session.createQuery(hql);
//        session.update(user2);

        NativeQuery nativeQuery = session.createNativeQuery(hql);
        nativeQuery.setParameter(1, user2.getUsername());
        nativeQuery.setParameter(2, user2.getUserId());
        nativeQuery.executeUpdate();

        session.getTransaction().commit();
        session.close();
    }

    public static User createRecord(int userId, String username, String createdBy){
        User user = new User();
        user.setUserId(userId);
        user.setUsername(username);
        user.setCreatedBy(createdBy);
        user.setCreatedDate(new Date());
        return user;
    }

}