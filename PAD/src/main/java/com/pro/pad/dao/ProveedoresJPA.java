package com.pro.pad.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.pro.pad.entity.Proveedores;

@Repository
public interface ProveedoresJPA extends JpaRepository<Proveedores,Integer> {

}
