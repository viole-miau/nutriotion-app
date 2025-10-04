package nutrition_project.nutrition.service;

import nutrition_project.nutrition.dto.FoodDto;
import nutrition_project.nutrition.dto.LogDto;
import nutrition_project.nutrition.entities.Food;
import nutrition_project.nutrition.entities.Log;
import nutrition_project.nutrition.exception.FoodNotFoundException;
import nutrition_project.nutrition.exception.LogNotFoundException;
import nutrition_project.nutrition.mapper.LogMapper;
import nutrition_project.nutrition.repo.LogRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class LogServiceImpl implements LogService{

    @Autowired
    LogMapper logMapper;
    @Autowired
    LogRepo logRepo;

    @Override
    public Log createLog(LogDto logDto) {
        return logRepo.save(logMapper.convertLogDtoToLog(logDto));
    }

    @Override
    public Log editLog(LogDto logDto, int logId) {
        Log log=logMapper.convertLogDtoToLog(logDto);
        log.setId(logId);
        return logRepo.save(log);
    }

    @Override
    public void deleteLog(int logId) {
        if(!logRepo.existsById(logId)){
            throw new LogNotFoundException("log no. "+logId+" not found");
        }
        logRepo.deleteById(logId);
    }

    @Override
    public LogDto getLog(int logId) {
        Log log=logRepo.findById(logId).orElseThrow(()->
            new LogNotFoundException("log no. "+logId+" not found"));
        return logMapper.convertLogToLogDto(log);
    }

    @Override
    public List<LogDto> getAllLogs() {
        List<Log>logList=this.logRepo.findAll();
        List<LogDto>logDtoList=new ArrayList<>();

        for (Log log:logList){
            logDtoList.add(logMapper.convertLogToLogDto(log));
        }

        return logDtoList;
    }


}