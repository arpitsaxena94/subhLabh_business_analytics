package in.shubhlabh.controller;
import in.shubhlabh.model.BusinessRecord;
import in.shubhlabh.repo.BusinessRecordRepository;
import in.shubhlabh.repo.AppSettingRepository;
import in.shubhlabh.model.AppSetting;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.*;
@RestController @RequestMapping("/api")
@CrossOrigin(origins="*")
public class AnalyticsController {
 private final BusinessRecordRepository records; private final AppSettingRepository settings;
 public AnalyticsController(BusinessRecordRepository r,AppSettingRepository s){records=r;settings=s;}
 @GetMapping("/analytics")
 public Map<String,Object> analytics(@RequestParam(required=false) LocalDate from,@RequestParam(required=false) LocalDate to){
  List<BusinessRecord> list=(from!=null&&to!=null)?records.findByDateBetweenOrderByDateDesc(from,to):records.findAll();
  BigDecimal sales=BigDecimal.ZERO,purchases=BigDecimal.ZERO,expenses=BigDecimal.ZERO,cost=BigDecimal.ZERO;
  for(BusinessRecord r:list){switch(r.getType()){
   case "sale" -> {sales=sales.add(n(r.getAmount()));cost=cost.add(n(r.getCost()));}
   case "purchase" -> purchases=purchases.add(n(r.getAmount()));
   case "expense" -> expenses=expenses.add(n(r.getAmount()));
  }}
  BigDecimal gross=sales.subtract(cost),net=gross.subtract(expenses);
  return Map.of("sales",sales,"purchases",purchases,"expenses",expenses,"costOfGoods",cost,"grossProfit",gross,"netResult",net,"transactions",list.size());
 }
 private BigDecimal n(BigDecimal v){return v==null?BigDecimal.ZERO:v;}
 @GetMapping("/settings/target") public Map<String,String> getTarget(){return Map.of("target",settings.findById("monthlyTarget").map(AppSetting::getSettingValue).orElse("0"));}
 @PutMapping("/settings/target") public Map<String,String> setTarget(@RequestBody Map<String,String> body){
  String v=body.getOrDefault("target","0"); settings.save(new AppSetting("monthlyTarget",v)); return Map.of("target",v);
 }
}
