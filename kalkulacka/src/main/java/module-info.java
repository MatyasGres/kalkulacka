module cz.cernysps.kalkulacka {
    requires javafx.controls;
    requires javafx.fxml;


    opens cz.cernysps.kalkulacka to javafx.fxml;
    exports cz.cernysps.kalkulacka;
}