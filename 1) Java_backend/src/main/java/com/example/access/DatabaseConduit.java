package com.example.access;

import com.example.repository.ManageRepository;
import com.example.user.UserRecord;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

@Service
public class DatabaseConduit
{
    private final ManageRepository manageRepository;

    public DatabaseConduit(ManageRepository manageRepository)
    {
        this.manageRepository=manageRepository;
    }

    public List<UserRecord> fetchTrainData()
    {
        Pageable limit = PageRequest.of(0,100);
        return manageRepository.findByTenureIsNotNullAndChurnIsNotNullAndTenureGreaterThanOrderByTenureAsc(8,limit);
    }

    public List<UserRecord> fetchTestData()
    {
        return manageRepository.findByChurnIsNullAndTenureLessThanEqual(8);
    }

    public void insertAll(List<UserRecord> list)
    {
        manageRepository.saveAll(list);
    }

    public List<UserRecord> ChurnProne()
    {
        return manageRepository.findByChurnAndTenureLessThanEqual(1,8);
    }
}