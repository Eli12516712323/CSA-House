public class House
{
    //create 4 instance variables (one String, one boolean, two integers)
    private String address;
    private boolean forSale;
    private int bedrooms;
    private int sqFeet;

    //create a default constructor
    public House()
    {
        address = "123 the street that is a street road lane avenue";
        forSale = true;
        bedrooms = 3;
        sqFeet = 2500;
    }
    //create a constructor
    public House(String houseAddress, boolean houseForSale, int houseBedrooms, int houseSqFeet)
    {
        address = houseAddress;
        forSale = houseForSale;
        bedrooms = houseBedrooms;
        sqFeet = houseSqFeet;
    }

    //create 4 accessors/"Getters"
    public String getAddress()
    {
        return address;
    }

    public boolean getforSale()
    {
        return forSale;
    }

    public int getBedrooms()
    {
        return bedrooms;
    }

    public int getSqFeet()
    {
        return sqFeet;
    }
    

    //create 4 mutators/"Setters"
    public void setAddress(String houseAddress)
    {
        address = houseAddress;
    }

    public void setforSale(boolean houseForSale)
    {
        forSale = houseForSale;
    }

    public void setBedrooms(int houseBedrooms)
    {
        bedrooms = houseBedrooms;
    }

    public void setsqFeet(int houseSqFeet)
    {
        sqFeet = houseSqFeet;
    }
    //create a toString method
    public String toString()
    {
        return "House is at " +address+ " it has " +bedrooms+ " bedrooms, " +"is " +sqFeet+ " sq feet, " + "for sale:" +forSale;
    }

    //create a .equals method
    public boolean equals(House other)
    {
        return other != null&&
            other.getAddress().equals(address) &&
            other.getforSale() == forSale &&
            other.getBedrooms() == bedrooms &&
            other.getSqFeet() == sqFeet ;
    }

    //public int printShowingSchedule(int startHour, int endHour, int showingMinutes)
    /*create a method that prints the showing schedule
    * by asking the user for a showing start time, showing
    * end time, and how long each showing will last. Return the
    * number of possible showings during that time frame.
    */
    public int printShowingSchedule(int startHour, int endHour, int showingMinutes)
    {
        int showCount = 0;
        int endMinute =endHour*60;
        int currentMinute = startHour*60;
        
        if (currentMinute>=endMinute)
        {
            return showCount;
        }
        
        while (showingMinutes+startMinute<=endMinute)
            {
                int hour = currentMinute/60;
                int minute = currentMinute%60;
                if (minute<10)
                {
                    System.out.println((hour)+":0"+(minute));
                }
                else
                {
                    System.out.println((hour)+":"+(minute));
                }
                showCount++;
                currentMinute+=showingMinutes;
            }
            return showCount;
    }
}
