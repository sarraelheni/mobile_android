package com.example.shopapp.model;

public class Category {

    private int id;
    private String name;

    // Peut être null pour les catégories principales
    private Integer parentId;

    private int orderIndex;

    // --- UI / Brand Enhancements ---
    private String imageUrl;             // URL ou nom du drawable
    private String backgroundColorHex;   // Couleur de fond
    private boolean isFeatured;          // Mise en avant sur la page d'accueil
    private boolean showOnNavigation;    // Affiche dans la navigation principale

    // Optionnel : champs supplémentaires pour l’UI
    private String highlightColorHex;    // Couleur accent
    private String badgeLabel;           // Badge textuel
    private String iconStyle;            // Icône premium
    private int glowLevel;               // Niveau de glow
    private String animationType;        // Animation préférée

    // --- Constructeurs ---

    // Constructeur principal utilisé pour la DB
    public Category(int id,
                    String name,
                    Integer parentId,
                    int orderIndex,
                    String imageUrl,
                    String backgroundColorHex,
                    boolean isFeatured,
                    boolean showOnNavigation) {
        this.id = id;
        this.name = name;
        this.parentId = parentId;
        this.orderIndex = orderIndex;
        this.imageUrl = imageUrl;
        this.backgroundColorHex = backgroundColorHex;
        this.isFeatured = isFeatured;
        this.showOnNavigation = showOnNavigation;

        // Champs optionnels par défaut
        this.highlightColorHex = null;
        this.badgeLabel = null;
        this.iconStyle = null;
        this.glowLevel = 0;
        this.animationType = null;
    }

    // Constructeur complet (optionnel)
    public Category(int id,
                    String name,
                    Integer parentId,
                    int orderIndex,
                    String imageUrl,
                    String backgroundColorHex,
                    String highlightColorHex,
                    boolean isFeatured,
                    boolean showOnNavigation,
                    String badgeLabel,
                    String iconStyle,
                    int glowLevel,
                    String animationType) {
        this.id = id;
        this.name = name;
        this.parentId = parentId;
        this.orderIndex = orderIndex;
        this.imageUrl = imageUrl;
        this.backgroundColorHex = backgroundColorHex;
        this.highlightColorHex = highlightColorHex;
        this.isFeatured = isFeatured;
        this.showOnNavigation = showOnNavigation;
        this.badgeLabel = badgeLabel;
        this.iconStyle = iconStyle;
        this.glowLevel = glowLevel;
        this.animationType = animationType;
    }

    // --- Getters et Setters ---

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Integer getParentId() { return parentId; }
    public void setParentId(Integer parentId) { this.parentId = parentId; }

    public int getOrderIndex() { return orderIndex; }
    public void setOrderIndex(int orderIndex) { this.orderIndex = orderIndex; }

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }

    public String getBackgroundColorHex() { return backgroundColorHex; }
    public void setBackgroundColorHex(String backgroundColorHex) { this.backgroundColorHex = backgroundColorHex; }

    public boolean isFeatured() { return isFeatured; }
    public void setFeatured(boolean featured) { isFeatured = featured; }

    public boolean isShowOnNavigation() { return showOnNavigation; }
    public void setShowOnNavigation(boolean showOnNavigation) { this.showOnNavigation = showOnNavigation; }

    public String getHighlightColorHex() { return highlightColorHex; }
    public void setHighlightColorHex(String highlightColorHex) { this.highlightColorHex = highlightColorHex; }

    public String getBadgeLabel() { return badgeLabel; }
    public void setBadgeLabel(String badgeLabel) { this.badgeLabel = badgeLabel; }

    public String getIconStyle() { return iconStyle; }
    public void setIconStyle(String iconStyle) { this.iconStyle = iconStyle; }

    public int getGlowLevel() { return glowLevel; }
    public void setGlowLevel(int glowLevel) { this.glowLevel = glowLevel; }

    public String getAnimationType() { return animationType; }
    public void setAnimationType(String animationType) { this.animationType = animationType; }
}

