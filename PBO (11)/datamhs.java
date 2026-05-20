public class datamhs {
    private String NIM, Nama, Alamat, nl1, nl2, nl3, nl4, nl5, na;
    
    public datamhs(String NIM, String Nama, String Alamat, String nl1, String nl2, String nl3, String nl4, String nl5, String na){
        this.NIM = NIM;
        this.Nama = Nama;
        this.Alamat = Alamat;
        this.nl1 = nl1;
        this.nl2 = nl2;
        this.nl3 = nl3;
        this.nl4 = nl4;
        this.nl5 = nl5;
        this.na = na;  
    }
    
    public String getNIM() {
        return NIM;
    }
    
    public String getNama() {
        return Nama;
    }
    
    public String getAlamat() {
        return Alamat;
    }
    
    public String getnl1() {
        return nl1;
    }
    
    public String getnl2() {
        return nl2;
    }
    
    public String getnl3() {
        return nl3;
    }
    
    public String getnl4() {
        return nl4;
    }
    
    public String getnl5() {
        return nl5;
    }
    
    public String getna() {
        return na;
    }
}
