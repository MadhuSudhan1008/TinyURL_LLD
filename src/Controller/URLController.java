package Controller;

import Service.URLService;

public class URLController {
    URLService urlService;

    public URLController(URLService urlService){
        this.urlService = urlService;
    }

    public String encode(String url) {
       return urlService.encodeURL(url);
    }

    public String decodeUrl(String shortcode){
       return urlService.decodeURL(shortcode);
    }

}
