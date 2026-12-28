package com.ipartek.formacion.ipartube.entidades;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class Video {
	private Long id;
	private String nombre;
	private String descripcion;
	private String url;
	
	private Canal canal;
}
