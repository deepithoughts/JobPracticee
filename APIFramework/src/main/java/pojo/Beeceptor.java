package pojo;

public class Beeceptor {

    /*
      {
        "id": 9,
        "name": "Madge Bahringer",
        "company": "Kemmer - Pfannerstill",
        "username": "Julian10",
        "email": "Rex.Kulas53@hotmail.com",
        "address": "51048 Well Lane",
        "zip": "15938",
        "state": "North Carolina",
        "country": "South Africa",
        "phone": "(880) 780-6192 x224",
        "photo": "https://json-server.dev/ai-profiles/33.png"
    },
     */

    private int id;
    private String name;
    private String country;
    private String company;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getCompany() {
        return company;
    }

    public void setCompany(String company) {
        this.company = company;
    }


}
