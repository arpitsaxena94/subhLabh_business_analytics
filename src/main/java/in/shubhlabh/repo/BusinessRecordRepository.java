package in.shubhlabh.repo;
import in.shubhlabh.model.BusinessRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.List;
public interface BusinessRecordRepository extends JpaRepository<BusinessRecord,Long> {
 List<BusinessRecord> findByDateBetweenOrderByDateDesc(LocalDate from, LocalDate to);
}
