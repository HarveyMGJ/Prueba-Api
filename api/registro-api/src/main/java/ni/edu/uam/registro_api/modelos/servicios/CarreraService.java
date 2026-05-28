package ni.edu.uam.registro_api.modelos.servicios;

import ni.edu.uam.registro_api.modelos.Carrera;
import ni.edu.uam.registro_api.modelos.repository.CarreraRepo;
import org.springframework.stereotype.Service;

@Service
public class CarreraService {

    private final CarreraRepo carreraRepo;

    public CarreraService(CarreraRepo carreraRepo) {
        this.carreraRepo = carreraRepo;
    }

    public List<Carrera> getAllCarreras() {
        return this.carreraRepo.findAll();
    }

    public Carrera getCarreraById(Long id) {
        return carreraRepo.findById(id).orElse(null);
    }

    public Carrera saveCarrera(Carrera carrera) {
        return carreraRepo.save(carrera);
    }

    public void deleteCarrera(Long id) {
        carreraRepo.deleteById(id);
    }
}
