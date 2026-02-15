package com.example.lab3.code;


import org.aspectj.apache.bcel.classfile.Code;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CodesRepository  extends JpaRepository<Codes, Long> {
}
