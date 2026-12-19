package kargo;
import javax.swing.*;
import java.awt.*;
public final class SwingUygulamasi extends JFrame {
    private final KargoServisi servis;
    private Kullanici kullanici=new Gonderici("Ziyaretçi");
    private final JTabbedPane sekmeler=new JTabbedPane();
    private final JTextField takip=new JTextField(39);
    private final JTextArea sonuc=new JTextArea();
    private final KargoTabloModeli model=new KargoTabloModeli();
    private final JTable tablo=new JTable(model);
    public SwingUygulamasi(KargoServisi servis) {
        super("Kargo Takip ve Yönetim Sistemi"); this.servis=servis;
        setDefaultCloseOperation(EXIT_ON_CLOSE); setSize(1100,760); setMinimumSize(new Dimension(900,650)); setLocationRelativeTo(null);
        JPanel govde=new JPanel(new BorderLayout(16,16)); govde.setBorder(BorderFactory.createEmptyBorder(20,24,20,24)); setContentPane(govde);
        JPanel ust=new JPanel(new BorderLayout()); JLabel baslik=new JLabel("KARGO TAKİP"); baslik.setFont(new Font("SansSerif",Font.BOLD,26)); ust.add(baslik,BorderLayout.WEST);
        JPanel oturum=new JPanel(); JComboBox<String> rol=new JComboBox<>(new String[]{"Gönderici","Alıcı","Kargo görevlisi"}); JTextField ad=new JTextField("Ziyaretçi",12);
        JButton gir=new JButton("Rolü uygula"); oturum.add(new JLabel("Ad:")); oturum.add(ad); oturum.add(rol); oturum.add(gir); ust.add(oturum,BorderLayout.EAST); govde.add(ust,BorderLayout.NORTH);
        sekmeler.addTab("Kargo sorgula",sorguPaneli()); sekmeler.addTab("Yeni gönderi",kayitPaneli()); sekmeler.addTab("Gönderi yönetimi",yonetimPaneli()); govde.add(sekmeler,BorderLayout.CENTER);
        govde.add(new JLabel("Eğitim uygulaması • Rol seçimi gerçek kimlik doğrulama değildir • Kayıtlar data/kargolar.dat dosyasındadır"),BorderLayout.SOUTH);
        gir.addActionListener(e->islem(()->{
            kullanici=switch(rol.getSelectedIndex()) { case 2 -> new KargoGorevlisi(ad.getText()); case 1 -> new Alici(ad.getText()); default -> new Gonderici(ad.getText()); };
            yetkileriUygula();
        })); yetkileriUygula();
    }
    private void yetkileriUygula() {
        boolean yetki=kullanici.kayitYetkisiVar(); sekmeler.setSelectedIndex(0);
        sekmeler.setEnabledAt(1,yetki); sekmeler.setEnabledAt(2,yetki);
        sonuc.setText(""); takip.setText(""); model.yenile(yetki?servis.listele(kullanici):java.util.List.of());
    }
    @FunctionalInterface private interface Islem { void yap() throws Exception; }
    private void islem(Islem i) { try { i.yap(); } catch (Exception e) { JOptionPane.showMessageDialog(this,e.getMessage(),"İşlem tamamlanamadı",JOptionPane.ERROR_MESSAGE); } }
    private JPanel sorguPaneli() {
        JPanel p=new JPanel(new BorderLayout(10,14)); p.setBorder(BorderFactory.createEmptyBorder(20,10,10,10));
        JPanel arama=new JPanel(new FlowLayout(FlowLayout.LEFT)); arama.add(new JLabel("Takip numarası:")); arama.add(takip); JButton ara=new JButton("Sorgula"); arama.add(ara); p.add(arama,BorderLayout.NORTH);
        sonuc.setEditable(false); sonuc.setFont(new Font("SansSerif",Font.PLAIN,16)); sonuc.setLineWrap(true); sonuc.setWrapStyleWord(true); sonuc.setMargin(new Insets(16,16,16,16)); p.add(new JScrollPane(sonuc),BorderLayout.CENTER);
        ara.addActionListener(e->islem(()->{sonuc.setText(""); sonuc.setText(GonderiMetni.yaz(servis.sorgula(takip.getText()))); sonuc.setCaretPosition(0);})); takip.addActionListener(e->ara.doClick()); return p;
    }
    private JPanel kayitPaneli() {
        JPanel p=new JPanel(new BorderLayout(12,12)); p.setBorder(BorderFactory.createEmptyBorder(20,10,10,10));
        MusteriFormu g=new MusteriFormu("Gönderici bilgileri"), a=new MusteriFormu("Alıcı bilgileri");
        JPanel kisiler=new JPanel(new GridLayout(1,2,20,0)); kisiler.add(g); kisiler.add(a); p.add(kisiler,BorderLayout.CENTER);
        JTextField icerik=new JTextField(), kilo=new JTextField(), sube=new JTextField();
        JPanel alt=new JPanel(new GridLayout(4,2,12,12)); alt.add(new JLabel("İçerik")); alt.add(icerik); alt.add(new JLabel("Ağırlık (kg)")); alt.add(kilo); alt.add(new JLabel("Kabul şubesi")); alt.add(sube);
        JButton kaydet=new JButton("Gönderiyi oluştur"); alt.add(new JLabel("Takip numarası otomatik oluşturulur.")); alt.add(kaydet); p.add(alt,BorderLayout.SOUTH);
        kaydet.addActionListener(e->islem(()->{
            Gonderi yeni=servis.olustur(kullanici,g.oku(),a.oku(),new KargoBilgisi(icerik.getText(),Double.parseDouble(kilo.getText().replace(',','.'))),sube.getText());
            g.temizle(); a.temizle(); icerik.setText(""); kilo.setText(""); sube.setText(""); model.yenile(servis.listele(kullanici));
            takip.setText(yeni.getTakipNo()); sonuc.setText(GonderiMetni.yaz(yeni)); sekmeler.setSelectedIndex(0);
            JOptionPane.showMessageDialog(this,"Kargo oluşturuldu. Takip numarası sorgu ekranında; seçip kopyalayabilirsiniz.");
        })); return p;
    }
    private JPanel yonetimPaneli() {
        JPanel p=new JPanel(new BorderLayout(10,12)); p.setBorder(BorderFactory.createEmptyBorder(20,10,10,10));
        tablo.setRowHeight(30); tablo.setAutoCreateRowSorter(true); tablo.setSelectionMode(ListSelectionModel.SINGLE_SELECTION); tablo.getColumnModel().getColumn(0).setPreferredWidth(330); p.add(new JScrollPane(tablo),BorderLayout.CENTER);
        JPanel alt=new JPanel(new FlowLayout(FlowLayout.LEFT)); JButton yenile=new JButton("Listeyi yenile"), detay=new JButton("Detayı göster"), ilerlet=new JButton("Sonraki aşamaya geçir"); alt.add(yenile); alt.add(detay); alt.add(ilerlet); p.add(alt,BorderLayout.SOUTH);
        yenile.addActionListener(e->islem(()->model.yenile(servis.listele(kullanici))));
        detay.addActionListener(e->islem(()->{ Gonderi g=secili(); takip.setText(g.getTakipNo()); sonuc.setText(GonderiMetni.yaz(g)); sonuc.setCaretPosition(0); sekmeler.setSelectedIndex(0); }));
        ilerlet.addActionListener(e->islem(()->{
            Gonderi g=secili(); KargoDurumu d=g.getDurum().sonraki(); if (d==null) throw new IllegalArgumentException("Kargo zaten teslim edildi.");
            JTextField konum=new JTextField(), aciklama=new JTextField(); JPanel form=new JPanel(new GridLayout(3,2,10,10)); form.add(new JLabel("Yeni durum")); form.add(new JLabel(d.toString())); form.add(new JLabel("Konum")); form.add(konum); form.add(new JLabel("Açıklama")); form.add(aciklama);
            if (JOptionPane.showConfirmDialog(this,form,"Durum güncelle",JOptionPane.OK_CANCEL_OPTION)==JOptionPane.OK_OPTION) {
                servis.guncelle(kullanici,g.getTakipNo(),d,konum.getText(),aciklama.getText()); model.yenile(servis.listele(kullanici));
            }
        })); return p;
    }
    private Gonderi secili() { int r=tablo.getSelectedRow(); if (r<0) throw new IllegalArgumentException("Önce bir gönderi seçin."); return model.satir(tablo.convertRowIndexToModel(r)); }
}