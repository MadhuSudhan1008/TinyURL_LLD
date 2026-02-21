package Entity;

public class URLMapping {
    private String LongURL;
    private String shortURL;

    public  URLMapping(){

    }
    public URLMapping(String LongURL, String shortURL){
        this.LongURL = LongURL;
        this.shortURL=shortURL;
    }

    public void setLongURL(String longURL) {
        LongURL = longURL;
    }

    public void setShortURL(String shortURL) {
        this.shortURL = shortURL;
    }

    public String getLongURL() {
        return LongURL;
    }

    public String getShortURL() {
        return shortURL;
    }

}
