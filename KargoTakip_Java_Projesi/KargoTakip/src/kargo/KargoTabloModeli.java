package kargo;
import javax.swing.table.AbstractTableModel;
import java.util.List;
public final class KargoTabloModeli extends AbstractTableModel {
    private List<Gonderi> veriler=List.of();
    private final String[] baslik={"Takip numarası","Gönderici","Alıcı","Durum","Kg"};
    public void yenile(List<Gonderi> veriler) { this.veriler=List.copyOf(veriler); fireTableDataChanged(); }
    public Gonderi satir(int i) { return veriler.get(i); }
    public int getRowCount() { return veriler.size(); }
    public int getColumnCount() { return baslik.length; }
    public String getColumnName(int c) { return baslik[c]; }
    public Object getValueAt(int r,int c) {
        Gonderi g=veriler.get(r); return switch(c) {
            case 0 -> g.getTakipNo(); case 1 -> g.getGonderici().getAd(); case 2 -> g.getAlici().getAd();
            case 3 -> g.getDurum(); default -> g.getBilgi().getAgirlik();
        };
    }
}