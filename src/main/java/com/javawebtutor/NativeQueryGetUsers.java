package com.javawebtutor;

import org.hibernate.Session;
import org.hibernate.query.NativeQuery;

import java.util.List;

public class NativeQueryGetUsers {
    public static void main(String[] args) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        session.beginTransaction();

        // Read data from User table
        NativeQueryGetUsers nativeQueryGetUsers = new NativeQueryGetUsers();
        nativeQueryGetUsers.readUsers();

        // UPDATE
        User user1 = new User();
        user1.setUsername("Lakshmi");
        user1.setUserId(2);

        String hql = "UPDATE User SET USERNAME = ? WHERE USER_ID = ?";

        NativeQuery nativeQuery2 = session.createNativeQuery(hql);
        nativeQuery2.setParameter(1, user1.getUsername());
        nativeQuery2.setParameter(2, user1.getUserId());
        nativeQuery2.executeUpdate();

        //----------------
        // DELETE

        String hql2= "DELETE FROM User WHERE USER_ID = ?";
        NativeQuery nativeQuery3 = session.createNativeQuery(hql2);
        nativeQuery3.setParameter(1, 2);

        nativeQuery3.executeUpdate();

        session.getTransaction().commit();
        session.close();
    }

    public void readUsers(){
        Session session = HibernateUtil.getSessionFactory().openSession();
        session.beginTransaction();

        String sql = "Select * from User";

        NativeQuery nativeQuery = session.createNativeQuery(sql, User.class);

        List<User> userList = nativeQuery.getResultList();
        for(User userObj : userList)
        {
            System.out.println("User Details displayed======>:::"+userObj.getUserId()+"======"+userObj.getUsername());
        }
    }
}
