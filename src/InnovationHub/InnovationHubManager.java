/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package InnovationHub;

/**
 *
 * @author AHMED MAHAT SHIRE - 25131923
 */

import java.util.ArrayList;

public class InnovationHubManager {

    private ArrayList<InnovationIdea> ideas;

    public InnovationHubManager() {
        ideas = new ArrayList<>();
    }

    public void addIdea(InnovationIdea idea) {
        ideas.add(idea);
    }

    public ArrayList<InnovationIdea> getAllIdeas() {
        return ideas;
    }

    public InnovationIdea searchByTitle(String title) {
        for (InnovationIdea idea : ideas) {
            if (idea.getTitle().equalsIgnoreCase(title)) {
                return idea;
            }
        }
        return null;
    }

    public boolean deleteByTitle(String title) {
        InnovationIdea toDelete = searchByTitle(title);
        if (toDelete != null) {
            ideas.remove(toDelete);
            return true;
        }
        return false;
    }
}

