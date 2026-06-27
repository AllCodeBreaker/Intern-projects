import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Scanner;
public class API {
    public static void main(String args[])
    {    String API="f5c9aceba7364304a4051158261006";
    String city;
    String json="0";
       System.out.println("Enter a city name u want to check Weather:");
       Scanner fc=new Scanner(System.in);
       city=fc.nextLine();
       fc.close();
        String url ="https://api.weatherapi.com/v1/current.json?key="+ API+ "&q="+city;
        HttpClient client=HttpClient.newHttpClient();
        HttpRequest request=HttpRequest.newBuilder().uri(URI.create(url)).build();
        try{
        HttpResponse<String>response=client.send(request,HttpResponse.BodyHandlers.ofString());
        json = response.body();
        }
        catch(Exception e)
        {
           System.out.println("Error");
           e.printStackTrace();
        }
int start = json.indexOf("\"name\":\"") + 8;
int end = json.indexOf("\"", start);
  String cityName = json.substring(start, end);
  start = json.indexOf("\"temp_c\":") + 9;
end = json.indexOf(",", start);
String temp = json.substring(start, end);
start = json.indexOf("\"humidity\":") + 11;
end = json.indexOf(",", start);
String humidity = json.substring(start, end);
start = json.indexOf("\"text\":\"") + 8;
end = json.indexOf("\"", start);
String condition = json.substring(start, end);
        System.out.println("===========");
        System.out.println("Weather Log");
        System.out.println("===========");
        System.out.println("City      : " + cityName);
       System.out.println("Temp      : " + temp + "°C");
       System.out.println("Humidity  : " + humidity + "%");
       System.out.println("Condition : " + condition);
    }
}