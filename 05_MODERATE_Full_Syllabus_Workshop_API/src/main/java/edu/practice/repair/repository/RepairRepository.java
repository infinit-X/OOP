package edu.practice.repair.repository;

import edu.practice.repair.model.ExpressRepair;
import edu.practice.repair.model.RepairJob;
import edu.practice.repair.model.StandardRepair;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class RepairRepository {
    private final Map<Long, RepairJob> map = new ConcurrentHashMap<>();

    public RepairRepository() {
        map.put(301L, new StandardRepair(301, "LAB-301", 65, 15, true));
        map.put(302L, new StandardRepair(302, "DESK-302", 45, 10, false));
        // TODO after Task 2: seed ExpressRepair(303, "LAB-303", 121, 10, 15, true).
        map.put(303L, new ExpressRepair(303, "LAB-303", 121, 10, 15, true));
    }

    public Collection<RepairJob> all() {
        return List.copyOf(map.values());
    }

    public RepairJob find(long id) {
        return map.get(id);
    }

    public boolean exists(long id) {
        return map.containsKey(id);
    }

    public void save(RepairJob job) {
        map.put(job.getId(), job);
    }
}
