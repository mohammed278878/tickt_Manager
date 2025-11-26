
package mainapp;

import java.util.ArrayList;
import java.util.List;

class StadiumController {
    private List<Stadium> stadiums;

    public StadiumController() {
        this.stadiums = new ArrayList<>();
    }

    public void addStadium(Stadium stadium) {
        stadiums.add(stadium);
    }

    public void updateStadium(String name, Stadium updatedStadium) {
        for (int i = 0; i < stadiums.size(); i++) {
            if (stadiums.get(i).getName().equals(name)) {
                stadiums.set(i, updatedStadium);
                return;
            }
        }
    }

    public void deleteStadium(String name) {
        stadiums.removeIf(stadium -> stadium.getName().equals(name));
    }

    public Stadium searchStadium(String name) {
        for (Stadium stadium : stadiums) {
            if (stadium.getName().equals(name)) {
                return stadium;
            }
        }
        return null;
    }

    public List<Stadium> getAllStadiums() {
        return stadiums;
    }
}
