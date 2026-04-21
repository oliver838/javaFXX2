
package com.utazok.diaguii;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.FileChooser;

import java.io.File;
import java.util.ArrayList;
import java.util.Scanner;

public class HelloController {
    public ComboBox combo;
    public CheckBox feketefeher;
    public CheckBox szines;
    public Label darab;
    public ListView lista;
    @FXML
    private Label welcomeText;


    ArrayList<Dia> diak = new ArrayList<>();

    public void szur(){

        int ev = (int) combo.getSelectionModel().getSelectedItem();
        ArrayList<Dia> eves = new ArrayList<>();
        for(Dia u : diak){
            if(u.getEv() == ev) {
                eves.add(u);
            }
        }
        lista.getItems().clear();
        for(Dia d : eves){
            if(szines.isSelected() && d.getSzines().equals("I")){
                lista.getItems().add(d);
            }
            if(feketefeher.isSelected() && d.getSzines().equals("N")){
                lista.getItems().add(d);
            }
        }
    }
    public void feltolt(){
        int ev = (int) combo.getSelectionModel().getSelectedItem();
        lista.getItems().clear();
        for(Dia u : diak){
            if(u.getEv() == ev) {
                lista.getItems().add(u.toString());
                szur();
            }
        }
    }
    public void open(ActionEvent actionEvent) {
        try {
            FileChooser fc = new FileChooser();
            fc.setTitle("CSV fájl megnyitása");
            fc.getExtensionFilters().add(
                    new FileChooser.ExtensionFilter("CSV fájlok", "*.csv")
            );
            fc.setInitialDirectory(new File("./"));
            File file = fc.showOpenDialog(null);
            if (file == null) return;

            Scanner f = new Scanner(file, "utf-8");

            diak.clear();
            lista.getItems().clear();

            f.nextLine(); // fejléc átugrása


            while (f.hasNextLine()) {
                String[] adat = f.nextLine().split(";");
                Dia k = new Dia(adat[0],Integer.parseInt(adat[1]),Integer.parseInt(adat[2]),adat[3]);
                diak.add(k);


            }

            diak.sort((a, b) -> Integer.compare(a.getEv(), b.getEv()));
            for(Dia d : diak){
                if(!combo.getItems().contains(d.getEv())){
                    combo.getItems().add(d.getEv());}
            }

            combo.getSelectionModel().select(0);
            feltolt();

            f.close();
        } catch (Exception e) {
            System.err.println(e);
        }
    }

    public void close(ActionEvent actionEvent) {
        System.exit(0);
    }

    public void nevjegy(ActionEvent actionEvent) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Névjegy");
        alert.setHeaderText("Kígyók GUI alkalmazás");
        alert.setContentText("Készítette: Saját Neved\n2026");
        alert.showAndWait();
    }


}