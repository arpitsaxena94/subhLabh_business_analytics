package in.shubhlabh.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;
@Entity @Table(name="business_records")
public class BusinessRecord {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @NotBlank @Column(nullable=false,length=20) private String type;
 @NotNull @Column(nullable=false) private LocalDate date;
 @NotBlank @Column(nullable=false,length=100) private String category;
 @NotBlank @Column(nullable=false,length=180) private String description;
 @DecimalMin("0.0") private BigDecimal qty=BigDecimal.ONE;
 @NotNull @DecimalMin("0.01") @Column(nullable=false,precision=14,scale=2) private BigDecimal amount;
 @DecimalMin("0.0") @Column(precision=14,scale=2) private BigDecimal cost=BigDecimal.ZERO;
 @Column(length=40) private String mode="Cash";
 @Column(length=80) private String reference;
 @Column(length=500) private String notes;
 public Long getId(){return id;} public void setId(Long v){id=v;}
 public String getType(){return type;} public void setType(String v){type=v;}
 public LocalDate getDate(){return date;} public void setDate(LocalDate v){date=v;}
 public String getCategory(){return category;} public void setCategory(String v){category=v;}
 public String getDescription(){return description;} public void setDescription(String v){description=v;}
 public BigDecimal getQty(){return qty;} public void setQty(BigDecimal v){qty=v;}
 public BigDecimal getAmount(){return amount;} public void setAmount(BigDecimal v){amount=v;}
 public BigDecimal getCost(){return cost;} public void setCost(BigDecimal v){cost=v;}
 public String getMode(){return mode;} public void setMode(String v){mode=v;}
 public String getReference(){return reference;} public void setReference(String v){reference=v;}
 public String getNotes(){return notes;} public void setNotes(String v){notes=v;}
}
