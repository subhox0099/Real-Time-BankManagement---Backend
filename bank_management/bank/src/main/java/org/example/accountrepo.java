package org.example;

import java.util.HashMap;
import java.util.Map;

public class accountrepo {
    private Map<Integer, account> repo = new HashMap<>();


    public void addaccount(account account){
        repo.put(account.getid(), account);
    }

    public account findbyid(int id){
        return repo.get(id);
    }
    public Map<Integer, account> getall(){
        return repo;
    }


    public boolean exists(int id){
        return repo.containsKey(id);
    }


}
