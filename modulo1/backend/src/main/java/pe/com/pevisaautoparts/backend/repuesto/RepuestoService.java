package pe.com.pevisaautoparts.backend.repuesto;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

//Contiene la logica de negocio
@Service
public class RepuestoService {


    private final List<Repuesto> repuestos = List.of(
            new Repuesto(1L, "FLT-001", "Filtro de aceite", "MANN", "Filtros", 25, new BigDecimal("35.90")),
            new Repuesto(2L, "FLT-002", "Filtro de aire", "BOSCH", "Filtros", 18, new BigDecimal("48.50")),
            new Repuesto(3L, "FLT-003", "Filtro de combustible", "MAHLE", "Filtros", 12, new BigDecimal("42.00")),
            new Repuesto(4L, "BRK-001", "Pastillas de freno delanteras", "BREMBO", "Frenos", 15, new BigDecimal("120.00")),
            new Repuesto(5L, "BRK-002", "Disco de freno", "TRW", "Frenos", 10, new BigDecimal("185.90")),
            new Repuesto(6L, "SPK-001", "Bujía de encendido", "NGK", "Encendido", 40, new BigDecimal("18.50")),
            new Repuesto(7L, "BAT-001", "Batería 12V", "BOSCH", "Electricidad", 8, new BigDecimal("320.00")),
            new Repuesto(8L, "SUS-001", "Amortiguador delantero", "KYB", "Suspensión", 6, new BigDecimal("250.00")),
            new Repuesto(9L, "BEL-001", "Correa de distribución", "GATES", "Motor", 14, new BigDecimal("95.00")),
            new Repuesto(10L, "CLT-001", "Kit de embrague", "LUK", "Transmisión", 5, new BigDecimal("480.00"))
    );

    //metodos para consultar los repuestos

    public List<Repuesto> listar() {
        return  repuestos;
    }

    //metodo q retorna un optional
    public Optional<Repuesto> buscarPorId(Long id) {
        return repuestos.stream()
                //por cada repuesto, compara su id con el id q se pasa por parametro
                .filter(repuesto -> repuesto.id().equals(id))
                .findFirst();//Retorna el primer objeto q cumple la condicion
    }



}
