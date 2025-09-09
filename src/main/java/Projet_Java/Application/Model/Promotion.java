package Projet_Java.Application.Model;

public enum Promotion {
    I("Initiale"),
    A("En Alternance"),
    FC("Formation Continu");

    private String promotionName;

    public void setPromotionName(String promotionName) {
        this.promotionName = promotionName;
    }

    public String getPromotionName() {
        return promotionName;
    }

    Promotion(String promotionName) {
        this.promotionName = getPromotionName();
    }

}
