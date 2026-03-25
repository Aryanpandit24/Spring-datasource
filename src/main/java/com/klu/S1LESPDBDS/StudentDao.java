package com.klu.S1LESPDBDS;

public interface StudentDao {
       void insert(Student s);
       void update(Student s);
       void retrieve(int id);
       void delete(int id);
       
}
