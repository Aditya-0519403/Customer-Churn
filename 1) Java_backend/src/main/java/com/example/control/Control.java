package com.example.control;

import com.example.service.PythonServiceClient;
import com.example.user.UserRecord;
import com.example.access.DatabaseConduit;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.List;


@RestController
public class Control{

    @Autowired
    private PythonServiceClient pythonServiceClient;

    @Autowired
    private DatabaseConduit databaseconduit;

    @GetMapping("/api/churn")
    public List<UserRecord> response()
    {
        List<UserRecord> list = databaseconduit.fetchTrainData();
        List<UserRecord> list0 = databaseconduit.fetchTestData();
        List<UserRecord> list1 = pythonServiceClient.getService(list,list0);
        databaseconduit.insertAll(list1);
        return databaseconduit.ChurnProne();
    }
}
