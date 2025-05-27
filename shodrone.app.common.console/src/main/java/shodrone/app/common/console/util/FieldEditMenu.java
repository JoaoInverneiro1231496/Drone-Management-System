package shodrone.app.common.console.util;

import eapli.framework.io.util.Console;

import java.util.LinkedHashMap;
import java.util.Map;

public class FieldEditMenu {
    private final Map<Integer, String> options = new LinkedHashMap<>();
    private final int exitOption;

    public FieldEditMenu(int exitOption) {
        this.exitOption = exitOption;
    }

    public void addOption(int number, String message){
        options.put(number, message);
    }

    public int showAndChooseOption(){
        System.out.println("\n--- Choose the field to edit ---");

        for (Map.Entry<Integer, String> entry : options.entrySet()) {
            System.out.println(entry.getKey() + ". " + entry.getValue());
        }

        return Console.readOption(1, options.size() - 1, exitOption);
    }
}
