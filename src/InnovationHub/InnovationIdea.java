/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package InnovationHub;

/**
 *
 * @author AHMED MAHAT SHIRE - 25131923
 */

public class InnovationIdea {
    private String title;
    private String category;
    private String status;
    private int impact;
    private String description;

    public InnovationIdea(String title, String category, String status, int impact, String description) {
        this.title = title;
        this.category = category;
        this.status = status;
        this.impact = impact;
        this.description = description;
    }

    
    public String getTitle() { return title; }
    public String getCategory() { return category; }
    public String getStatus() { return status; }
    public int getImpact() { return impact; }
    public String getDescription() { return description; }

    @Override
    public String toString() {
        return "Title: " + title +
               "\nCategory: " + category +
               "\nStatus: " + status +
               "\nImpact: " + impact +
               "\nDescription: " + description + "\n";
    }
}


