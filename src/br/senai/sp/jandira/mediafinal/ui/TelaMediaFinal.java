package br.senai.sp.jandira.mediafinal.ui;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.Optional;


public class TelaMediaFinal extends Application {

    VBox painelResultado;
    TextField tfNomeAluno;
    TextField tfNota1;
    TextField tfNota2 ;
    TextField tfNota3;
    TextField tfNota4 ;

    @Override
    public void start(Stage stage) throws Exception {
        stage.setWidth(600);
        stage.setHeight(500);

        stage.setResizable(false);

        stage.setTitle("Média Final");

        // Criar o painel principal (root)
        BorderPane root  = new BorderPane();

        //Criar o label com o titulo da tela
        Label titulo = new Label();
        titulo.setText("Escola SENAI \"Prof. Vicente Amato\"");
        titulo.setStyle("-fx-font-size:22; -fx-textfill: white");
        titulo.setPadding(new Insets(10,0,10,10));

        // Criando Hbox e colocando o título
        HBox painelSuperior = new HBox();
        painelSuperior.getChildren().addAll(titulo);
        painelSuperior.setStyle("-fx-background-color: #f6a1f6");

        //Criação formulário
        VBox painelFormulario = new VBox();
        Label lblNomeAluno = new Label("Nome do aluno:");
        Label lblNota1 = new Label("Nota 1:");
        Label lblNota2 = new Label("Nota 2:");
        Label lblNota3 = new Label("Nota 3:");
        Label lblNota4 = new Label("Nota 4:");

        painelFormulario.setPadding(new Insets(15));
        painelFormulario.setStyle("-fx-background-color: #f8a7ee");
        painelFormulario.setAlignment(Pos.CENTER);

       tfNomeAluno = new TextField();
        tfNota1 = new TextField();
        tfNota2 = new TextField();
        tfNota3= new TextField();
        tfNota4 = new TextField();
        painelFormulario.getChildren().addAll(

                lblNomeAluno, tfNomeAluno,
                lblNota1, tfNota1,
                lblNota2, tfNota2,
                lblNota3, tfNota3,
                lblNota4, tfNota4

        );

        VBox painelBotoes = new VBox();
        painelBotoes.setPadding(new Insets(0,15,0,0));
painelBotoes.setSpacing(5);
painelBotoes.setAlignment(Pos.CENTER);
        Button btCalcularMedia = new Button("Calcular Média:");

        Button btLimpar = new Button("Limpar");

        Button btsair = new Button("Sair");

        btLimpar.setPrefWidth(150);
        btLimpar.setPrefHeight(75);
        btLimpar.setPadding(new Insets(0,10,0,0));
        btsair.setPrefWidth(150);

        btsair.setPrefHeight(75);

        painelBotoes.setStyle("-fx-background-color: #efbdfd");
        painelBotoes.getChildren().addAll(
                btsair,
                btLimpar,
                btCalcularMedia);

        painelResultado = new VBox();
        Label lblresultadofinal = new Label("Resultados");
        Label lblnomealuno = new Label("Nome do Aluno");
        Label lblmediafinal = new Label("Média");
        Label lblresultados = new Label("Situação");

        lblresultadofinal.setStyle("-fx-text-fill: #ffffff");
        lblNomeAluno.setStyle("-fx-text-fill: #ffffff");
        lblmediafinal.setStyle("-fx-text-fill: #ffffff");


        painelResultado.setStyle("-fx-background-color: #faadfa");
        painelResultado.getChildren().addAll(lblNomeAluno,lblmediafinal,lblresultadofinal);

        //Adicionando conteúdo ao root
        root.setTop(painelSuperior);
        root.setCenter(painelFormulario);
        root.setRight(painelBotoes);
        root.setBottom(painelResultado);
        // colocando título no topo
        root.setTop(painelSuperior);







        //Criar o objeto Scene
        Scene scene = new Scene(root);

        //Colocar a cena no stage
        stage.setScene(scene);

        stage.show();

        //*** Interceptar cliques nos botões ***//
        btCalcularMedia.setOnAction(e -> {
           String nomealuno = tfNomeAluno.getText();
           lblNomeAluno.setText("Nome do aluno : "+ nomealuno);
           System.out.println(nomealuno);

            String nota1 = tfNota1.getText();
            String nota2 = tfNota2.getText();
            String nota3 = tfNota3.getText();
            String nota4 = tfNota4.getText();

        double media = calcularMedia(nota1, nota2, nota3, nota4);
    String mediaFormatada = String.format("%.2f", media);
    lblmediafinal.setText("Média final" + mediaFormatada);
            lblresultados.setText("Média final" + media);

            lblresultadofinal.setText("média final :" + media);

            String situação = definirSituacao(media);
            lblresultadofinal.setText("Situação" + lblresultadofinal);

        });
btLimpar.setOnAction(e -> {
    tfNomeAluno.setText("");
    tfNota1.setText("");
    tfNota2.setText("");
    tfNota3.setText("");
    tfNota4.setText("");
    lblnomealuno.setText("");
    lblmediafinal.setText("");
    lblresultadofinal.setText("-fx-background-color: #pink");
    tfNomeAluno.requestFocus();
});

btsair.setOnAction(e -> {
    Alert alerta = new Alert(Alert.AlertType.CONFIRMATION);
    Optional resposta = alerta.showAndWait();
    System.out.println(resposta.get().toString());


    if (resposta.get() == ButtonType.OK){
        System.exit(0);
    }
});
    }
    private double calcularMedia(String n1, String n2, String n3, String n4) {
    double nota1 = Double.parseDouble(n1);
    double nota2 = Double.parseDouble(n2);
    double nota3 = Double.parseDouble(n3);
    double nota4 = Double.parseDouble(n4);
    double media = (nota1 + nota2 + nota3 + nota4) / 4;
        return media;
    }

    private String definirSituacao(double media){
        if (media <4){
            painelResultado.setStyle("-fx-background-color: red");
            return "REPROVADO";
        }

        else if
        (media >= 6.0){
            painelResultado.setStyle("-fx-background-color: green");
            return "APROVADO";}

            else{
                painelResultado.setStyle("-fx-background-color: orange");
            return "RECUPERAÇÃO";
        }
    }

    private boolean validarEntrada(){
        if (tfNomeAluno.getText().isEmpty()){
            mostrarAlerta(Alert.AlertType.ERROR, "Preencha o nome do Aluno");
            tfNomeAluno.requestFocus();
            return false;
        }
        else if (tfNota1.getText().isEmpty()){
            mostrarAlerta(Alert.AlertType.ERROR,"Preencha a nota 1");
            tfNota1.requestFocus();
        } else if (tfNota2.getText().isEmpty()) {
        mostrarAlerta(Alert.AlertType.ERROR,"Preencha a nota 2");
        tfNota2.requestFocus();
        }
        else if (tfNota3.getText().isEmpty()) {
            mostrarAlerta(Alert.AlertType.ERROR,"Preencha a nota 3");
            tfNota3.requestFocus();
        }
        else if (tfNota4.getText().isEmpty()) {
            mostrarAlerta(Alert.AlertType.ERROR,"Preencha a nota 4");
            tfNota4.requestFocus();
        }
    }

    private boolean mostrarAlerta(Alert.AlertType tipo, String mensagem){
        Alert alerta  = new Alert(tipo, mensagem);
        alerta.showAndWait();
    }

}
