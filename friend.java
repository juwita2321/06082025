//Object Class
public class friend {
    // property class
    String nmLengkap;
    String sekolah;
    char jk;
    int umur;

    // constructor
    public friend(String n, String s, int u, char j) {
        nmLengkap = n;
        sekolah = s;
        umur = u;
        jk = j;
    }

    // getter
    // setter
    // method
    public void cetak() {

        System.out.println(nmLengkap);
        System.out.println(sekolah);
        System.out.println(umur + " tahun");
        System.out.println("Jenis kelamin : " + jk);

    }
}
