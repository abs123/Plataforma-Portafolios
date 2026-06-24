package com.pro.paneldeusuarios.controller;


import javax.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import com.pro.paneldeusuarios.util.ResourceUtil;

@RequestMapping("/usuario/")
@Controller
public class ResourcesController {

	@Autowired
	private ResourceUtil resourceUtil;

	@RequestMapping(value = "style/**", method = RequestMethod.GET)
	public @ResponseBody byte[] css(HttpServletRequest request) {

		String recurso[] = request.getRequestURI().split("style");


		return resourceUtil.recurso("/style"+recurso[1]);

	}

	@RequestMapping(value = "script/**", method = RequestMethod.GET)
	public @ResponseBody byte[] js(HttpServletRequest request) {
		
	

		String recurso[] = request.getRequestURI().split("script");
        
		

		return resourceUtil.recurso("/script"+recurso[1]);

	}

	@RequestMapping(value = "templates/**")
	public @ResponseBody byte[]  templates(HttpServletRequest request) {

		String recurso[] = request.getRequestURI().split("templates");


		return resourceUtil.recurso("/templates"+recurso[1]);

	}

	@ResponseBody
	@RequestMapping(value = "images/**", method = RequestMethod.GET)
	public byte[] testphoto(HttpServletRequest request) {

		String recurso[] = request.getRequestURI().split("images");


		return resourceUtil.recurso("/images"+recurso[1]);
	}

	@ResponseBody
	@RequestMapping(value = "bower_components/**")
	public byte[] recursoBower(HttpServletRequest request) {

		String recurso[] = request.getRequestURI().split("bower_components");


		return resourceUtil.recurso("/bower_components"+recurso[1]);
	}

	
}
