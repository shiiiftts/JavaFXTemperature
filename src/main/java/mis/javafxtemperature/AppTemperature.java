package mis.javafxtemperature;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

// 畫面程式：讀取輸入、顯示結果
public class AppTemperature extends Application {

    private Temperature temperature = new Temperature();

    @Override
    public void start(Stage stage) {
        // 1. 版面
        GridPane grid = new GridPane();
        grid.setAlignment(Pos.CENTER);
        grid.setHgap(10);
        grid.setVgap(15);
        grid.setPadding(new Insets(25));

        // 2. 元件
        Label titleLabel = new Label("溫度換算");
        titleLabel.setId("titleLabel");
        Label celsiusLabel = new Label("攝氏溫度 (°C)：");
        TextField celsiusField = new TextField();
        Button calcButton = new Button("換算");
        calcButton.setDefaultButton(true); // 按 Enter 也能換算
        Label resultLabel = new Label();
        resultLabel.setId("resultLabel");

        // 3. 放進格子：add(元件, 欄, 列)
        grid.add(titleLabel, 0, 0, 2, 1);
        grid.add(celsiusLabel, 0, 1);
        grid.add(celsiusField, 1, 1);
        grid.add(calcButton, 1, 2);
        grid.add(resultLabel, 0, 3, 2, 1);

        // 4. 按鈕事件
        calcButton.setOnAction(e -> {
            try {
                double c = Double.parseDouble(celsiusField.getText().trim());
                temperature.setCelsius(c);
                resultLabel.setText(String.format("%.1f °F，%s",
                        temperature.toFahrenheit(), temperature.suggest()));
            } catch (NumberFormatException ex) {
                resultLabel.setText("請輸入數字！");
            }
        });

        // 5. 視窗與 CSS
        Scene scene = new Scene(grid, 360, 240);
        scene.getStylesheets().add(getClass().getResource("/css/style.css").toExternalForm());
        stage.setTitle("溫度換算");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
