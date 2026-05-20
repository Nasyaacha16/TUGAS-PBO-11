import java.util.ArrayList;

public class inputdatamhs {
    ArrayList<datamhs> listmhs;
    
    public inputdatamhs() {
        listmhs = new ArrayList();
    }
    
    public void insertData(String NIM, String Nama, String Alamat, String nl1, String nl2, String nl3, String nl4, String nl5, String na) {
        datamhs mhs = new datamhs(NIM, Nama, Alamat, nl1, nl2, nl3, nl4, nl5, na);
        listmhs.add(mhs);
    }
    
    public ArrayList<datamhs> getALL() {
        return listmhs;
    }
    
    public void deleteData(int index) {
        listmhs.remove(index);
    }
}