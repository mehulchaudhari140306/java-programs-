class TV{
    public void SwitchOn()
    {
        System.out.println("The Tv is on");
    }

    public void ChangeChannel()
    {
        System.out.println("The TV Channel is Changed");
    }
}

class SmartTV extends TV{
    @Override
    public void SwitchOn()
    {
        System.out.println("The SmartTv is on");
    }
    @Override
    public void ChangeChannel()
    {
        System.out.println("The SmartTV Channel is Changed");
    }
    public void browse()
    {
        System.out.println("Browse option SmartTV");
    }
}    


public class practiceoverride1 {
    public static void main(String[] args) {
        TV t=new SmartTV();

        t.SwitchOn();
        t.ChangeChannel();

    }
}
