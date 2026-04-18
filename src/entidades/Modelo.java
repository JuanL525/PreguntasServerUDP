package entidades;

public class Modelo {
    private String[] preguntas = {
            "1|¿Qué patrón de diseño separa la lógica visual de los datos?|A) Singleton|B) MVC|C) Factory",
            "2|¿Qué es una API?|A) Interfaz de Programación de Aplicaciones|B) Aplicación de Procesamiento Interno|C) Algoritmo para Interfaces",
            "3|En bases de datos, ¿qué significa SQL?|A) Simple Query Language|B) Structured Query Language|C) System Query Logic",
            "4|¿Cuál de estos NO es un lenguaje de programación web backend por defecto?|A) Python|B) HTML|C) Java",
            "5|¿Qué comando de Git se usa para enviar cambios al repositorio remoto?|A) git commit|B) git pull|C) git push"
    };

    private String[] respuestasCorrectas = {"B", "A", "B", "B", "C"};

    public String obtenerPreguntaAleatoria() {
        int indice = (int) (Math.random() * preguntas.length);
        return "PREGUNTA|" + preguntas[indice];
    }

    public String validarRespuesta(int idPregunta, String respuestaUsuario) {
        if (respuestasCorrectas[idPregunta - 1].equals(respuestaUsuario)) {
            return "RESULTADO|¡Correcto! La respuesta era la " + respuestaUsuario;
        } else {
            return "RESULTADO|Incorrecto. La respuesta correcta era la " + respuestasCorrectas[idPregunta - 1];
        }
    }
}