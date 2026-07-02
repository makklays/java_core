/**
 * company: TechMatrix18
 * author: Alexander Kuziv 
 * date: 01.05.2026
 */

// The java.time package 
// The LocalDateTime class 

// current date 
LocalDate myObj = LocalDate.now(); 

// 2024-11-03 
System.out.println(myObj); 

// Formatter 
private static final Logger log = LoggerFactory.getLogger(CurrencyController.class);
private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss");

log.info("Fetching base currencies at {}", LocalDateTime.now().format(formatter));


//
