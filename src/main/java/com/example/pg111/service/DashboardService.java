package com.example.pg111.service;

import com.example.pg111.repository.*;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.function.Supplier;

@Service
public class DashboardService {
    private final EmployeeRepository employeeRepository;
    private final ApplicationRepository applicationRepository;
    private final LeaveRequestRepository leaveRequestRepository;
    private final PerformanceReviewRepository performanceReviewRepository;

    public DashboardService(EmployeeRepository employeeRepository,
                             ApplicationRepository applicationRepository,
                             LeaveRequestRepository leaveRequestRepository,
                             PerformanceReviewRepository performanceReviewRepository) {
        this.employeeRepository = employeeRepository;
        this.applicationRepository = applicationRepository;
        this.leaveRequestRepository = leaveRequestRepository;
        this.performanceReviewRepository = performanceReviewRepository;
    }

    public Map<String,Object> adminChartData() {
        Map<String,Object> map = new LinkedHashMap<>();

        // Without department relation, approximate employee distribution by total count under a single bucket
        long totalEmployees = employeeRepository.count();
        Map<String,Long> empMap = new LinkedHashMap<>();
        empMap.put("Employees", totalEmployees);
        map.put("employeeDistribution", empMap);

        map.put("recruitmentPipeline", safeRows(applicationRepository::countByStatus));
        map.put("leaveOverview", safeRows(leaveRequestRepository::countByStatus));
        map.put("performanceRatings", bucketRatings(performanceReviewRepository.findAllRatings()));

        return map;
    }

    private Map<String,Long> rowsToMap(List<Object[]> rows){
        Map<String,Long> m = new LinkedHashMap<>();
        for(Object[] r: rows){
            if(r==null || r.length<2) continue;
            String key = String.valueOf(r[0]);
            Number n = (r[1] instanceof Number)? (Number) r[1] : 0;
            m.put(key, n.longValue());
        }
        return m;
    }

    private Map<String,Long> safeRows(Supplier<List<Object[]>> supplier){
        try { return rowsToMap(supplier.get()); } catch(Exception e){ return Map.of(); }
    }

    private Map<String,Long> bucketRatings(List<Double> ratings){
        long excellent=0, good=0, average=0, needs=0;
        if(ratings!=null){
            for(Double d: ratings){
                if(d==null) continue;
                if(d >= 4.5) excellent++; else if(d >= 3.5) good++; else if(d >= 2.5) average++; else needs++;
            }
        }
        Map<String,Long> m = new LinkedHashMap<>();
        m.put("Excellent", excellent);
        m.put("Good", good);
        m.put("Average", average);
        m.put("Needs Improvement", needs);
        return m;
    }
}
