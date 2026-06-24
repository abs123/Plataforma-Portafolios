package com.pro.pap.mercados.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.pro.pap.mercados.entity.FileToCopyCredentials;

public interface FileToCopyCredentialsJPA extends JpaRepository<FileToCopyCredentials, String> {

}
