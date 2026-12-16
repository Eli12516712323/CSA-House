public class House
{
    //create 4 instance variables (one String, one boolean, two integers)
    Private String address;
    Private boolean forSale;
    Private int bedrooms;
    Private int sqFeet;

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

    public void setForSale(boolean houseForSale)
    {
        forSale = houseForSale;
    }

    public void setBedrooms(int houseBedrooms)
    {
        bedrooms = houseBedrooms;
    }

    public void setSqFeet(int houseSqFeet)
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
        int startMinute = startHour*60;
        int endMinute =endHour*60;
        while (showingMinutes+startMinute<=endMinute)
            {
                int hour = totalMinutes/60

                return 
            }
            return showCount
    }
}
