package com.machete.circle3d;

public class FaqItem {
    private String title;
    private String content;
    private boolean expanded;

    public FaqItem(String title, String content) {
        this.title = title;
        this.content = content;
        this.expanded = false; // Initialize as collapsed
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public boolean isExpanded() {
        return expanded;
    }

    public void setExpanded(boolean expanded) {
        this.expanded = expanded;
    }
}

