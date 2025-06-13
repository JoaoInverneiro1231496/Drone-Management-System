package shodrone.showProposalPluginManagement.domain;

import shodrone.showProposalManagement.domain.ShowProposal;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ProposalFiller {
    public static Map<String, Object> getPlaceholders(ShowProposal showProposal) {
        Map<String, Object> values = new HashMap<>();
        LocalDate now = LocalDate.now();

        values.put("[Customer Representative Name]", showProposal.showRequest().getCustomer().representatives().iterator().next());
        values.put("[Company name]", showProposal.showRequest().getCustomer().name());
        values.put("[Address with postal code and country]", showProposal.showRequest().getCustomer().address());
        values.put("[VAT Number]", showProposal.showRequest().getCustomer().identity());
        values.put("[proposal number]", showProposal.identity());
        values.put("[date]", now.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
        //values.put("[link to show's simulation video]", showProposal.video());
        //values.put("[link to show video]", showProposal.video());
        values.put("[valor do seguro]", "1500,00€");
        values.put("[insurance amount]", "1500,00€");
        //values.put("[CRM Manager Name]", user.name());
        values.put("[show proposal number]", showProposal.identity());
        values.put("[GPS coordinates of the location]", "FALTAAAAAAAAAAAAAAAA AQUIIIIIIIIIIIII");
        values.put("[date of the event]", showProposal.date());
        values.put("[time of the event]", showProposal.time());
        values.put("[duration]", showProposal.duration());

        values.put("list.drones", List.of(
                Map.of("[model]", "DJI Phantom", "[quantity]", "3"),
                Map.of("[model]", "Parrot Anafi", "[quantity]", "2")));

        values.put("list.figures", List.of(
                Map.of("[position in show]", "1", "[figure name]", "Coração"),
                Map.of("[position in show]", "2", "[figure name]", "Estrela")));

        /*List<Map<String, String>> droneModels = new ArrayList<>();

        for (Pair<String, Integer> droneModel : showProposal.models()){
            droneModels.add(Map.of("[model]", droneModel.getFirst(), "[quantity]", droneModel.getSecond().toString()));
        }

        List<Map<String, String>> figures = new ArrayList<>();

        for (Pair<Integer, String> figure : showProposal.figures()){
            figures.add(Map.of("[position in show]", figure.getFirst().toString(), "[figure name]", figure.getSecond()));
        }

        values.put("list.drones", droneModels);
        values.put("list.figures", figures);*/


        values.put("[page break]", "\f");

        return values;
    }
}
