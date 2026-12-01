package dashboard.app.application.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import dashboard.app.application.ports.input.DashboardServicePort;
import dashboard.app.application.ports.input.PanelRemoteServicePort;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class DashboardService implements DashboardServicePort {

    private final PanelRemoteServicePort panelService;

    @Override
    public Map<String, Integer> getTasksInfo(String token) {
        try {
            List<Map<String, String>> panels = panelService.listPanels(token);
            Integer tt = 0, tc = 0, tp = 0, pt = 0;

            for (Map<String, String> panel : panels) {
                tt++;

                if (panel.get("estado").equals("PENDIENTE")) {
                    pt++;
                } else if (panel.get("estado").equals("EN_PROGRESO")) {
                    tp++;
                } else if (panel.get("estado").equals("COMPLETADO")) {
                    tc++;
                }
            }
            return Map.of("tt", tt, "tc", tc, "tp", tp, "pt", pt);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public List<Map<String, String>> getInProgressTasks(String token) {
        try {

            return consultarTareasEstado(token, "EN_PROGRESO");
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public List<Map<String, String>> getPendingTasks(String token) {
        try {
        	return consultarTareasEstado(token, "PENDIENTE");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
    
    private List<Map<String, String>> consultarTareasEstado(String token, String estado){
    	
    	List<Map<String, String>> panels = panelService.listPanels(token);
        
        return  panels.stream()
        .filter(panel -> estado.equals(panel.get("estado")))
        .collect(Collectors.toCollection(ArrayList::new));
        
    }

}
