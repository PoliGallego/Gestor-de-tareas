package reportes.app.application.service;

import lombok.RequiredArgsConstructor;
import reportes.app.domain.model.RegistroPanel;
import reportes.app.domain.port.in.IngestarRegistroPanelUseCase;
import reportes.app.domain.port.out.RegistroPanelRepositoryPort;

@RequiredArgsConstructor
public class IngestarRegistroPanelService implements IngestarRegistroPanelUseCase {

    private final RegistroPanelRepositoryPort repositorio;

    @Override
    public void ejecutar(Comando comando) {
        RegistroPanel nuevoRegistro = RegistroPanel.builder()
                .panelIdOriginal(comando.panelIdOriginal())
                .propietarioId(comando.propietarioId())
                .estado(comando.estado())
                .fechaInicio(comando.fechaInicio())
                .fechaFin(comando.fechaFin())
                .fechaCompletado(comando.fechaCompletado())
                .build();
        repositorio.guardar(nuevoRegistro);
    }

    @Override 
    public void ejecutarEliminar(Comando comando) {
        repositorio.eliminar(comando.panelIdOriginal());
    }
}