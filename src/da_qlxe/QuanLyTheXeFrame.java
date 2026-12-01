package da_qlxe;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

public class QuanLyTheXeFrame extends javax.swing.JFrame {
    private NhanVien nvHienTai;
    private DefaultTableModel modelTheXe;
    private DefaultTableModel modelLoaiXe;
    private DecimalFormat tienFormat = new DecimalFormat("###,###,### đ");

    // Dữ liệu nội bộ khi không có SQL
    private static final List<TheXe> mockTheList = new ArrayList<>();
    private static final List<LoaiXe> mockLoaiList = new ArrayList<>();
    static {
        mockTheList.add(new TheXe("THE01", "Đang Gửi"));
        mockTheList.add(new TheXe("THE02", "Đang Gửi"));
        mockTheList.add(new TheXe("THE03", "Rảnh"));
        mockTheList.add(new TheXe("THE04", "Rảnh"));
        mockTheList.add(new TheXe("THE05", "Rảnh"));

        mockLoaiList.add(new LoaiXe("XM", "Xe máy", 5000));
        mockLoaiList.add(new LoaiXe("OTO", "Ô tô con", 20000));
        mockLoaiList.add(new LoaiXe("XD", "Xe đạp / Xe điện", 3000));
    }

    public QuanLyTheXeFrame() {
        this(new NhanVien("NV01", "Admin", "admin", "admin123", "Admin"));
    }

    public QuanLyTheXeFrame(NhanVien nv) {
        this.nvHienTai = nv;
        initComponents();
        setSize(900, 560);
        setLocationRelativeTo(null);

        modelTheXe = (DefaultTableModel) tblTheXe.getModel();
        modelLoaiXe = (DefaultTableModel) tblLoaiXe.getModel();

        tblTheXe.getSelectionModel().addListSelectionListener(e -> {
            int row = tblTheXe.getSelectedRow();
            if (row >= 0) {
                txtMaThe.setText((String) modelTheXe.getValueAt(row, 0));
                txtMaThe.setEditable(false);
                cboTrangThaiThe.setSelectedItem(modelTheXe.getValueAt(row, 1));
            }
        });

        tblLoaiXe.getSelectionModel().addListSelectionListener(e -> {
            int row = tblLoaiXe.getSelectedRow();
            if (row >= 0) {
                txtMaLoai.setText((String) modelLoaiXe.getValueAt(row, 0));
                txtMaLoai.setEditable(false);
                txtTenLoai.setText((String) modelLoaiXe.getValueAt(row, 1));
                String giaStr = modelLoaiXe.getValueAt(row, 2).toString().replace(" đ", "").replace(",", "").trim();
                txtGiaVe.setText(giaStr);
            }
        });

        taiDuLieuThe();
        taiDuLieuLoaiXe();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pHeader = new javax.swing.JPanel();
        lblTieuDe = new javax.swing.JLabel();
        btnQuayLai = new javax.swing.JButton();
        tabPane = new javax.swing.JTabbedPane();
        pTabThe = new javax.swing.JPanel();
        pTraiThe = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        txtMaThe = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        cboTrangThaiThe = new javax.swing.JComboBox<>();
        pBtnThe = new javax.swing.JPanel();
        btnThemThe = new javax.swing.JButton();
        btnSuaThe = new javax.swing.JButton();
        btnXoaThe = new javax.swing.JButton();
        btnLamMoiThe = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblTheXe = new javax.swing.JTable();
        pTabLoai = new javax.swing.JPanel();
        pTraiLoai = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        txtMaLoai = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        txtTenLoai = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        txtGiaVe = new javax.swing.JTextField();
        btnCapNhatGia = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblLoaiXe = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("QUẢN LÝ THẺ XE & BẢNG GIÁ VÉ");
        getContentPane().setLayout(new java.awt.BorderLayout(10, 10));

        pHeader.setBackground(new java.awt.Color(52, 73, 94));
        pHeader.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 15, 10, 15));
        pHeader.setLayout(new java.awt.BorderLayout());

        lblTieuDe.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        lblTieuDe.setForeground(new java.awt.Color(255, 255, 255));
        lblTieuDe.setText("QUẢN LÝ THẺ XE & BẢNG GIÁ VÉ");
        pHeader.add(lblTieuDe, java.awt.BorderLayout.WEST);

        btnQuayLai.setText("Quay Lại Quản Lý Xe");
        btnQuayLai.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnQuayLaiActionPerformed(evt);
            }
        });
        pHeader.add(btnQuayLai, java.awt.BorderLayout.EAST);

        getContentPane().add(pHeader, java.awt.BorderLayout.NORTH);

        tabPane.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N

        pTabThe.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));
        pTabThe.setLayout(new java.awt.BorderLayout(10, 10));

        pTraiThe.setBorder(javax.swing.BorderFactory.createTitledBorder("Chi Tiết Thẻ Xe"));
        pTraiThe.setPreferredSize(new java.awt.Dimension(280, 420));

        jLabel1.setText("Mã Thẻ (VD: THE06):");

        jLabel2.setText("Trạng Thái Thẻ:");

        cboTrangThaiThe.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Rảnh", "Đang Gửi", "Khóa/Hỏng" }));

        pBtnThe.setLayout(new java.awt.GridLayout(2, 2, 6, 6));

        btnThemThe.setBackground(new java.awt.Color(46, 125, 50));
        btnThemThe.setForeground(new java.awt.Color(255, 255, 255));
        btnThemThe.setText("Thêm Thẻ");
        btnThemThe.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnThemTheActionPerformed(evt);
            }
        });
        pBtnThe.add(btnThemThe);

        btnSuaThe.setBackground(new java.awt.Color(255, 152, 0));
        btnSuaThe.setForeground(new java.awt.Color(255, 255, 255));
        btnSuaThe.setText("Đổi Trạng Thái");
        btnSuaThe.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSuaTheActionPerformed(evt);
            }
        });
        pBtnThe.add(btnSuaThe);

        btnXoaThe.setBackground(new java.awt.Color(211, 47, 47));
        btnXoaThe.setForeground(new java.awt.Color(255, 255, 255));
        btnXoaThe.setText("Xóa Thẻ");
        btnXoaThe.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnXoaTheActionPerformed(evt);
            }
        });
        pBtnThe.add(btnXoaThe);

        btnLamMoiThe.setText("Làm Mới");
        btnLamMoiThe.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLamMoiTheActionPerformed(evt);
            }
        });
        pBtnThe.add(btnLamMoiThe);

        javax.swing.GroupLayout pTraiTheLayout = new javax.swing.GroupLayout(pTraiThe);
        pTraiThe.setLayout(pTraiTheLayout);
        pTraiTheLayout.setHorizontalGroup(
            pTraiTheLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pTraiTheLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pTraiTheLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtMaThe)
                    .addComponent(cboTrangThaiThe, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(pBtnThe, javax.swing.GroupLayout.DEFAULT_SIZE, 256, Short.MAX_VALUE)
                    .addGroup(pTraiTheLayout.createSequentialGroup()
                        .addGroup(pTraiTheLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1)
                            .addComponent(jLabel2))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        pTraiTheLayout.setVerticalGroup(
            pTraiTheLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pTraiTheLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtMaThe, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(cboTrangThaiThe, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(pBtnThe, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(181, Short.MAX_VALUE))
        );

        pTabThe.add(pTraiThe, java.awt.BorderLayout.WEST);

        tblTheXe.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Mã Thẻ Xe", "Trạng Thái Hoạt Động"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblTheXe.setRowHeight(26);
        jScrollPane1.setViewportView(tblTheXe);

        pTabThe.add(jScrollPane1, java.awt.BorderLayout.CENTER);

        tabPane.addTab("Quản Lý Thẻ Xe", pTabThe);

        pTabLoai.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));
        pTabLoai.setLayout(new java.awt.BorderLayout(10, 10));

        pTraiLoai.setBorder(javax.swing.BorderFactory.createTitledBorder("Cập Nhật Giá Vé"));
        pTraiLoai.setPreferredSize(new java.awt.Dimension(280, 420));

        jLabel3.setText("Mã Loại Xe:");

        jLabel4.setText("Tên Loại Xe:");

        jLabel5.setText("Giá Vé (VNĐ):");

        btnCapNhatGia.setBackground(new java.awt.Color(46, 125, 50));
        btnCapNhatGia.setFont(new java.awt.Font("Arial", 1, 13)); // NOI18N
        btnCapNhatGia.setForeground(new java.awt.Color(255, 255, 255));
        btnCapNhatGia.setText("Cập Nhật Giá Vé");
        btnCapNhatGia.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCapNhatGiaActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pTraiLoaiLayout = new javax.swing.GroupLayout(pTraiLoai);
        pTraiLoai.setLayout(pTraiLoaiLayout);
        pTraiLoaiLayout.setHorizontalGroup(
            pTraiLoaiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pTraiLoaiLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pTraiLoaiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtMaLoai)
                    .addComponent(txtTenLoai)
                    .addComponent(txtGiaVe)
                    .addComponent(btnCapNhatGia, javax.swing.GroupLayout.DEFAULT_SIZE, 256, Short.MAX_VALUE)
                    .addGroup(pTraiLoaiLayout.createSequentialGroup()
                        .addGroup(pTraiLoaiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel3)
                            .addComponent(jLabel4)
                            .addComponent(jLabel5))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        pTraiLoaiLayout.setVerticalGroup(
            pTraiLoaiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pTraiLoaiLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtMaLoai, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtTenLoai, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel5)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtGiaVe, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnCapNhatGia, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(161, Short.MAX_VALUE))
        );

        pTabLoai.add(pTraiLoai, java.awt.BorderLayout.WEST);

        tblLoaiXe.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Mã Loại Xe", "Tên Loại Xe", "Giá Vé Lượt"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblLoaiXe.setRowHeight(26);
        jScrollPane2.setViewportView(tblLoaiXe);

        pTabLoai.add(jScrollPane2, java.awt.BorderLayout.CENTER);

        tabPane.addTab("Bảng Giá Vé Các Loại Xe", pTabLoai);

        getContentPane().add(tabPane, java.awt.BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnQuayLaiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnQuayLaiActionPerformed
        this.dispose();
        new QuanLyXeFrame(nvHienTai).setVisible(true);
    }//GEN-LAST:event_btnQuayLaiActionPerformed

    private void btnThemTheActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnThemTheActionPerformed
        xuLyThemThe();
    }//GEN-LAST:event_btnThemTheActionPerformed

    private void btnSuaTheActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSuaTheActionPerformed
        xuLySuaThe();
    }//GEN-LAST:event_btnSuaTheActionPerformed

    private void btnXoaTheActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnXoaTheActionPerformed
        xuLyXoaThe();
    }//GEN-LAST:event_btnXoaTheActionPerformed

    private void btnLamMoiTheActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLamMoiTheActionPerformed
        txtMaThe.setText("");
        txtMaThe.setEditable(true);
        tblTheXe.clearSelection();
        taiDuLieuThe();
    }//GEN-LAST:event_btnLamMoiTheActionPerformed

    private void btnCapNhatGiaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCapNhatGiaActionPerformed
        xuLyCapNhatGia();
    }//GEN-LAST:event_btnCapNhatGiaActionPerformed

    private void taiDuLieuThe() {
        modelTheXe.setRowCount(0);
        boolean coSQL = false;
        try {
            Connection conn = KetNoiDB.getKetNoi();
            if (conn != null) {
                Statement st = conn.createStatement();
                ResultSet rs = st.executeQuery("SELECT * FROM TheXe ORDER BY MaThe");
                while (rs.next()) {
                    coSQL = true;
                    modelTheXe.addRow(new Object[]{rs.getString("MaThe"), rs.getString("TrangThai")});
                }
                rs.close();
                st.close();
                conn.close();
            }
        } catch (Exception ignored) {}

        if (!coSQL) {
            for (TheXe t : mockTheList) {
                modelTheXe.addRow(new Object[]{t.getMaThe(), t.getTrangThai()});
            }
        }
    }

    private void xuLyThemThe() {
        String ma = txtMaThe.getText().trim();
        String tt = (String) cboTrangThaiThe.getSelectedItem();
        if (ma.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập Mã Thẻ Xe!", "Cảnh báo", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            Connection conn = KetNoiDB.getKetNoi();
            if (conn != null) {
                PreparedStatement ps = conn.prepareStatement("INSERT INTO TheXe (MaThe, TrangThai) VALUES (?, ?)");
                ps.setString(1, ma);
                ps.setString(2, tt);
                ps.executeUpdate();
                ps.close();
                conn.close();
                JOptionPane.showMessageDialog(this, "Thêm thẻ xe " + ma + " thành công!");
                txtMaThe.setText("");
                taiDuLieuThe();
                return;
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Lỗi thêm thẻ: " + e.getMessage(), "Lỗi SQL", JOptionPane.ERROR_MESSAGE);
            return;
        }

        mockTheList.add(new TheXe(ma, tt));
        JOptionPane.showMessageDialog(this, "Thêm thẻ thành công (chế độ demo)!");
        taiDuLieuThe();
    }

    private void xuLySuaThe() {
        int row = tblTheXe.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Vui lòng click chọn thẻ xe trong bảng để sửa!", "Nhắc nhở", JOptionPane.WARNING_MESSAGE);
            return;
        }
        String ma = txtMaThe.getText().trim();
        String tt = (String) cboTrangThaiThe.getSelectedItem();

        try {
            Connection conn = KetNoiDB.getKetNoi();
            if (conn != null) {
                PreparedStatement ps = conn.prepareStatement("UPDATE TheXe SET TrangThai = ? WHERE MaThe = ?");
                ps.setString(1, tt);
                ps.setString(2, ma);
                ps.executeUpdate();
                ps.close();
                conn.close();
                JOptionPane.showMessageDialog(this, "Cập nhật thẻ " + ma + " thành công!");
                taiDuLieuThe();
                return;
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Lỗi cập nhật: " + e.getMessage(), "Lỗi SQL", JOptionPane.ERROR_MESSAGE);
            return;
        }

        for (TheXe t : mockTheList) {
            if (t.getMaThe().equalsIgnoreCase(ma)) {
                t.setTrangThai(tt);
                break;
            }
        }
        JOptionPane.showMessageDialog(this, "Cập nhật thành công (chế độ demo)!");
        taiDuLieuThe();
    }

    private void xuLyXoaThe() {
        int row = tblTheXe.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Vui lòng click chọn thẻ xe cần xóa!", "Nhắc nhở", JOptionPane.WARNING_MESSAGE);
            return;
        }
        String ma = (String) modelTheXe.getValueAt(row, 0);

        int confirm = JOptionPane.showConfirmDialog(this, "Xóa thẻ xe " + ma + "?", "Xác nhận", JOptionPane.YES_NO_OPTION);
        if (confirm != JOptionPane.YES_OPTION) return;

        try {
            Connection conn = KetNoiDB.getKetNoi();
            if (conn != null) {
                PreparedStatement ps = conn.prepareStatement("DELETE FROM TheXe WHERE MaThe = ?");
                ps.setString(1, ma);
                ps.executeUpdate();
                ps.close();
                conn.close();
                JOptionPane.showMessageDialog(this, "Xóa thẻ " + ma + " thành công!");
                taiDuLieuThe();
                return;
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Không thể xóa thẻ đang có dữ liệu lượt gửi: " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
            return;
        }

        mockTheList.removeIf(t -> t.getMaThe().equalsIgnoreCase(ma));
        JOptionPane.showMessageDialog(this, "Đã xóa thẻ (chế độ demo)!");
        taiDuLieuThe();
    }

    private void taiDuLieuLoaiXe() {
        modelLoaiXe.setRowCount(0);
        boolean coSQL = false;
        try {
            Connection conn = KetNoiDB.getKetNoi();
            if (conn != null) {
                Statement st = conn.createStatement();
                ResultSet rs = st.executeQuery("SELECT * FROM LoaiXe ORDER BY MaLoaiXe");
                while (rs.next()) {
                    coSQL = true;
                    modelLoaiXe.addRow(new Object[]{
                            rs.getString("MaLoaiXe"),
                            rs.getString("TenLoaiXe"),
                            tienFormat.format(rs.getDouble("GiaVe"))
                    });
                }
                rs.close();
                st.close();
                conn.close();
            }
        } catch (Exception ignored) {}

        if (!coSQL) {
            for (LoaiXe lx : mockLoaiList) {
                modelLoaiXe.addRow(new Object[]{lx.getMaLoaiXe(), lx.getTenLoaiXe(), tienFormat.format(lx.getGiaVe())});
            }
        }
    }

    private void xuLyCapNhatGia() {
        int row = tblLoaiXe.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn loại xe trên bảng!", "Nhắc nhở", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String ma = txtMaLoai.getText().trim();
        String ten = txtTenLoai.getText().trim();
        double gia;
        try {
            gia = Double.parseDouble(txtGiaVe.getText().trim());
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Giá vé phải là số nguyên dương hợp lệ!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            Connection conn = KetNoiDB.getKetNoi();
            if (conn != null) {
                PreparedStatement ps = conn.prepareStatement("UPDATE LoaiXe SET TenLoaiXe = ?, GiaVe = ? WHERE MaLoaiXe = ?");
                ps.setString(1, ten);
                ps.setDouble(2, gia);
                ps.setString(3, ma);
                ps.executeUpdate();
                ps.close();
                conn.close();
                JOptionPane.showMessageDialog(this, "Cập nhật bảng giá thành công!");
                taiDuLieuLoaiXe();
                return;
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Lỗi cập nhật: " + e.getMessage(), "Lỗi SQL", JOptionPane.ERROR_MESSAGE);
            return;
        }

        for (LoaiXe lx : mockLoaiList) {
            if (lx.getMaLoaiXe().equalsIgnoreCase(ma)) {
                lx.setTenLoaiXe(ten);
                lx.setGiaVe(gia);
                break;
            }
        }
        JOptionPane.showMessageDialog(this, "Cập nhật thành công (chế độ demo)!");
        taiDuLieuLoaiXe();
    }

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new QuanLyTheXeFrame().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCapNhatGia;
    private javax.swing.JButton btnLamMoiThe;
    private javax.swing.JButton btnQuayLai;
    private javax.swing.JButton btnSuaThe;
    private javax.swing.JButton btnThemThe;
    private javax.swing.JButton btnXoaThe;
    private javax.swing.JComboBox<String> cboTrangThaiThe;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JLabel lblTieuDe;
    private javax.swing.JPanel pBtnThe;
    private javax.swing.JPanel pHeader;
    private javax.swing.JPanel pTabLoai;
    private javax.swing.JPanel pTabThe;
    private javax.swing.JPanel pTraiLoai;
    private javax.swing.JPanel pTraiThe;
    private javax.swing.JTabbedPane tabPane;
    private javax.swing.JTable tblLoaiXe;
    private javax.swing.JTable tblTheXe;
    private javax.swing.JTextField txtGiaVe;
    private javax.swing.JTextField txtMaLoai;
    private javax.swing.JTextField txtMaThe;
    private javax.swing.JTextField txtTenLoai;
    // End of variables declaration//GEN-END:variables
}
