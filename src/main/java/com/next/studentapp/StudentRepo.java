package com.next.studentapp;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
interface StudentRepo extends JpaRepository<Student, Integer> {



}
