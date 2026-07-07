//package tinyUrl;
//
//
//@Service
//public class TinyUrlService {
//
//    @Autowired
//    private TinyUrlRepository tinyUrlRepository;
//
//    public String registerLongUrl(String longUrl){
//
//        tinyUrlRepository.registerLongUrl(longUrl,shortUrl);
//        return shortUrl;
//
//    }
//
//    public String getLongUrl(String shortUrl){
//
//        return tinyUrlRepository.findByShortUrl(shortUrl);
//    }
//
//    private String getEncodedShortUrl(String longUrl){
//
//        // eoncoding logic
//        // BASE 62 enocding for small length of tinyUrl
//        // BASE 62 - 0-9,a-z, A-Z
//
//    }
//
//    // DB
//    id - BIGINT - Primary Key - AutoIncrement
//    long_Url - VARCHAR(100) - NOT NULL
//    short_Url - VARCHAR(10) - UNIQUE NOT Null
//
//
//}
