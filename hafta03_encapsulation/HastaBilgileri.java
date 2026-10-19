package hafta03_encapsulation;

public class HastaBilgileri {
    private String tc_no = "33333333330";
    private String hasta_id = "1059";
    public String ad;
    public String soyad;


    public String getTc_no() {
        return tc_no;
    }

    public String getHasta_id() {
        return hasta_id;
    }

    public void setTc_no(String tc_no) {
        this.tc_no = tc_no;
    }

    public void setHasta_id(String hasta_id) {
        this.hasta_id = hasta_id;
    }
}
