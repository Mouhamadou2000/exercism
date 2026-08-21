public class Lasagna {
    // TODO: define the 'expectedMinutesInOven()' method
      public int expectedMinutesInOven(){
          int expectedMinutesInOven = 40;
          return expectedMinutesInOven;
      } 
    // TODO: define the 'remainingMinutesInOven()' method
     public int remainingMinutesInOven(int expendedTime){
         int remainingMinutesInOven = this.expectedMinutesInOven() - expendedTime;
         return remainingMinutesInOven;
     }
    // TODO: define the 'preparationTimeInMinutes()' method
    public int preparationTimeInMinutes(int numberOfLayer){
        int preparationTimeInMinutes = numberOfLayer*2;
        return preparationTimeInMinutes;
    }

    // TODO: define the 'totalTimeInMinutes()' method
    public int totalTimeInMinutes(int numberOfLayer , int minuteInOven){
        int totalTimeInMinutes = minuteInOven + numberOfLayer*2;
        return totalTimeInMinutes;
    }
}
