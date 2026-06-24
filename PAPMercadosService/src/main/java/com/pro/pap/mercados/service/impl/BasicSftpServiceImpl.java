package com.pro.pap.mercados.service.impl;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.Properties;
import java.util.Vector;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Service;
import com.jcraft.jsch.Channel;
import com.jcraft.jsch.ChannelSftp;
import com.jcraft.jsch.ChannelSftp.LsEntry;
import com.jcraft.jsch.JSch;
import com.jcraft.jsch.JSchException;
import com.jcraft.jsch.Session;
import com.jcraft.jsch.SftpException;
 

import com.pro.pap.mercados.service.BasicSftpService;
import com.pro.pap.mercados.vo.FileToCopyCredentialsVO;

@Service
@Scope("prototype")
public class BasicSftpServiceImpl implements BasicSftpService {
	
	
	private  ChannelSftp sftpChannel = null;
	private   Session session = null;
	private  JSch ssh = new JSch();
	public void conectarSftp(FileToCopyCredentialsVO sftpserver) throws JSchException{
		
	
	        session = ssh.getSession( sftpserver.getUsername(), sftpserver.getHost(), Integer.parseInt(sftpserver.getPort()) );
	        Properties config = new Properties();
	        config.put("StrictHostKeyChecking", "no");
	        session.setConfig(config);
	        session.setPassword(sftpserver.getPassword());
	        session.connect();
	        Channel channel = session.openChannel("sftp");
	        channel.connect();
	        this.setSftpChannel((ChannelSftp) channel);
		
        
		
	}
	
	@Override
	public InputStream getFileFromSftp(String path ,String fileName) throws SftpException, JSchException{
		InputStream stream = this.sftpChannel.get(path+fileName);
	    return stream;			
	}
	
	@Override
	public void uploadFile(File file,String fileName) throws FileNotFoundException, SftpException{
		
		this.sftpChannel.put(new FileInputStream(file), fileName);
	}
	
	
	
    @Override
	public ChannelSftp getSftpChannel(FileToCopyCredentialsVO sftpserver) throws JSchException {
    	conectarSftp(sftpserver);
		return sftpChannel;
	}
    
    @SuppressWarnings("unchecked")
	@Override
    public Vector<LsEntry> listarDatosDeFolder(String folderPath){
    	    Vector<LsEntry> filelist = null;
			try {
				
				filelist = sftpChannel.ls(folderPath);
				
			} catch (SftpException e) {
				
			}
    	    
    	    return  filelist;
    }
    @Override
    public void close(){
    	    	
    	if(session != null){
    		this.sftpChannel = null;
    		this.session.disconnect();
    		this.session = null;
    	}
    	

    }

	public void setSftpChannel(ChannelSftp sftpChannel) {
		this.sftpChannel = sftpChannel;
	}
	

}
