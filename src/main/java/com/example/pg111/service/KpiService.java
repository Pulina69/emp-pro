package com.example.pg111.service;

import com.example.pg111.model.Kpi;
import com.example.pg111.model.Employee;
import com.example.pg111.repository.KpiRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class KpiService {
    private final KpiRepository kpiRepository;

    public KpiService(KpiRepository kpiRepository) {
        this.kpiRepository = kpiRepository;
    }

    public List<Kpi> getAllKpis() {
        return kpiRepository.findAll();
    }

    public Kpi addKpi(Kpi kpi) {
        return kpiRepository.save(kpi);
    }

    public List<Kpi> getKpisByEmployee(Employee employee) {
        return kpiRepository.findByEmployee(employee);
    }

    public void deleteKpi(Integer id) {
        kpiRepository.deleteById(id);
    }
}
