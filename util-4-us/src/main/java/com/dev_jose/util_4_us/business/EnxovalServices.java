package com.dev_jose.util_4_us.business;

import com.dev_jose.util_4_us.infrastructure.entities.Enxoval;
import com.dev_jose.util_4_us.infrastructure.repository.EnxovalRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class EnxovalServices {
    private final EnxovalRepository repository;
    public EnxovalServices(EnxovalRepository repository) {
        this.repository = repository;
    }

    public List<Enxoval> listEnxovalItems(){
        return repository.findAll();
    };
}
