//package tinyUrl;
//
//@RestController
//@Requestmapping("/url")
//public class TinyUrlController {
//
//    private final TinyUrlService tinyUrlService;
//
//    @Autowired
//    public TinyUrlController(TinyUrlService tinyUrlService){
//        this.tinyUrlService = tinyUrlService;
//    }
//
//    // post api for registering new url
//    @Postmapping(path="/register/")
//    ResponseEntity<String> registerLongUrl(@RequestParam String longUrl){
//
//        String res = tinyUrlService.registerLongUrl(longUrl);
//        return new ResponseEntity<>(res,HttpStatus.ok);
//    }
//
//    // get api for fetching long url
//    @Postmapping(path="/register/")
//    ResponseEntity<String> getLongUrl(@RequestParam String shortUrl){
//
//        //cache implementation
//
//
//        String longUrl = tinyUrlService.getLongUrl(shortUrl);
//        return new ResponseEntity<>(longUrl,HttpStatus.ok);
//    }
//
//
//
//
//}
