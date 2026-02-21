import Controller.URLController;
import Repo.URLRepo;
import Service.URLService;

import java.net.URI;

public class Main {
    public static void main(String[] args) {
        URLRepo urlRepo = new URLRepo();
        URLService urlService = new URLService(urlRepo);
        URLController urlController = new URLController(urlService);

        String url = "https://docs.google.com/spreadsheets/d/1zVQykZmCalEUYMnEh8vW5wfatI4573FARumAMd-0qQI/edit?gid=0#gid=0";

        if(!url.startsWith("http")){
            url = "https://"+url;
        }

        URI uri = URI.create(url);

        String baseURL = uri.getScheme() + "://" + uri.getHost();


        String shortcode = urlController.encode(url);
        System.out.println("tinyUrl is "+baseURL+"/"+shortcode);
        String longURl = urlController.decodeUrl(shortcode);

        System.out.println("LongURl is :"+longURl);

    }
}