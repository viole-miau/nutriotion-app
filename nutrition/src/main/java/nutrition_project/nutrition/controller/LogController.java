package nutrition_project.nutrition.controller;

import nutrition_project.nutrition.dto.LogDto;
import nutrition_project.nutrition.mapper.LogMapper;
import nutrition_project.nutrition.service.LogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/log")
public class LogController {

    @Autowired
    LogService logService;
    @Autowired
    LogMapper logMapper;

    @PostMapping("/createlog")
    public ResponseEntity<LogDto> createlog(@RequestBody LogDto logDto){
        LogDto savedlog=logMapper.convertLogToLogDto(logService.createLog(logDto));
        return ResponseEntity.status(HttpStatus.CREATED).body(savedlog);
    }
    @GetMapping("/getlog/{id}")
    public ResponseEntity<LogDto>getlogById(@PathVariable int id){
        LogDto logDto=logService.getLog(id);
        return ResponseEntity.ok(logDto);
    }
    @GetMapping("getAlllogs")
    public ResponseEntity<List<LogDto>>getAlllogs(){
        List<LogDto>logDtoList=logService.getAllLogs();
        return ResponseEntity.ok(logDtoList);
    }
    @PutMapping("editlog/{id}")
    public ResponseEntity<LogDto>editlog(@PathVariable int logId,
                                         @RequestBody LogDto logDto){
        return ResponseEntity.ok(logMapper.convertLogToLogDto(logService.editLog
                (logDto,logId)));
    }
    @DeleteMapping("deletelog/{id}")
    public ResponseEntity<Void>deletelog(@PathVariable int logId){
        logService.deleteLog(logId);
        return ResponseEntity.noContent().build();
    }

}
