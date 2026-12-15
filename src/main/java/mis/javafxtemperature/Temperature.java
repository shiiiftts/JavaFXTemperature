package mis.javafxtemperature;

// 計算類別：只負責計算，不放任何畫面元件
public class Temperature {

    private double celsius; // 攝氏溫度

    public void setCelsius(double c) {
        celsius = c;
    }

    // 華氏 = 攝氏 × 9 ÷ 5 + 32
    public double toFahrenheit() {
        return celsius * 9 / 5 + 32;
    }

    // 低於 15 度：冷；15 度到未滿 28 度：舒適；28 度以上：熱
    public String suggest() {
        if (celsius < 15) {
            return "冷";
        } else if (celsius < 28) {
            return "舒適";
        } else {
            return "熱";
        }
    }
}
