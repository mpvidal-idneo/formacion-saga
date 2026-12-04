package com.formacion.infraesructure.adapter.out.comunication.clienthttp;

import com.formacion.infraesructure.adapter.out.comunication.dtos.FormacionDto;
import java.util.List;
import org.springframework.web.service.annotation.GetExchange;

public interface FormacionClient {
	@GetExchange("formacion")
	List<FormacionDto> catalogo();
}
