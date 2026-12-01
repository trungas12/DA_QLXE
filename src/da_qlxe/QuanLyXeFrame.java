package da_qlxe;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

public class QuanLyXeFrame extends javax.swing.JFrame {
    private NhanVien nvHienTai;
    private DefaultTableModel modelBang;

    private DecimalFormat tienFormat = new DecimalFormat("###,###,### đ");
    private SimpleDateFormat gioFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm");

    // Dữ liệu nội bộ khi chạy không có SQL
    private static final List<TheXe> mockTheXe = new ArrayList<>();
    private static final List<LoaiXe> mockLoaiXe = new ArrayList<>();
    private static final List<LuotGuiXe> mockLuotGui = new ArrayList<>();
    private static int mockId = 5;

    static {
        mockTheXe.add(new TheXe("THE01", "Đang Gửi"));
        mockTheXe.add(new TheXe("THE02", "Đang Gửi"));
        mockTheXe.add(new TheXe("THE03", "Rảnh"));
        mockTheXe.add(new TheXe("THE04", "Rảnh"));
        mockTheXe.add(new TheXe("THE05", "Rảnh"));

        mockLoaiXe.add(new LoaiXe("XM", "Xe máy", 5000));
        mockLoaiXe.add(new LoaiXe("OTO", "Ô tô con", 20000));
        mockLoaiXe.add(new LoaiXe("XD", "Xe đạp / Xe điện", 3000));

        long now = System.currentTimeMillis();
        LuotGuiXe g1 = new LuotGuiXe(1, "THE03", "XM", "29B1-123.45", new Timestamp(now - 14000000), new Timestamp(now - 1000), 5000, "Đã Thanh Toán", "NV02");
        g1.setTenLoaiXe("Xe máy");
        LuotGuiXe g2 = new LuotGuiXe(2, "THE04", "OTO", "30A-999.88", new Timestamp(now - 28000000), new Timestamp(now - 2000), 20000, "Đã Thanh Toán", "NV02");
        g2.setTenLoaiXe("Ô tô con");
        LuotGuiXe g3 = new LuotGuiXe(3, "THE01", "XM", "59T1-888.88", new Timestamp(now - 10000000), null, 0, "Trong Bãi", "NV02");
        g3.setTenLoaiXe("Xe máy");
        LuotGuiXe g4 = new LuotGuiXe(4, "THE02", "OTO", "30E-567.89", new Timestamp(now - 3600000), null, 0, "Trong Bãi", "NV03");
        g4.setTenLoaiXe("Ô tô con");

        mockLuotGui.add(g1);
        mockLuotGui.add(g2);
        mockLuotGui.add(g3);
        mockLuotGui.add(g4);
    }

    public QuanLyXeFrame() {
        this(new NhanVien("NV01", "Admin", "admin", "admin123", "Admin"));
    }

    public QuanLyXeFrame(NhanVien nv) {
        this.nvHienTai = nv;
        initComponents();
        setSize(1080, 650);
        setLocationRelativeTo(null);

        String info = (nvHienTai != null) ? nvHienTai.getTenNV() + " (" + nvHienTai.getVaiTro() + ")" : "Nhân viên";
        lblNhanVien.setText("NV trực: " + info + "  ");

        modelBang = (DefaultTableModel) tblLuotGui.getModel();

        tblLuotGui.getSelectionModel().addListSelectionListener(e -> {
            int row = tblLuotGui.getSelectedRow();
            if (row >= 0) {
                String maThe = (String) modelBang.getValueAt(row, 1);
                String bienSo = (String) modelBang.getValueAt(row, 3);
                txtBienSo.setText(bienSo);

                for (int i = 0; i < cboTheXe.getItemCount(); i++) {
                    if (cboTheXe.getItemAt(i).getMaThe().equalsIgnoreCase(maThe)) {
                        cboTheXe.setSelectedIndex(i);
                        break;
                    }
                }
            }
        });

        taiDuLieuTheXe();
        taiDuLieuLoaiXe();
        taiBangDuLieu("");
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pHeader = new javax.swing.JPanel();
        lblTieuDe = new javax.swing.JLabel();
        pUser = new javax.swing.JPanel();
        lblNhanVien = new javax.swing.JLabel();
        btnQuanLyNV = new javax.swing.JButton();
        btnQuanLyThe = new javax.swing.JButton();
        btnDangXuat = new javax.swing.JButton();
        pTrai = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        cboTheXe = new javax.swing.JComboBox<>();
        jLabel2 = new javax.swing.JLabel();
        cboLoaiXe = new javax.swing.JComboBox<>();
        jLabel3 = new javax.swing.JLabel();
        txtBienSo = new javax.swing.JTextField();
        pNhomNut = new javax.swing.JPanel();
        btnThem = new javax.swing.JButton();
        btnSua = new javax.swing.JButton();
        btnXoa = new javax.swing.JButton();
        btnLamMoi = new javax.swing.JButton();
        btnRaBai = new javax.swing.JButton();
        jLabel4 = new javax.swing.JLabel();
        txtTimKiem = new javax.swing.JTextField();
        btnTimKiem = new javax.swing.JButton();
        pPhai = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblLuotGui = new javax.swing.JTable();
        pDuoi = new javax.swing.JPanel();
        pStatLeft = new javax.swing.JPanel();
        lblThongKeXe = new javax.swing.JLabel();
        lblThongKeTien = new javax.swing.JLabel();
        pStatRight = new javax.swing.JPanel();
        lblTrangThaiDB = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("HỆ THỐNG QUẢN LÝ BÃI GỬI XE - THÊM SỬA XÓA & TÌM KIẾM");
        getContentPane().setLayout(new java.awt.BorderLayout(10, 10));

        pHeader.setBackground(new java.awt.Color(25, 118, 210));
        pHeader.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 15, 10, 15));
        pHeader.setLayout(new java.awt.BorderLayout());

        lblTieuDe.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        lblTieuDe.setForeground(new java.awt.Color(255, 255, 255));
        lblTieuDe.setText("HỆ THỐNG QUẢN LÝ GỬI XE");
        pHeader.add(lblTieuDe, java.awt.BorderLayout.WEST);

        pUser.setOpaque(false);
        pUser.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.RIGHT, 8, 0));

        lblNhanVien.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        lblNhanVien.setForeground(new java.awt.Color(255, 255, 255));
        lblNhanVien.setText("NV trực: Nhân viên  ");
        pUser.add(lblNhanVien);

        btnQuanLyNV.setBackground(new java.awt.Color(255, 235, 59));
        btnQuanLyNV.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnQuanLyNV.setText("Quản Lý NV");
        btnQuanLyNV.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnQuanLyNVActionPerformed(evt);
            }
        });
        pUser.add(btnQuanLyNV);

        btnQuanLyThe.setBackground(new java.awt.Color(255, 235, 59));
        btnQuanLyThe.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnQuanLyThe.setText("Thẻ & Giá Vé");
        btnQuanLyThe.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnQuanLyTheActionPerformed(evt);
            }
        });
        pUser.add(btnQuanLyThe);

        btnDangXuat.setText("Đăng Xuất");
        btnDangXuat.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDangXuatActionPerformed(evt);
            }
        });
        pUser.add(btnDangXuat);

        pHeader.add(pUser, java.awt.BorderLayout.EAST);

        getContentPane().add(pHeader, java.awt.BorderLayout.NORTH);

        pTrai.setBorder(javax.swing.BorderFactory.createTitledBorder("Thông Tin Lượt Gửi"));
        pTrai.setPreferredSize(new java.awt.Dimension(320, 520));

        jLabel1.setText("Mã Thẻ Xe:");

        jLabel2.setText("Loại Phương Tiện:");

        jLabel3.setText("Biển Số Xe (VD: 29B1-123.45):");

        pNhomNut.setLayout(new java.awt.GridLayout(2, 2, 6, 6));

        btnThem.setBackground(new java.awt.Color(46, 125, 50));
        btnThem.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnThem.setForeground(new java.awt.Color(255, 255, 255));
        btnThem.setText("THÊM XE VÀO BÃI");
        btnThem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnThemActionPerformed(evt);
            }
        });
        pNhomNut.add(btnThem);

        btnSua.setBackground(new java.awt.Color(255, 152, 0));
        btnSua.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnSua.setForeground(new java.awt.Color(255, 255, 255));
        btnSua.setText("SỬA THÔNG TIN");
        btnSua.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSuaActionPerformed(evt);
            }
        });
        pNhomNut.add(btnSua);

        btnXoa.setBackground(new java.awt.Color(211, 47, 47));
        btnXoa.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnXoa.setForeground(new java.awt.Color(255, 255, 255));
        btnXoa.setText("XÓA BẢN GHI");
        btnXoa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnXoaActionPerformed(evt);
            }
        });
        pNhomNut.add(btnXoa);

        btnLamMoi.setText("Làm Mới Form");
        btnLamMoi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLamMoiActionPerformed(evt);
            }
        });
        pNhomNut.add(btnLamMoi);

        btnRaBai.setBackground(new java.awt.Color(156, 39, 176));
        btnRaBai.setFont(new java.awt.Font("Arial", 1, 13)); // NOI18N
        btnRaBai.setForeground(new java.awt.Color(255, 255, 255));
        btnRaBai.setText("XUẤT BÃI & TÍNH TIỀN");
        btnRaBai.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRaBaiActionPerformed(evt);
            }
        });

        jLabel4.setText("TÌM KIẾM THEO BIỂN SỐ / THẺ:");

        txtTimKiem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtTimKiemActionPerformed(evt);
            }
        });

        btnTimKiem.setText("Tìm Kiếm Ngay");
        btnTimKiem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTimKiemActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pTraiLayout = new javax.swing.GroupLayout(pTrai);
        pTrai.setLayout(pTraiLayout);
        pTraiLayout.setHorizontalGroup(
            pTraiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pTraiLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pTraiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(cboTheXe, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(cboLoaiXe, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtBienSo)
                    .addComponent(pNhomNut, javax.swing.GroupLayout.DEFAULT_SIZE, 296, Short.MAX_VALUE)
                    .addComponent(btnRaBai, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtTimKiem)
                    .addComponent(btnTimKiem, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(pTraiLayout.createSequentialGroup()
                        .addGroup(pTraiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1)
                            .addComponent(jLabel2)
                            .addComponent(jLabel3)
                            .addComponent(jLabel4))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        pTraiLayout.setVerticalGroup(
            pTraiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pTraiLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(cboTheXe, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(cboLoaiXe, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtBienSo, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(pNhomNut, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnRaBai, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtTimKiem, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnTimKiem, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(75, Short.MAX_VALUE))
        );

        getContentPane().add(pTrai, java.awt.BorderLayout.WEST);

        pPhai.setBorder(javax.swing.BorderFactory.createTitledBorder("Danh Sách Lượt Gửi Xe (Click dòng để Sửa/Xóa/Tính tiền)"));
        pPhai.setLayout(new java.awt.BorderLayout(5, 5));

        tblLuotGui.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Mã Lượt", "Mã Thẻ", "Loại Xe", "Biển Số", "Giờ Vào", "Giờ Ra", "Tiền Thu", "Trạng Thái"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblLuotGui.setRowHeight(25);
        jScrollPane1.setViewportView(tblLuotGui);

        pPhai.add(jScrollPane1, java.awt.BorderLayout.CENTER);

        pDuoi.setLayout(new java.awt.BorderLayout());

        pStatLeft.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 20, 5));

        lblThongKeXe.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        lblThongKeXe.setForeground(new java.awt.Color(25, 118, 210));
        lblThongKeXe.setText("Xe trong bãi: 0 xe");
        pStatLeft.add(lblThongKeXe);

        lblThongKeTien.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        lblThongKeTien.setForeground(new java.awt.Color(46, 125, 50));
        lblThongKeTien.setText("Tổng doanh thu: 0 đ");
        pStatLeft.add(lblThongKeTien);

        pDuoi.add(pStatLeft, java.awt.BorderLayout.WEST);

        pStatRight.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.RIGHT, 10, 5));

        lblTrangThaiDB.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        lblTrangThaiDB.setText("Đang kiểm tra kết nối...");
        pStatRight.add(lblTrangThaiDB);

        pDuoi.add(pStatRight, java.awt.BorderLayout.EAST);

        pPhai.add(pDuoi, java.awt.BorderLayout.SOUTH);

        getContentPane().add(pPhai, java.awt.BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnQuanLyNVActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnQuanLyNVActionPerformed
        this.dispose();
        new QuanLyNhanVienFrame(nvHienTai).setVisible(true);
    }//GEN-LAST:event_btnQuanLyNVActionPerformed

    private void btnQuanLyTheActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnQuanLyTheActionPerformed
        this.dispose();
        new QuanLyTheXeFrame(nvHienTai).setVisible(true);
    }//GEN-LAST:event_btnQuanLyTheActionPerformed

    private void btnDangXuatActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDangXuatActionPerformed
        this.dispose();
        new DangNhapFrame().setVisible(true);
    }//GEN-LAST:event_btnDangXuatActionPerformed

    private void btnThemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnThemActionPerformed
        xuLyThem();
    }//GEN-LAST:event_btnThemActionPerformed

    private void btnSuaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSuaActionPerformed
        xuLySua();
    }//GEN-LAST:event_btnSuaActionPerformed

    private void btnXoaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnXoaActionPerformed
        xuLyXoa();
    }//GEN-LAST:event_btnXoaActionPerformed

    private void btnLamMoiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLamMoiActionPerformed
        txtBienSo.setText("");
        txtTimKiem.setText("");
        tblLuotGui.clearSelection();
        taiDuLieuTheXe();
        taiBangDuLieu("");
    }//GEN-LAST:event_btnLamMoiActionPerformed

    private void btnRaBaiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRaBaiActionPerformed
        xuLyRaBai();
    }//GEN-LAST:event_btnRaBaiActionPerformed

    private void txtTimKiemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtTimKiemActionPerformed
        taiBangDuLieu(txtTimKiem.getText().trim());
    }//GEN-LAST:event_txtTimKiemActionPerformed

    private void btnTimKiemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTimKiemActionPerformed
        taiBangDuLieu(txtTimKiem.getText().trim());
    }//GEN-LAST:event_btnTimKiemActionPerformed

    private void taiDuLieuTheXe() {
        cboTheXe.removeAllItems();
        boolean coSQL = false;
        try {
            Connection conn = KetNoiDB.getKetNoi();
            if (conn != null) {
                lblTrangThaiDB.setText("ĐÃ KẾT NỐI SQL SERVER");
                lblTrangThaiDB.setForeground(new Color(46, 125, 50));

                String sql = "SELECT * FROM TheXe ORDER BY MaThe";
                PreparedStatement ps = conn.prepareStatement(sql);
                ResultSet rs = ps.executeQuery();
                while (rs.next()) {
                    coSQL = true;
                    cboTheXe.addItem(new TheXe(rs.getString("MaThe"), rs.getString("TrangThai")));
                }
                rs.close();
                ps.close();
                conn.close();
            } else {
                lblTrangThaiDB.setText("CHƯA KẾT NỐI SQL");
                lblTrangThaiDB.setForeground(Color.RED);
            }
        } catch (Exception ignored) {}

        if (!coSQL) {
            for (TheXe t : mockTheXe) {
                cboTheXe.addItem(t);
            }
        }
    }

    private void taiDuLieuLoaiXe() {
        cboLoaiXe.removeAllItems();
        boolean coSQL = false;
        try {
            Connection conn = KetNoiDB.getKetNoi();
            if (conn != null) {
                String sql = "SELECT * FROM LoaiXe";
                PreparedStatement ps = conn.prepareStatement(sql);
                ResultSet rs = ps.executeQuery();
                while (rs.next()) {
                    coSQL = true;
                    cboLoaiXe.addItem(new LoaiXe(rs.getString("MaLoaiXe"), rs.getString("TenLoaiXe"), rs.getDouble("GiaVe")));
                }
                rs.close();
                ps.close();
                conn.close();
            }
        } catch (Exception ignored) {}

        if (!coSQL) {
            for (LoaiXe lx : mockLoaiXe) {
                cboLoaiXe.addItem(lx);
            }
        }
    }

    private void taiBangDuLieu(String tuKhoa) {
        modelBang.setRowCount(0);
        int soXeTrongBai = 0;
        double tongDoanhThu = 0;
        boolean ketNoiSQL = false;

        try {
            Connection conn = KetNoiDB.getKetNoi();
            if (conn != null) {
                ketNoiSQL = true;
                lblTrangThaiDB.setText("ĐÃ KẾT NỐI SQL SERVER");
                lblTrangThaiDB.setForeground(new Color(46, 125, 50));

                String sql = "SELECT g.*, l.TenLoaiXe FROM LuotGuiXe g LEFT JOIN LoaiXe l ON g.MaLoaiXe = l.MaLoaiXe ";
                if (!tuKhoa.isEmpty()) {
                    sql += "WHERE g.BienSo LIKE ? OR g.MaThe LIKE ? ";
                }
                sql += "ORDER BY g.MaLuotGui DESC";

                PreparedStatement ps = conn.prepareStatement(sql);
                if (!tuKhoa.isEmpty()) {
                    String pattern = "%" + tuKhoa + "%";
                    ps.setString(1, pattern);
                    ps.setString(2, pattern);
                }
                ResultSet rs = ps.executeQuery();
                while (rs.next()) {
                    String tt = rs.getString("TrangThai");
                    double tien = rs.getDouble("TienThu");
                    if ("Trong Bãi".equalsIgnoreCase(tt)) soXeTrongBai++;
                    if ("Đã Thanh Toán".equalsIgnoreCase(tt)) tongDoanhThu += tien;

                    Timestamp tgVao = rs.getTimestamp("ThoiGianVao");
                    Timestamp tgRa = rs.getTimestamp("ThoiGianRa");

                    modelBang.addRow(new Object[]{
                            rs.getInt("MaLuotGui"),
                            rs.getString("MaThe"),
                            rs.getString("TenLoaiXe"),
                            rs.getString("BienSo"),
                            tgVao != null ? gioFormat.format(tgVao) : "",
                            tgRa != null ? gioFormat.format(tgRa) : "---",
                            tienFormat.format(tien),
                            tt
                    });
                }
                rs.close();
                ps.close();
                conn.close();
            }
        } catch (Exception e) {
            System.err.println("Lỗi tải dữ liệu SQL: " + e.getMessage());
        }

        if (!ketNoiSQL) {
            lblTrangThaiDB.setText("CHƯA KẾT NỐI SQL");
            lblTrangThaiDB.setForeground(Color.RED);

            for (int i = mockLuotGui.size() - 1; i >= 0; i--) {
                LuotGuiXe g = mockLuotGui.get(i);
                if (!tuKhoa.isEmpty() && !g.getBienSo().toLowerCase().contains(tuKhoa.toLowerCase()) && !g.getMaThe().toLowerCase().contains(tuKhoa.toLowerCase())) {
                    continue;
                }
                if ("Trong Bãi".equalsIgnoreCase(g.getTrangThai())) soXeTrongBai++;
                if ("Đã Thanh Toán".equalsIgnoreCase(g.getTrangThai())) tongDoanhThu += g.getTienThu();

                modelBang.addRow(new Object[]{
                        g.getMaLuotGui(), g.getMaThe(), g.getTenLoaiXe(), g.getBienSo(),
                        gioFormat.format(g.getThoiGianVao()),
                        g.getThoiGianRa() != null ? gioFormat.format(g.getThoiGianRa()) : "---",
                        tienFormat.format(g.getTienThu()), g.getTrangThai()
                });
            }
        }

        lblThongKeXe.setText("Xe đang trong bãi: " + soXeTrongBai + " xe");
        lblThongKeTien.setText("Tổng doanh thu: " + tienFormat.format(tongDoanhThu));
    }

    private void xuLyThem() {
        String bienSo = txtBienSo.getText().trim();
        TheXe the = (TheXe) cboTheXe.getSelectedItem();
        LoaiXe loai = (LoaiXe) cboLoaiXe.getSelectedItem();

        if (bienSo.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập biển số xe!", "Cảnh Báo", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (the == null || loai == null) return;

        try {
            Connection conn = KetNoiDB.getKetNoi();
            if (conn != null) {
                String sqlInsert = "INSERT INTO LuotGuiXe (MaThe, MaLoaiXe, BienSo, ThoiGianVao, TienThu, TrangThai, MaNV) "
                        + "VALUES (?, ?, ?, GETDATE(), 0, N'Trong Bãi', ?)";
                PreparedStatement ps = conn.prepareStatement(sqlInsert);
                ps.setString(1, the.getMaThe());
                ps.setString(2, loai.getMaLoaiXe());
                ps.setString(3, bienSo);
                ps.setString(4, nvHienTai != null ? nvHienTai.getMaNV() : "NV01");
                ps.executeUpdate();
                ps.close();

                PreparedStatement psThe = conn.prepareStatement("UPDATE TheXe SET TrangThai = N'Đang Gửi' WHERE MaThe = ?");
                psThe.setString(1, the.getMaThe());
                psThe.executeUpdate();
                psThe.close();

                conn.close();
                JOptionPane.showMessageDialog(this, "Thêm xe [" + bienSo + "] vào bãi thành công!");
                txtBienSo.setText("");
                taiDuLieuTheXe();
                taiBangDuLieu("");
                return;
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Lỗi thêm xe vào CSDL: " + e.getMessage(), "Lỗi SQL", JOptionPane.ERROR_MESSAGE);
            return;
        }

        LuotGuiXe moi = new LuotGuiXe(mockId++, the.getMaThe(), loai.getMaLoaiXe(), bienSo, new Timestamp(System.currentTimeMillis()), null, 0, "Trong Bãi", "NV01");
        moi.setTenLoaiXe(loai.getTenLoaiXe());
        mockLuotGui.add(moi);
        the.setTrangThai("Đang Gửi");
        JOptionPane.showMessageDialog(this, "Thêm xe thành công (chế độ Demo)!");
        txtBienSo.setText("");
        taiDuLieuTheXe();
        taiBangDuLieu("");
    }

    private void xuLySua() {
        int row = tblLuotGui.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Vui lòng click chọn 1 lượt xe trong bảng để sửa!", "Nhắc nhở", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int maLuot = (int) modelBang.getValueAt(row, 0);
        String bienSoMoi = txtBienSo.getText().trim();
        LoaiXe loaiMoi = (LoaiXe) cboLoaiXe.getSelectedItem();

        if (bienSoMoi.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Biển số xe không được để trống!");
            return;
        }

        try {
            Connection conn = KetNoiDB.getKetNoi();
            if (conn != null) {
                String sql = "UPDATE LuotGuiXe SET BienSo = ?, MaLoaiXe = ? WHERE MaLuotGui = ?";
                PreparedStatement ps = conn.prepareStatement(sql);
                ps.setString(1, bienSoMoi);
                ps.setString(2, loaiMoi.getMaLoaiXe());
                ps.setInt(3, maLuot);
                ps.executeUpdate();
                ps.close();
                conn.close();

                JOptionPane.showMessageDialog(this, "Cập nhật thông tin xe [" + bienSoMoi + "] thành công!");
                taiBangDuLieu("");
                return;
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Lỗi cập nhật: " + e.getMessage(), "Lỗi SQL", JOptionPane.ERROR_MESSAGE);
            return;
        }

        for (LuotGuiXe g : mockLuotGui) {
            if (g.getMaLuotGui() == maLuot) {
                g.setBienSo(bienSoMoi);
                g.setMaLoaiXe(loaiMoi.getMaLoaiXe());
                g.setTenLoaiXe(loaiMoi.getTenLoaiXe());
                break;
            }
        }
        JOptionPane.showMessageDialog(this, "Cập nhật thành công (chế độ Demo)!");
        taiBangDuLieu("");
    }

    private void xuLyXoa() {
        int row = tblLuotGui.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Vui lòng click chọn lượt xe cần xóa!", "Nhắc nhở", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int maLuot = (int) modelBang.getValueAt(row, 0);
        String bienSo = (String) modelBang.getValueAt(row, 3);
        String maThe = (String) modelBang.getValueAt(row, 1);
        String trangThai = (String) modelBang.getValueAt(row, 7);

        int confirm = JOptionPane.showConfirmDialog(this,
                "Bạn có chắc muốn xóa lượt gửi xe biển số [" + bienSo + "] (Mã: " + maLuot + ")?",
                "Xác Nhận Xóa", JOptionPane.YES_NO_OPTION);
        if (confirm != JOptionPane.YES_OPTION) return;

        try {
            Connection conn = KetNoiDB.getKetNoi();
            if (conn != null) {
                String sql = "DELETE FROM LuotGuiXe WHERE MaLuotGui = ?";
                PreparedStatement ps = conn.prepareStatement(sql);
                ps.setInt(1, maLuot);
                ps.executeUpdate();
                ps.close();

                if ("Trong Bãi".equalsIgnoreCase(trangThai)) {
                    PreparedStatement psThe = conn.prepareStatement("UPDATE TheXe SET TrangThai = N'Rảnh' WHERE MaThe = ?");
                    psThe.setString(1, maThe);
                    psThe.executeUpdate();
                    psThe.close();
                }

                conn.close();
                JOptionPane.showMessageDialog(this, "Đã xóa bản ghi thành công!");
                txtBienSo.setText("");
                taiDuLieuTheXe();
                taiBangDuLieu("");
                return;
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Lỗi khi xóa: " + e.getMessage(), "Lỗi SQL", JOptionPane.ERROR_MESSAGE);
            return;
        }

        mockLuotGui.removeIf(g -> g.getMaLuotGui() == maLuot);
        JOptionPane.showMessageDialog(this, "Đã xóa bản ghi (chế độ Demo)!");
        taiBangDuLieu("");
    }

    private void xuLyRaBai() {
        int row = tblLuotGui.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Vui lòng click chọn xe cần thanh toán xuất bãi!", "Nhắc nhở", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int maLuot = (int) modelBang.getValueAt(row, 0);
        String trangThai = (String) modelBang.getValueAt(row, 7);
        if ("Đã Thanh Toán".equalsIgnoreCase(trangThai)) {
            JOptionPane.showMessageDialog(this, "Lượt xe này đã thanh toán xuất bãi rồi!");
            return;
        }

        try {
            Connection conn = KetNoiDB.getKetNoi();
            if (conn != null) {
                String sqlGia = "SELECT l.GiaVe, g.MaThe, g.BienSo FROM LuotGuiXe g "
                        + "JOIN LoaiXe l ON g.MaLoaiXe = l.MaLoaiXe WHERE g.MaLuotGui = ?";
                PreparedStatement psGia = conn.prepareStatement(sqlGia);
                psGia.setInt(1, maLuot);
                ResultSet rs = psGia.executeQuery();
                if (rs.next()) {
                    double tien = rs.getDouble("GiaVe");
                    String maThe = rs.getString("MaThe");
                    String bienSo = rs.getString("BienSo");

                    String sqlUpdate = "UPDATE LuotGuiXe SET ThoiGianRa = GETDATE(), TienThu = ?, TrangThai = N'Đã Thanh Toán' "
                            + "WHERE MaLuotGui = ?";
                    PreparedStatement psUp = conn.prepareStatement(sqlUpdate);
                    psUp.setDouble(1, tien);
                    psUp.setInt(2, maLuot);
                    psUp.executeUpdate();
                    psUp.close();

                    PreparedStatement psThe = conn.prepareStatement("UPDATE TheXe SET TrangThai = N'Rảnh' WHERE MaThe = ?");
                    psThe.setString(1, maThe);
                    psThe.executeUpdate();
                    psThe.close();

                    JOptionPane.showMessageDialog(this,
                            "XUẤT BÃI THÀNH CÔNG!\nBiển số: " + bienSo + "\nTiền thu: " + tienFormat.format(tien));
                }
                rs.close();
                psGia.close();
                conn.close();
                taiDuLieuTheXe();
                taiBangDuLieu("");
                return;
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Lỗi xuất bãi: " + e.getMessage(), "Lỗi SQL", JOptionPane.ERROR_MESSAGE);
            return;
        }

        for (LuotGuiXe g : mockLuotGui) {
            if (g.getMaLuotGui() == maLuot) {
                double gia = 5000;
                for (LoaiXe lx : mockLoaiXe) {
                    if (lx.getMaLoaiXe().equals(g.getMaLoaiXe())) gia = lx.getGiaVe();
                }
                g.setThoiGianRa(new Timestamp(System.currentTimeMillis()));
                g.setTienThu(gia);
                g.setTrangThai("Đã Thanh Toán");
                JOptionPane.showMessageDialog(this, "Xuất bãi thành công (Demo)! Tiền thu: " + tienFormat.format(gia));
                break;
            }
        }
        taiDuLieuTheXe();
        taiBangDuLieu("");
    }

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new QuanLyXeFrame().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnDangXuat;
    private javax.swing.JButton btnLamMoi;
    private javax.swing.JButton btnQuanLyNV;
    private javax.swing.JButton btnQuanLyThe;
    private javax.swing.JButton btnRaBai;
    private javax.swing.JButton btnSua;
    private javax.swing.JButton btnThem;
    private javax.swing.JButton btnTimKiem;
    private javax.swing.JButton btnXoa;
    private javax.swing.JComboBox<LoaiXe> cboLoaiXe;
    private javax.swing.JComboBox<TheXe> cboTheXe;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblNhanVien;
    private javax.swing.JLabel lblThongKeTien;
    private javax.swing.JLabel lblThongKeXe;
    private javax.swing.JLabel lblTieuDe;
    private javax.swing.JLabel lblTrangThaiDB;
    private javax.swing.JPanel pDuoi;
    private javax.swing.JPanel pHeader;
    private javax.swing.JPanel pNhomNut;
    private javax.swing.JPanel pPhai;
    private javax.swing.JPanel pStatLeft;
    private javax.swing.JPanel pStatRight;
    private javax.swing.JPanel pTrai;
    private javax.swing.JPanel pUser;
    private javax.swing.JTable tblLuotGui;
    private javax.swing.JTextField txtBienSo;
    private javax.swing.JTextField txtTimKiem;
    // End of variables declaration//GEN-END:variables
}
