package com.pro.pap.mercados.dao;
 
import org.springframework.data.jpa.repository.JpaRepository;

import com.pro.pap.mercados.entity.FilesToCopy;

public interface FilesToCopyJPA extends JpaRepository<FilesToCopy, Integer> {

	public  FilesToCopy findBySrcFileAndIdProcess(String srcFile , String idProcess);

	public FilesToCopy findByClave(String clave);

}
