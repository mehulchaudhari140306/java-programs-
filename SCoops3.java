class product{
    private String itemno;
    private String name;
    private double price;
    private int qty;

    public product(String itemno)
    {
        this.itemno=itemno;
    }

    public product(String itemno,String name)
    {
        this.itemno=itemno;
        this.name=name;
    }

    public product(String itemno,String name,double price,int qty)
    {
        this.itemno=itemno;
        this.name=name;
        setprice(price);
        setqty(qty);
    }

    public void setprice(double price)
    {
        this.price=price;
    }

    public void setqty(int qty)
    {
        this.qty=qty;
    }

    public String getitemno()
    {
        return itemno;
    }

    public String getname()
    {
        return name;
    }

    public double getprice()
    {
        return price;
    }

    public int getqty()
    {
        return qty;
    }


}

class Customer{
    private String custId;
    private String name;
    private String address;
    private String phno;
    
    public Customer(String custId,String name)
    {
        this.custId=custId;
        this.address=name;
    }
    public Customer(String custId,String name,String address,String phno)
    {
        this.custId=custId;
        this.address=name;
        setAddress(address);
        setPhno(phno);
    }

    public void setAddress(String address)
    {
        this.address=address;
    }
    public void setPhno(String phno)
    {
        this.phno=phno;
    }

    public String getCustId()
    {
        return custId;
    }

    public String getName()
    {
        return name;
    }

    public String getAddress()
    {
        return address;
    }

    public String getPhno()
    {
        return phno;
    }


}

public class SCoops3 {
    public static void main(String[] args) {
        
    }
}
