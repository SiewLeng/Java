// https://www.hackerrank.com/challenges/java-method-overriding/problem?isFullScreen=true

class Sports {
    String getName() {
        return "Generic Sports";
    }

    void getNumberOfTeamMembers(){
        System.out.println( "Each team has n players in " + getName() );
    }
}

class Soccer extends Sports {
    @Override
    protected String getName() {
        return "Soccer Class";
    }

    @Override
    protected void getNumberOfTeamMembers(){ 
        System.out.println( "Each team has 11 players in " + getName() );
    }
}


public class Solution_5 {
    public static void main(String[] args) {
        Sports sports = new Sports();
        Soccer soccer = new Soccer();
        System.out.println(sports.getName());
        sports.getNumberOfTeamMembers();
        System.out.println(soccer.getName());
        soccer.getNumberOfTeamMembers();
    }
    
}
