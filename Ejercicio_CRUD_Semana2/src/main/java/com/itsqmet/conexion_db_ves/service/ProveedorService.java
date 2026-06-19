package com.itsqmet.conexion_db_ves.service;

import com.itsqmet.conexion_db_ves.model.Proveedor;
import com.itsqmet.conexion_db_ves.model.ProveedorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProveedorService {

    @Autowired
    private ProveedorRepository proveedorRepository;

    public List<Proveedor> obtenerTodo() {
        return proveedorRepository.findAll();
    }

    public Optional<Proveedor> buscarPorId(Long id) {
        return proveedorRepository.findById(id);
    }

    public Proveedor crear(Proveedor proveedor) {
        return proveedorRepository.save(proveedor);
    }

    public Optional<Proveedor> actualizar(Long id, Proveedor proveedor) {
        return proveedorRepository.findById(id)
                .map(proveedorExistente -> {

                    proveedorExistente.setNombre(proveedor.getNombre());
                    proveedorExistente.setEmpresa(proveedor.getEmpresa());
                    proveedorExistente.setTelefono(proveedor.getTelefono());

                    return proveedorRepository.save(proveedorExistente);
                });
    }

    public boolean eliminar(Long id) {
        if (proveedorRepository.existsById(id)) {
            proveedorRepository.deleteById(id);
            return true;
        }
        return false;
    }
}