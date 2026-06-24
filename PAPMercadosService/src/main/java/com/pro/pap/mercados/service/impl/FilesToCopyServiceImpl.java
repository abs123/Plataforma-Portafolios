package com.pro.pap.mercados.service.impl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.pro.pap.mercados.dao.BaseDAO;
import com.pro.pap.mercados.dao.FilesToCopyDAO;
import com.pro.pap.mercados.entity.FileToCopyCredentials;
import com.pro.pap.mercados.entity.FilesToCopy;
import com.pro.pap.mercados.service.FilesToCopyService;
import com.pro.pap.mercados.vo.FileToCopyCredentialsVO;
import com.pro.pap.mercados.vo.FilesToCopyVO;

@Service
@Transactional
public class FilesToCopyServiceImpl extends BaseServiceImpl<FilesToCopyVO> implements FilesToCopyService {
	private final static Logger LOGGER = LoggerFactory.getLogger(FilesToCopyServiceImpl.class);

	public FilesToCopyServiceImpl() {
		super(FilesToCopyVO.class);
	}

	@Autowired
	FilesToCopyDAO filesToCopyDao;

	@Override
	public FilesToCopyVO findBySrcFile(String srcFile, String idProcess) {

		LOGGER.info(srcFile);

		FilesToCopy listaFiles = filesToCopyDao.findBySrcFile(srcFile, idProcess);

		LOGGER.info(listaFiles.getSrcFile());

		FilesToCopyVO filesToCopyVO = new FilesToCopyVO();
		filesToCopyVO.setSrcFile(listaFiles.getSrcFile());
		filesToCopyVO.setId(listaFiles.getId());
		filesToCopyVO.setDestFile(listaFiles.getDestFile());
		filesToCopyVO.setSrcPath(listaFiles.getSrcPath());
		
		FileToCopyCredentialsVO fileToCopyCredentials = new FileToCopyCredentialsVO();

		fileToCopyCredentials.setHost(listaFiles.getCredentials().getHost());
		fileToCopyCredentials.setIdSftp(listaFiles.getCredentials().getIdSftp());
		fileToCopyCredentials.setPort(listaFiles.getCredentials().getPort());
		fileToCopyCredentials.setPassword(listaFiles.getCredentials().getPassword());
		fileToCopyCredentials.setUsername(listaFiles.getCredentials().getUsername());

		filesToCopyVO.setCredentials(fileToCopyCredentials);

		return filesToCopyVO;
	}
	
	@Override
	public FilesToCopyVO buscarPorClave(String clave) {
		FilesToCopyVO claVO = null;
		
		FilesToCopy fileToCopy = filesToCopyDao.buscaPorClave(clave);
		
		if(fileToCopy != null){
			claVO = new FilesToCopyVO(fileToCopy.getClave(), fileToCopy.getSrcFile(), fileToCopy.getSrcPath()
					, fileToCopy.getDestFile(),fileToCopy.getScanPattern() );
			
			FileToCopyCredentials credenciales = fileToCopy.getCredentials();
			if(credenciales != null)
				claVO.setCredentials(new FileToCopyCredentialsVO(credenciales.getIdSftp(), credenciales.getHost(), credenciales.getPort()
						, credenciales.getUsername(), credenciales.getPassword()) );
		}
		
		return claVO;
	}
	@Override
	protected BaseDAO getBaseDAO() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public FilesToCopyVO s(Integer id) {
		// TODO Auto-generated method stub
		return null;
	}

}
