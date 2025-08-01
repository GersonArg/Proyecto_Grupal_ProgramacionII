package View;

import Model.Colaborador;
import Model.Donacion;
import Model.Investigador;
import Model.Proyecto;
import Model.ProyectoEmprendimiento;
import javafx.application.Application;
import javafx.beans.binding.Bindings;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class RegistroProyectoView extends Application {

	private final ObservableList<Investigador> investigadoresDisponibles = FXCollections.observableArrayList();
	private final ObservableList<Proyecto> proyectosRegistrados = FXCollections.observableArrayList();

	@Override
	public void start(Stage primaryStage) {
		primaryStage.setTitle("Registro de Proyectos de Emprendimiento");

		// Campos para registrar proyecto
		TextField txtNombreResponsable = new TextField();
		TextField txtNombreProyecto = new TextField();
		TextArea txtDescripcion = new TextArea();
		TextField txtUrlVideo = new TextField();
		TextField txtMonto = new TextField();



		ComboBox<Investigador> comboInvestigadores = new ComboBox<>(investigadoresDisponibles);
		comboInvestigadores.setPromptText("Seleccionar investigador asociado");

		ListView<Investigador> listaAsociados = new ListView<>();
		ObservableList<Investigador> seleccionados = FXCollections.observableArrayList();
		listaAsociados.setItems(seleccionados);
		listaAsociados.setPrefHeight(100);

		Button btnAgregarInvestigador = new Button("Agregar Investigador");
		btnAgregarInvestigador.setOnAction(e -> {
			Investigador inv = comboInvestigadores.getValue();
			if (inv != null && !seleccionados.contains(inv) && seleccionados.size() < 4) {
				seleccionados.add(inv);
			}
		});

		Button btnRegistrar = new Button("Registrar Proyecto");
		btnRegistrar.setOnAction(e -> {
			try {
				String nombreResp = txtNombreResponsable.getText();
				String nombreProj = txtNombreProyecto.getText();
				String descripcion = txtDescripcion.getText();
				String url = txtUrlVideo.getText();
				double monto = Double.parseDouble(txtMonto.getText());

				Investigador responsable = new Investigador(nombreResp, nombreProj, descripcion);
				Set<Investigador> asociados = new HashSet<>(seleccionados);

				// Ventana de confirmación
				Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION);
				confirmacion.setTitle("Confirmación de Participación");
				confirmacion.setHeaderText("¿Desea confirmar la participación del investigador?");
				confirmacion.setContentText("Responsable: " + nombreResp + "\nProyecto: " + nombreProj);

				ButtonType btnSi = new ButtonType("Confirmar");
				ButtonType btnNo = new ButtonType("Cancelar");
				confirmacion.getButtonTypes().setAll(btnSi, btnNo);

				confirmacion.showAndWait().ifPresent(respuesta -> {
					if (respuesta == btnSi) {
						ProyectoEmprendimiento p = new ProyectoEmprendimiento(nombreProj, descripcion, url, responsable, monto, 0.0);
						p.getInvestigadorAsociado().addAll(asociados);
						proyectosRegistrados.add(p);

						// Mostrar información
						Alert info = new Alert(Alert.AlertType.INFORMATION);
						info.setTitle("Proyecto Confirmado");
						info.setHeaderText("Proyecto registrado exitosamente");
						info.setContentText("Investigador: " + responsable.getNombre()
						+ "\nProyecto: " + nombreProj
						+ "\nDescripción: " + descripcion);
						info.showAndWait();

						// Limpiar campos
						txtNombreResponsable.clear();
						txtNombreProyecto.clear();
						txtDescripcion.clear();
						txtUrlVideo.clear();
						txtMonto.clear();
						seleccionados.clear();
						comboInvestigadores.getSelectionModel().clearSelection();

					} else {
						Alert cancelado = new Alert(Alert.AlertType.INFORMATION);
						cancelado.setTitle("Registro Cancelado");
						cancelado.setHeaderText(null);
						cancelado.setContentText("El registro del proyecto fue cancelado por el investigador.");
						cancelado.showAndWait();
					}
				});

			} catch (NumberFormatException ex) {
				showAlert("Error", "Monto inválido");
			}
		});

		// Tabla de proyectos
		TableView<Proyecto> tablaProyectos = new TableView<>(proyectosRegistrados);
		TableColumn<Proyecto, String> colNombre = new TableColumn<>("Nombre Proyecto");
		colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
		TableColumn<Proyecto, Double> colMonto = new TableColumn<>("Monto");
		colMonto.setCellValueFactory(new PropertyValueFactory<>("montoObjetivo"));
		TableColumn<Proyecto, String> colResponsable = new TableColumn<>("Responsable");
		colResponsable.setCellValueFactory(cellData -> Bindings.createStringBinding(
				() -> cellData.getValue().getResponsable().getNombre()));

		tablaProyectos.getColumns().addAll(colNombre, colMonto, colResponsable);
		tablaProyectos.setPrefHeight(200);

		// Campos y botón para donar
		TextField txtNombreColab = new TextField();
		txtNombreColab.setPromptText("Nombre del colaborador");

		TextField txtMontoDonacion = new TextField();
		txtMontoDonacion.setPromptText("Monto a donar");

		Button btnDonar = new Button("Realizar Donación");
		btnDonar.setOnAction(e -> {
			Proyecto seleccionado = tablaProyectos.getSelectionModel().getSelectedItem();
			if (seleccionado == null) {
				showAlert("Error", "Debes seleccionar un proyecto de la tabla para donar.");
				return;
			}

			try {
				double monto = Double.parseDouble(txtMontoDonacion.getText());
				String nombreColab = txtNombreColab.getText().trim();

				if (nombreColab.isEmpty()) {
					throw new IllegalArgumentException("El nombre del colaborador no puede estar vacío.");
				}

				Donacion donacion = Donacion.crearDonacion(monto, new Colaborador(nombreColab), (ProyectoEmprendimiento) seleccionado);

				Alert alert = new Alert(Alert.AlertType.INFORMATION);
				alert.setTitle("Éxito");
				alert.setHeaderText(null);
				alert.setContentText("Donación registrada con éxito:\n" + donacion);
				alert.showAndWait();

			} catch (NumberFormatException ex) {
				showAlert("Error", "El monto ingresado no es válido.");
			} catch (IllegalArgumentException ex) {
				showAlert("Error", ex.getMessage());
			}
		});

		// Layout
		GridPane form = new GridPane();
		form.setPadding(new Insets(10));
		form.setVgap(5);
		form.setHgap(5);

		form.add(new Label("Nombre Responsable:"), 0, 0);
		form.add(txtNombreResponsable, 1, 0);
		form.add(new Label("Nombre Proyecto:"), 0, 3);
		form.add(txtNombreProyecto, 1, 3);
		form.add(new Label("Descripción:"), 0, 4);
		form.add(txtDescripcion, 1, 4);
		form.add(new Label("URL Video:"), 0, 5);
		form.add(txtUrlVideo, 1, 5);
		form.add(new Label("Monto objetivo:"), 0, 6);
		form.add(txtMonto, 1, 6);
		form.add(new Label("Investigadores Asociados:"), 0, 7);
		form.add(comboInvestigadores, 1, 7);
		form.add(btnAgregarInvestigador, 2, 7);
		form.add(listaAsociados, 1, 8);
		form.add(btnRegistrar, 1, 9);

		form.add(new Label("Nombre Colaborador:"), 0, 10);
		form.add(txtNombreColab, 1, 10);
		form.add(new Label("Monto Donación:"), 0, 11);
		form.add(txtMontoDonacion, 1, 11);
		form.add(btnDonar, 1, 12);

		VBox layout = new VBox(10, form, tablaProyectos);
		layout.setPadding(new Insets(10));

		primaryStage.setScene(new Scene(layout, 850, 700));
		primaryStage.show();

		// Investigadores iniciales
		investigadoresDisponibles.addAll(
				new Investigador("Ana", "ana@email.com", "ESPOL"),
				new Investigador("Luis", "luis@email.com", "EPN"),
				new Investigador("Lucía", "lucia@email.com", "ESPE"),
				new Investigador("Marco", "marco@email.com", "PUCE")
				);
	}

	private void showAlert(String titulo, String mensaje) {
		Alert alert = new Alert(Alert.AlertType.ERROR);
		alert.setTitle(titulo);
		alert.setHeaderText(null);
		alert.setContentText(mensaje);
		alert.showAndWait();
	}

	public static void main(String[] args) {
		launch(args);
	}
}