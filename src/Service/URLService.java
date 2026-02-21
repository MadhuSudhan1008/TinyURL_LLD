package Service;

import Entity.URLMapping;
import Repo.URLRepo;
import exception.URLUnavailabeException;

import java.util.Random;


public class URLService {
    URLRepo urlRepo;

    private static final String CHARSET="abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ1234567890";
    private static final int FINAL_LENGTH=5;
    Random random = new Random();

    public URLService(URLRepo urlRepo){
        this.urlRepo = urlRepo;
    }

    public String generateShortcode(){
        StringBuilder stringBuilder = new StringBuilder();
        for(int i=0;i<FINAL_LENGTH;i++){
            int idx = random.nextInt(CHARSET.length());
            stringBuilder.append(CHARSET.charAt(idx));
        }
        return stringBuilder.toString();
    }

    public String encodeURL(String url){

        String shortCode;
       do{
           shortCode = generateShortcode();
       }
       while (urlRepo.existsShortCode(shortCode));

       URLMapping urlMapping = new URLMapping(url,shortCode);

       urlRepo.save(shortCode,urlMapping);
       return shortCode;
    }

    public String decodeURL(String shortcode){
        URLMapping urlMappingobj = urlRepo.getLongUrl(shortcode);

        if(urlMappingobj==null){
            throw new URLUnavailabeException("Website is not encoded for given shortcode "+shortcode);
        }
        return urlMappingobj.getLongURL();
    }



}
