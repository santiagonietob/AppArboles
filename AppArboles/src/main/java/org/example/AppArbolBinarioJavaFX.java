package org.example;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Queue;

public class AppArbolBinarioJavaFX extends Application {

    private final ArbolBinario arbol = new ArbolBinario();
    private final TextField datoInput = new TextField();
    private final TextArea salida = new TextArea();
    private final ArbolPane vistaArbol = new ArbolPane();

    @Override
    public void start(Stage stage) {
        Label titulo = new Label("Operaciones del árbol binario de búsqueda");
        titulo.setFont(Font.font(24));
        titulo.setStyle("-fx-font-weight: bold; -fx-text-fill: #1e293b;");

        datoInput.setPromptText("Ingrese un número entero");
        datoInput.setPrefWidth(220);

        Button btnAgregar = crearBotonPrincipal("Agregar dato");
        Button btnEliminar = crearBoton("Eliminar dato");
        Button btnExiste = crearBoton("Existe dato");
        Button btnNivel = crearBoton("Obtener nivel");

        btnAgregar.setOnAction(e -> ejecutarConDato("agregar", valor -> {
            boolean agregado = arbol.agregar(valor);
            mostrar(agregado ? "Dato agregado: " + valor : "El dato ya existe: " + valor);
            actualizarVista();
        }));

        btnEliminar.setOnAction(e -> ejecutarConDato("eliminar", valor -> {
            boolean eliminado = arbol.eliminar(valor);
            mostrar(eliminado ? "Dato eliminado: " + valor : "No se encontró el dato: " + valor);
            actualizarVista();
        }));

        btnExiste.setOnAction(e -> ejecutarConDato("buscar", valor ->
                mostrar(arbol.existe(valor) ? "Sí existe el dato: " + valor : "No existe el dato: " + valor)
        ));

        btnNivel.setOnAction(e -> ejecutarConDato("nivel", valor -> {
            int nivel = arbol.obtenerNivel(valor);
            mostrar(nivel >= 0 ? "Nivel de " + valor + ": " + nivel : "El dato no existe en el árbol.");
        }));

        HBox entrada = new HBox(10, datoInput, btnAgregar, btnEliminar, btnExiste, btnNivel);
        entrada.setAlignment(Pos.CENTER_LEFT);

        Button btnVacio = crearBoton("estaVacio");
        Button btnInorden = crearBoton("Inorden");
        Button btnPreorden = crearBoton("Preorden");
        Button btnPostorden = crearBoton("Postorden");
        Button btnPeso = crearBoton("obtenerPeso");
        Button btnAltura = crearBoton("obtenerAltura");
        Button btnHojas = crearBoton("contarHojas");
        Button btnMenor = crearBoton("obtenerMenor");
        Button btnMayor = crearBoton("obtenerNodoMayor");
        Button btnNodoMenor = crearBoton("obtenerNodoMenor");
        Button btnAmplitud = crearBoton("imprimirAmplitud");
        Button btnBorrar = crearBotonPeligro("borrar árbol");

        btnVacio.setOnAction(e -> mostrar(arbol.estaVacio() ? "El árbol está vacío." : "El árbol NO está vacío."));
        btnInorden.setOnAction(e -> mostrar("Inorden: " + arbol.inorden()));
        btnPreorden.setOnAction(e -> mostrar("Preorden: " + arbol.preorden()));
        btnPostorden.setOnAction(e -> mostrar("Postorden: " + arbol.postorden()));
        btnPeso.setOnAction(e -> mostrar("Peso del árbol: " + arbol.obtenerPeso()));
        btnAltura.setOnAction(e -> mostrar("Altura del árbol: " + arbol.obtenerAltura()));
        btnHojas.setOnAction(e -> mostrar("Cantidad de hojas: " + arbol.contarHojas()));
        btnMenor.setOnAction(e -> mostrar(arbol.estaVacio() ? "El árbol está vacío." : "Menor dato: " + arbol.obtenerMenor()));
        btnMayor.setOnAction(e -> mostrar(arbol.estaVacio() ? "El árbol está vacío." : "Nodo mayor: " + arbol.obtenerNodoMayor().dato));
        btnNodoMenor.setOnAction(e -> mostrar(arbol.estaVacio() ? "El árbol está vacío." : "Nodo menor: " + arbol.obtenerNodoMenor().dato));
        btnAmplitud.setOnAction(e -> mostrar("Recorrido por amplitud: " + arbol.imprimirAmplitud()));
        btnBorrar.setOnAction(e -> {
            arbol.borrarArbol();
            mostrar("Árbol borrado correctamente.");
            actualizarVista();
        });

        FlowPane operaciones = new FlowPane(10, 10,
                btnVacio, btnInorden, btnPreorden, btnPostorden, btnPeso, btnAltura,
                btnHojas, btnMenor, btnMayor, btnNodoMenor, btnAmplitud, btnBorrar
        );
        operaciones.setPadding(new Insets(5));

        salida.setEditable(false);
        salida.setWrapText(true);
        salida.setPrefRowCount(10);
        salida.setStyle("""
                -fx-control-inner-background: #f8fafc;
                -fx-font-size: 13px;
                -fx-border-color: #cbd5e1;
                -fx-border-radius: 8;
                """);

        vistaArbol.setPrefSize(620, 520);
        actualizarVista();

        VBox panelIzquierdo = new VBox(12, titulo, entrada, operaciones, new Label("Salida:"), salida);
        panelIzquierdo.setPadding(new Insets(16));
        panelIzquierdo.setPrefWidth(650);
        panelIzquierdo.setStyle("-fx-background-color: #ffffff;");

        Label labelVista = new Label("Vista gráfica del árbol:");
        labelVista.setFont(Font.font(16));
        labelVista.setStyle("-fx-font-weight: bold; -fx-text-fill: #334155;");

        VBox panelDerecho = new VBox(10, labelVista, vistaArbol);
        panelDerecho.setPadding(new Insets(16));
        panelDerecho.setPrefWidth(650);
        panelDerecho.setStyle("-fx-background-color: #f1f5f9;");

        BorderPane root = new BorderPane();
        root.setLeft(panelIzquierdo);
        root.setCenter(panelDerecho);

        Scene scene = new Scene(root, 1300, 650);
        stage.setTitle("Árbol binario - JavaFX");
        stage.setScene(scene);
        stage.show();
    }

    private Button crearBoton(String texto) {
        Button boton = new Button(texto);
        boton.setStyle("""
                -fx-background-color: #e2e8f0;
                -fx-text-fill: #0f172a;
                -fx-font-weight: bold;
                -fx-background-radius: 8;
                -fx-border-radius: 8;
                -fx-cursor: hand;
                """);
        return boton;
    }

    private Button crearBotonPrincipal(String texto) {
        Button boton = crearBoton(texto);
        boton.setStyle("""
                -fx-background-color: #2563eb;
                -fx-text-fill: white;
                -fx-font-weight: bold;
                -fx-background-radius: 8;
                -fx-border-radius: 8;
                -fx-cursor: hand;
                """);
        return boton;
    }

    private Button crearBotonPeligro(String texto) {
        Button boton = crearBoton(texto);
        boton.setStyle("""
                -fx-background-color: #dc2626;
                -fx-text-fill: white;
                -fx-font-weight: bold;
                -fx-background-radius: 8;
                -fx-border-radius: 8;
                -fx-cursor: hand;
                """);
        return boton;
    }

    private void ejecutarConDato(String accion, AccionEntero accionEntero) {
        try {
            int valor = Integer.parseInt(datoInput.getText().trim());
            accionEntero.ejecutar(valor);
            datoInput.clear();
        } catch (NumberFormatException ex) {
            mostrar("Error: ingrese un número entero válido para " + accion + ".");
        }
    }

    private void mostrar(String texto) {
        salida.appendText(texto + "\n");
    }

    private void actualizarVista() {
        vistaArbol.mostrarArbol(arbol.raiz);
    }

    @FunctionalInterface
    private interface AccionEntero {
        void ejecutar(int valor);
    }

    static class ArbolPane extends Pane {

        private Nodo raiz;

        public ArbolPane() {
            setStyle("""
                    -fx-background-color: linear-gradient(to bottom, #ffffff, #e2e8f0);
                    -fx-border-color: #94a3b8;
                    -fx-border-width: 2;
                    -fx-border-radius: 16;
                    -fx-background-radius: 16;
                    """);

            widthProperty().addListener((obs, oldVal, newVal) -> dibujar());
            heightProperty().addListener((obs, oldVal, newVal) -> dibujar());
        }

        public void mostrarArbol(Nodo raiz) {
            this.raiz = raiz;
            dibujar();
        }

        private void dibujar() {
            getChildren().clear();

            if (raiz == null) {
                Label vacio = new Label("Árbol vacío");
                vacio.setStyle("-fx-font-size: 20px; -fx-text-fill: #64748b; -fx-font-weight: bold;");
                vacio.layoutXProperty().bind(widthProperty().subtract(vacio.widthProperty()).divide(2));
                vacio.layoutYProperty().bind(heightProperty().subtract(vacio.heightProperty()).divide(2));
                getChildren().add(vacio);
                return;
            }

            double ancho = getWidth() <= 0 ? 620 : getWidth();
            double xInicial = ancho / 2;
            double yInicial = 60;
            double separacionInicial = Math.max(ancho / 4, 90);

            dibujarNodo(raiz, xInicial, yInicial, separacionInicial, true);
        }

        private void dibujarNodo(Nodo nodo, double x, double y, double separacion, boolean esRaiz) {
            if (nodo == null) {
                return;
            }

            double radio = 24;
            double siguienteY = y + 90;
            double nuevaSeparacion = Math.max(separacion / 1.8, 38);

            if (nodo.izquierdo != null) {
                double hijoX = x - separacion;
                double hijoY = siguienteY;
                dibujarLinea(x, y, hijoX, hijoY, radio);
                dibujarNodo(nodo.izquierdo, hijoX, hijoY, nuevaSeparacion, false);
            }

            if (nodo.derecho != null) {
                double hijoX = x + separacion;
                double hijoY = siguienteY;
                dibujarLinea(x, y, hijoX, hijoY, radio);
                dibujarNodo(nodo.derecho, hijoX, hijoY, nuevaSeparacion, false);
            }

            Circle sombra = new Circle(x + 3, y + 4, radio);
            sombra.setFill(Color.rgb(15, 23, 42, 0.22));

            Circle circulo = new Circle(x, y, radio);
            circulo.setStyle("""
                    -fx-fill: linear-gradient(to bottom, #60a5fa, #2563eb);
                    -fx-stroke: #1e3a8a;
                    -fx-stroke-width: 2;
                    """);

            Text texto = new Text(String.valueOf(nodo.dato));
            texto.setStyle("-fx-font-size: 14px; -fx-font-weight: bold; -fx-fill: white;");
            texto.applyCss();
            texto.setX(x - texto.getLayoutBounds().getWidth() / 2);
            texto.setY(y + 5);

            getChildren().addAll(sombra, circulo, texto);

            if (esRaiz) {
                Text etiquetaRaiz = new Text("R");
                etiquetaRaiz.setStyle("-fx-font-size: 16px; -fx-font-weight: bold; -fx-fill: #dc2626;");
                etiquetaRaiz.setX(x - 5);
                etiquetaRaiz.setY(y - radio - 10);
                getChildren().add(etiquetaRaiz);
            }
        }

        private void dibujarLinea(double x1, double y1, double x2, double y2, double radio) {
            double angulo = Math.atan2(y2 - y1, x2 - x1);

            double inicioX = x1 + Math.cos(angulo) * radio;
            double inicioY = y1 + Math.sin(angulo) * radio;
            double finX = x2 - Math.cos(angulo) * radio;
            double finY = y2 - Math.sin(angulo) * radio;

            Line linea = new Line(inicioX, inicioY, finX, finY);
            linea.setStrokeWidth(2.2);
            linea.setStroke(Color.rgb(100, 116, 139));
            getChildren().add(linea);
        }
    }

    static class Nodo {
        int dato;
        Nodo izquierdo;
        Nodo derecho;

        Nodo(int dato) {
            this.dato = dato;
        }
    }

    static class ArbolBinario {
        private Nodo raiz;

        public boolean estaVacio() {
            return raiz == null;
        }

        public boolean agregar(int dato) {
            if (raiz == null) {
                raiz = new Nodo(dato);
                return true;
            }
            return agregarRec(raiz, dato);
        }

        private boolean agregarRec(Nodo actual, int dato) {
            if (dato == actual.dato) {
                return false;
            }

            if (dato < actual.dato) {
                if (actual.izquierdo == null) {
                    actual.izquierdo = new Nodo(dato);
                    return true;
                }
                return agregarRec(actual.izquierdo, dato);
            }

            if (actual.derecho == null) {
                actual.derecho = new Nodo(dato);
                return true;
            }
            return agregarRec(actual.derecho, dato);
        }

        public boolean existe(int dato) {
            return buscarNodo(raiz, dato) != null;
        }

        private Nodo buscarNodo(Nodo actual, int dato) {
            if (actual == null || actual.dato == dato) {
                return actual;
            }
            return dato < actual.dato
                    ? buscarNodo(actual.izquierdo, dato)
                    : buscarNodo(actual.derecho, dato);
        }

        public int obtenerPeso() {
            return contarNodos(raiz);
        }

        private int contarNodos(Nodo nodo) {
            if (nodo == null) {
                return 0;
            }
            return 1 + contarNodos(nodo.izquierdo) + contarNodos(nodo.derecho);
        }

        public int obtenerAltura() {
            return altura(raiz);
        }

        private int altura(Nodo nodo) {
            if (nodo == null) {
                return 0;
            }
            return 1 + Math.max(altura(nodo.izquierdo), altura(nodo.derecho));
        }

        public int obtenerNivel(int dato) {
            return nivel(raiz, dato, 0);
        }

        private int nivel(Nodo nodo, int dato, int nivelActual) {
            if (nodo == null) {
                return -1;
            }
            if (nodo.dato == dato) {
                return nivelActual;
            }
            return dato < nodo.dato
                    ? nivel(nodo.izquierdo, dato, nivelActual + 1)
                    : nivel(nodo.derecho, dato, nivelActual + 1);
        }

        public int contarHojas() {
            return contarHojasRec(raiz);
        }

        private int contarHojasRec(Nodo nodo) {
            if (nodo == null) {
                return 0;
            }
            if (nodo.izquierdo == null && nodo.derecho == null) {
                return 1;
            }
            return contarHojasRec(nodo.izquierdo) + contarHojasRec(nodo.derecho);
        }

        public int obtenerMenor() {
            return obtenerNodoMenor().dato;
        }

        public Nodo obtenerNodoMenor() {
            if (raiz == null) {
                throw new NoSuchElementException("El árbol está vacío.");
            }
            Nodo actual = raiz;
            while (actual.izquierdo != null) {
                actual = actual.izquierdo;
            }
            return actual;
        }

        public Nodo obtenerNodoMayor() {
            if (raiz == null) {
                throw new NoSuchElementException("El árbol está vacío.");
            }
            Nodo actual = raiz;
            while (actual.derecho != null) {
                actual = actual.derecho;
            }
            return actual;
        }

        public boolean eliminar(int dato) {
            if (!existe(dato)) {
                return false;
            }
            raiz = eliminarRec(raiz, dato);
            return true;
        }

        private Nodo eliminarRec(Nodo actual, int dato) {
            if (actual == null) {
                return null;
            }

            if (dato < actual.dato) {
                actual.izquierdo = eliminarRec(actual.izquierdo, dato);
            } else if (dato > actual.dato) {
                actual.derecho = eliminarRec(actual.derecho, dato);
            } else {
                if (actual.izquierdo == null && actual.derecho == null) {
                    return null;
                }
                if (actual.izquierdo == null) {
                    return actual.derecho;
                }
                if (actual.derecho == null) {
                    return actual.izquierdo;
                }

                Nodo sucesor = obtenerMenorDesde(actual.derecho);
                actual.dato = sucesor.dato;
                actual.derecho = eliminarRec(actual.derecho, sucesor.dato);
            }

            return actual;
        }

        private Nodo obtenerMenorDesde(Nodo nodo) {
            Nodo actual = nodo;
            while (actual.izquierdo != null) {
                actual = actual.izquierdo;
            }
            return actual;
        }

        public List<Integer> inorden() {
            List<Integer> resultado = new ArrayList<>();
            inordenRec(raiz, resultado);
            return resultado;
        }

        private void inordenRec(Nodo nodo, List<Integer> resultado) {
            if (nodo != null) {
                inordenRec(nodo.izquierdo, resultado);
                resultado.add(nodo.dato);
                inordenRec(nodo.derecho, resultado);
            }
        }

        public List<Integer> preorden() {
            List<Integer> resultado = new ArrayList<>();
            preordenRec(raiz, resultado);
            return resultado;
        }

        private void preordenRec(Nodo nodo, List<Integer> resultado) {
            if (nodo != null) {
                resultado.add(nodo.dato);
                preordenRec(nodo.izquierdo, resultado);
                preordenRec(nodo.derecho, resultado);
            }
        }

        public List<Integer> postorden() {
            List<Integer> resultado = new ArrayList<>();
            postordenRec(raiz, resultado);
            return resultado;
        }

        private void postordenRec(Nodo nodo, List<Integer> resultado) {
            if (nodo != null) {
                postordenRec(nodo.izquierdo, resultado);
                postordenRec(nodo.derecho, resultado);
                resultado.add(nodo.dato);
            }
        }

        public List<Integer> imprimirAmplitud() {
            List<Integer> resultado = new ArrayList<>();
            if (raiz == null) {
                return resultado;
            }

            Queue<Nodo> cola = new LinkedList<>();
            cola.add(raiz);

            while (!cola.isEmpty()) {
                Nodo actual = cola.poll();
                resultado.add(actual.dato);

                if (actual.izquierdo != null) {
                    cola.add(actual.izquierdo);
                }
                if (actual.derecho != null) {
                    cola.add(actual.derecho);
                }
            }

            return resultado;
        }

        public void borrarArbol() {
            raiz = null;
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}