package in.shubhlabh.controller;
import in.shubhlabh.model.BusinessRecord;
import in.shubhlabh.repo.BusinessRecordRepository;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;
@RestController @RequestMapping("/api/records")
@CrossOrigin(origins="*")
public class RecordController {
 private final BusinessRecordRepository repo;
 public RecordController(BusinessRecordRepository repo){this.repo=repo;}
 @GetMapping public List<BusinessRecord> all(@RequestParam(required=false) LocalDate from,@RequestParam(required=false) LocalDate to){
  if(from!=null && to!=null) return repo.findByDateBetweenOrderByDateDesc(from,to);
  return repo.findAll();
 }
 @PostMapping public BusinessRecord create(@Valid @RequestBody BusinessRecord r){
  if(!List.of("sale","purchase","expense").contains(r.getType())) throw new IllegalArgumentException("type must be sale, purchase or expense");
  return repo.save(r);
 }
 @PutMapping("/{id}") public BusinessRecord update(@PathVariable Long id,@Valid @RequestBody BusinessRecord r){
  BusinessRecord old=repo.findById(id).orElseThrow();
  r.setId(old.getId()); return repo.save(r);
 }
 @DeleteMapping("/{id}") public void delete(@PathVariable Long id){repo.deleteById(id);}
}
