package es.dam.streamingcatalog.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "criticas")
public class Critica {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String autor;

	private int puntuacion;

	@Column(length = 500)
	private String comentario;

	// relacion many to one
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "pelicula_id")
	private Pelicula pelicula;

	// constructores
	public Critica() {
	}

	public Critica(String autor, int puntuacion, String comentario, Pelicula pelicula) {
		this.autor = autor;
		this.puntuacion = puntuacion;
		this.comentario = comentario;
		this.pelicula = pelicula;
	}

	// getters y setters
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getAutor() {
		return autor;
	}

	public void setAutor(String autor) {
		this.autor = autor;
	}

	public int getPuntuacion() {
		return puntuacion;
	}

	public void setPuntuacion(int puntuacion) {
		this.puntuacion = puntuacion;
	}

	public String getComentario() {
		return comentario;
	}

	public void setComentario(String comentario) {
		this.comentario = comentario;
	}

	public Pelicula getPelicula() {
		return pelicula;
	}

	public void setPelicula(Pelicula pelicula) {
		this.pelicula = pelicula;
	}

	@Override
	public String toString() {
		return "Critica [id=" + id + ", autor=" + autor + ", puntuacion=" + puntuacion + "]";
	}

}
