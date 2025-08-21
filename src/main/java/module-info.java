module wildanidanialnafis.uaspbo {
    requires javafx.fxml;
    requires javafx.controls;
    requires spring.context;
    requires java.sql;
    requires lombok;
    requires jakarta.persistence;
    requires spring.beans;
    requires spring.web;
    requires jakarta.validation;
    requires spring.data.jpa;
    requires spring.tx;
    requires javafx.web;
    requires com.fasterxml.jackson.databind;

    opens wildanidanialnafis.uaspbo to javafx.fxml, javafx.controls;
    exports wildanidanialnafis.uaspbo;

    opens wildanidanialnafis.uaspbo.controller to javafx.fxml, javafx.controls;
    exports wildanidanialnafis.uaspbo.controller;

    opens wildanidanialnafis.uaspbo.model to javafx.fxml, javafx.controls;
    exports wildanidanialnafis.uaspbo.model;

}