package com.bootspring.services;

import com.bootspring.entities.Student;
import com.bootspring.hibernateUtil.hibernateUtil;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import org.hibernate.Hibernate;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import org.hibernate.query.criteria.HibernateCriteriaBuilder;

import java.util.List;


public class studentServices {

    private SessionFactory sessionFactory = hibernateUtil.getSessionFactory();

//    save
    public void saveStudent(Student student){
        try(Session session = sessionFactory.openSession()){
            Transaction beginTransaction = session.beginTransaction();
            session.persist(student);
            beginTransaction.commit();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

//    get Elements by id
    public Student getById(long studentId){
        try(Session session = sessionFactory.openSession()){
            Student getStudent = session.find(Student.class, studentId);
            return getStudent;
        }
        catch (Exception e){
            e.printStackTrace();
            return null;
        }
    }

//    update
    public Student updateStudent(long studentId, Student student){
        try(Session session = sessionFactory.openSession()){
            Transaction trans = session.beginTransaction();
            Student oldStudent = session.find(Student.class, studentId);

            if(oldStudent!=null){
                if(student.getName() != null){
                    oldStudent.setName(student.getName());
                }

                if(student.getCollege() != null){
                    oldStudent.setCollege(student.getCollege());
                }

                if(student.getAbout() != null){
                    oldStudent.setAbout(student.getAbout());
                }

                if(student.getPhone() != null){
                    oldStudent.setPhone(student.getPhone());
                }

                oldStudent.setActive(student.isActive());

                }
            session.persist(oldStudent);
            trans.commit();
            return oldStudent;

            } catch (Exception e) {
                e.printStackTrace();
                return null;
            }
    }

//    delete
    public void deleteStudent(long studentId){
        try(Session session = sessionFactory.openSession()){
            Transaction transaction = session.beginTransaction();

            Student student = session.find(Student.class, studentId);
            if(student!=null){
                session.remove(student);
            }

            transaction.commit();
        }catch (Exception e){
            e.printStackTrace();
        }
    }

    //HQL -> hibernate query language
//    get all students using  hql
    public List<Student> getAllStudentHQL(){
        try(Session session = sessionFactory.openSession()){
            String getHQl = "From Student";
            Query<Student> query = session.createQuery(getHQl, Student.class);
            return query.list();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

//    get Student by name
    public Student getStudentByNameHQL(String name){
        try(Session session = sessionFactory.openSession()){
            String getName = "From Student where name = :studentname";
            Query<Student> query = session.createQuery(getName, Student.class);
            query.setParameter("studentname", name);

            return query.uniqueResult();
        }
        catch (Exception e){
            e.printStackTrace();
            return null;
        }
    }

//    get all students of same college
    public List<Student> getStudentByCollegeCriteria(String college){
        try(Session session = sessionFactory.openSession()){

//            a tool to build a query
            HibernateCriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();

//            make a query that will return Student object
            CriteriaQuery<Student> query = criteriaBuilder.createQuery(Student.class);

//            data will come from student object
            Root<Student> root = query.from(Student.class);

//            select all students where the college column equals the given college name
            query.select(root).where(criteriaBuilder.equal(root.get("college"), college));

//            run the query and returns a list of all matching students
            Query<Student> query2 = session.createQuery(query);
            return query2.getResultList();
        }
    }
}
