enum Dept{
    CS("ABC",124),Civil("John",123),
    Entc("sdf",125),IT("nfj",5023);

    String HOD;
    int location;


    private Dept(String HOD,int location){
        this.HOD=HOD;
        this.location=location;

    }

    public String getHOD(){
        return HOD;
    }

    public int location(){
        return location;
    }



}


public class EnumDemo {
    public static void main(String[] args) {
        Dept d=Dept.IT;

        System.out.println(d.getHOD());
        System.out.println(d.location());

        
    }
}
