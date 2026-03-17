package org.luv2code.cache;

import org.luv2code.entity.ConfigJournal;
import org.luv2code.repository.ConfigJournalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class AppCache {

    public enum keys{
        WEATHER_API
    }

    @Autowired
    private ConfigJournalRepository configJournalRepository;

    public Map<String, String> app_Cache;

    @PostConstruct
    public void init() {
        app_Cache = new HashMap<>();
        List<ConfigJournal> all = configJournalRepository.findAll();

        for (ConfigJournal configJournal : all) {
            app_Cache.put(configJournal.getKey(), configJournal.getValue());
        }


    }
}
