package da_qlxe;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class QuanLyNhanVienFrame extends javax.swing.JFrame {
    private DefaultTableModel modelBang;
    private NhanVien nvDangNhap;

    // Danh sách lưu tạm nếu mất mạng CSDL
    private static final List<NhanVien> mockList = new ArrayList<>();
    static {
        mockList.add(new NhanVien("NV01", "Nguyễn Văn Quản Lý", "admin", "admin123", "Admin"));
        mockList.add(new NhanVien("NV02", "Trần Thị Thu", "nhanvien1", "123456", "Nhân Viên"));
        mockList.add(new NhanVien("NV03", "Lê Văn Hùng", "nhanvien2", "123456", "Nhân Viên"));
    }

    public QuanLyNhanVienFrame() {
        this(new NhanVien("NV01", "Admin", "admin", "admin123", "Admin"));
    }

    public QuanLyNhanVienFrame(NhanVien nv) {
        this.nvDangNhap = nv;
        initComponents();
        setSize(950, 580);
        setLocationRelativeTo(null);

        modelBang = (DefaultTableModel) tblNhanVien.getModel();

        tblNhanVien.getSelectionModel().addListSelectionListener(e -> {
            int row = tblNhanVien.getSelectedRow();
            if (row >= 0) {
                txtMaNV.setText((String) modelBang.getValueAt(row, 0));
                txtTenNV.setText((String) modelBang.getValueAt(row, 1));
                txtTenDangNhap.setText((String) modelBang.getValueAt(row, 2));
                txtMatKhau.setText((String) modelBang.getValueAt(row, 3));
                String vaiTro = (String) modelBang.getValueAt(row, 4);
                cboVaiTro.setSelectedItem(vaiTro);
                txtMaNV.setEditable(false);
            }
        });

        taiBangNhanVien("");
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pHeader = new javax.swing.JPanel();
        lblTieuDe = new javax.swing.JLabel();
        btnQuayLai = new javax.swing.JButton();
        pTrai = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        txtMaNV = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        txtTenNV = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        txtTenDangNhap = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        txtMatKhau = new javax.swing.JPasswordField();
        jLabel5 = new javax.swing.JLabel();
        cboVaiTro = new javax.swing.JComboBox<>();
        pNhomNut = new javax.swing.JPanel();
        btnThem = new javax.swing.JButton();
        btnSua = new javax.swing.JButton();
        btnXoa = new javax.swing.JButton();
        btnLamMoi = new javax.swing.JButton();
        jLabel6 = new javax.swing.JLabel();
        txtTimKiem = new javax.swing.JTextField();
        btnTimKiem = new javax.swing.JButton();
        pPhai = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblNhanVien = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("QUẢN LÝ NHÂN VIÊN - ĐỒ ÁN BÃI GỬI XE");
        getContentPane().setLayout(new java.awt.BorderLayout(10, 10));

        pHeader.setBackground(new java.awt.Color(41, 128, 185));
        pHeader.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 15, 10, 15));
        pHeader.setLayout(new java.awt.BorderLayout());

        lblTieuDe.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        lblTieuDe.setForeground(new java.awt.Color(255, 255, 255));
        lblTieuDe.setText("DANH MỤC QUẢN LÝ NHÂN VIÊN");
        pHeader.add(lblTieuDe, java.awt.BorderLayout.WEST);

        btnQuayLai.setText("Quay Lại Quản Lý Xe");
        btnQuayLai.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnQuayLaiActionPerformed(evt);
            }
        });
        pHeader.add(btnQuayLai, java.awt.BorderLayout.EAST);

        getContentPane().add(pHeader, java.awt.BorderLayout.NORTH);

        pTrai.setBorder(javax.swing.BorderFactory.createTitledBorder("Thông Tin Nhân Viên"));
        pTrai.setPreferredSize(new java.awt.Dimension(320, 480));

        jLabel1.setText("Mã Nhân Viên (VD: NV04):");

        jLabel2.setText("Họ Và Tên:");

        jLabel3.setText("Tên Đăng Nhập:");

        jLabel4.setText("Mật Khẩu:");

        jLabel5.setText("Vai Trò / Quyền Hạn:");

        cboVaiTro.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Nhân Viên", "Admin" }));

        pNhomNut.setLayout(new java.awt.GridLayout(2, 2, 6, 6));

        btnThem.setBackground(new java.awt.Color(46, 125, 50));
        btnThem.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnThem.setForeground(new java.awt.Color(255, 255, 255));
        btnThem.setText("Thêm Mới");
        btnThem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnThemActionPerformed(evt);
            }
        });
        pNhomNut.add(btnThem);

        btnSua.setBackground(new java.awt.Color(255, 152, 0));
        btnSua.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnSua.setForeground(new java.awt.Color(255, 255, 255));
        btnSua.setText("Sửa Đổi");
        btnSua.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSuaActionPerformed(evt);
            }
        });
        pNhomNut.add(btnSua);

        btnXoa.setBackground(new java.awt.Color(211, 47, 47));
        btnXoa.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnXoa.setForeground(new java.awt.Color(255, 255, 255));
        btnXoa.setText("Xóa Bỏ");
        btnXoa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnXoaActionPerformed(evt);
            }
        });
        pNhomNut.add(btnXoa);

        btnLamMoi.setText("Làm Mới");
        btnLamMoi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLamMoiActionPerformed(evt);
            }
        });
        pNhomNut.add(btnLamMoi);

        jLabel6.setText("Tìm Kiếm Theo Tên / Mã NV:");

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
                    .addComponent(txtMaNV)
                    .addComponent(txtTenNV)
                    .addComponent(txtTenDangNhap)
                    .addComponent(txtMatKhau)
                    .addComponent(cboVaiTro, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(pNhomNut, javax.swing.GroupLayout.DEFAULT_SIZE, 298, Short.MAX_VALUE)
                    .addComponent(txtTimKiem)
                    .addComponent(btnTimKiem, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(pTraiLayout.createSequentialGroup()
                        .addGroup(pTraiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1)
                            .addComponent(jLabel2)
                            .addComponent(jLabel3)
                            .addComponent(jLabel4)
                            .addComponent(jLabel5)
                            .addComponent(jLabel6))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        pTraiLayout.setVerticalGroup(
            pTraiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pTraiLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtMaNV, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtTenNV, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtTenDangNhap, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtMatKhau, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel5)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(cboVaiTro, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(pNhomNut, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel6)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtTimKiem, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnTimKiem, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(73, Short.MAX_VALUE))
        );

        getContentPane().add(pTrai, java.awt.BorderLayout.WEST);

        pPhai.setBorder(javax.swing.BorderFactory.createTitledBorder("Danh Sách Nhân Viên (Click dòng để Sửa/Xóa)"));
        pPhai.setLayout(new java.awt.BorderLayout());

        tblNhanVien.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Mã NV", "Họ Và Tên", "Tên Đăng Nhập", "Mật Khẩu", "Vai Trò"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblNhanVien.setRowHeight(25);
        jScrollPane1.setViewportView(tblNhanVien);

        pPhai.add(jScrollPane1, java.awt.BorderLayout.CENTER);

        getContentPane().add(pPhai, java.awt.BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnQuayLaiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnQuayLaiActionPerformed
        this.dispose();
        new QuanLyXeFrame(nvDangNhap).setVisible(true);
    }//GEN-LAST:event_btnQuayLaiActionPerformed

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
        lamMoiForm();
    }//GEN-LAST:event_btnLamMoiActionPerformed

    private void txtTimKiemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtTimKiemActionPerformed
        taiBangNhanVien(txtTimKiem.getText().trim());
    }//GEN-LAST:event_txtTimKiemActionPerformed

    private void btnTimKiemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTimKiemActionPerformed
        taiBangNhanVien(txtTimKiem.getText().trim());
    }//GEN-LAST:event_btnTimKiemActionPerformed

    private void lamMoiForm() {
        txtMaNV.setText("");
        txtMaNV.setEditable(true);
        txtTenNV.setText("");
        txtTenDangNhap.setText("");
        txtMatKhau.setText("");
        txtTimKiem.setText("");
        cboVaiTro.setSelectedIndex(0);
        tblNhanVien.clearSelection();
        taiBangNhanVien("");
    }

    private void taiBangNhanVien(String tuKhoa) {
        modelBang.setRowCount(0);
        boolean coSQL = false;

        try {
            Connection conn = KetNoiDB.getKetNoi();
            if (conn != null) {
                String sql = "SELECT * FROM NhanVien";
                if (!tuKhoa.isEmpty()) {
                    sql += " WHERE MaNV LIKE ? OR TenNV LIKE ? OR TenDangNhap LIKE ?";
                }
                sql += " ORDER BY MaNV";
                PreparedStatement ps = conn.prepareStatement(sql);
                if (!tuKhoa.isEmpty()) {
                    String pattern = "%" + tuKhoa + "%";
                    ps.setString(1, pattern);
                    ps.setString(2, pattern);
                    ps.setString(3, pattern);
                }
                ResultSet rs = ps.executeQuery();
                while (rs.next()) {
                    coSQL = true;
                    modelBang.addRow(new Object[]{
                            rs.getString("MaNV"),
                            rs.getString("TenNV"),
                            rs.getString("TenDangNhap"),
                            rs.getString("MatKhau"),
                            rs.getString("VaiTro")
                    });
                }
                rs.close();
                ps.close();
                conn.close();
            }
        } catch (Exception e) {
            System.err.println("Lỗi tải nhân viên: " + e.getMessage());
        }

        if (!coSQL) {
            for (NhanVien nv : mockList) {
                if (tuKhoa.isEmpty() || nv.getMaNV().toLowerCase().contains(tuKhoa.toLowerCase()) || nv.getTenNV().toLowerCase().contains(tuKhoa.toLowerCase())) {
                    modelBang.addRow(new Object[]{
                            nv.getMaNV(), nv.getTenNV(), nv.getTenDangNhap(), nv.getMatKhau(), nv.getVaiTro()
                    });
                }
            }
        }
    }

    private void xuLyThem() {
        String ma = txtMaNV.getText().trim();
        String ten = txtTenNV.getText().trim();
        String user = txtTenDangNhap.getText().trim();
        String pass = new String(txtMatKhau.getPassword());
        String vaiTro = (String) cboVaiTro.getSelectedItem();

        if (ma.isEmpty() || ten.isEmpty() || user.isEmpty() || pass.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập đầy đủ tất cả thông tin!", "Thông Báo", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            Connection conn = KetNoiDB.getKetNoi();
            if (conn != null) {
                String checkSql = "SELECT COUNT(*) FROM NhanVien WHERE MaNV = ?";
                PreparedStatement psCheck = conn.prepareStatement(checkSql);
                psCheck.setString(1, ma);
                ResultSet rs = psCheck.executeQuery();
                if (rs.next() && rs.getInt(1) > 0) {
                    JOptionPane.showMessageDialog(this, "Mã nhân viên " + ma + " đã tồn tại!", "Trùng Khóa Chính", JOptionPane.ERROR_MESSAGE);
                    conn.close();
                    return;
                }

                String insertSql = "INSERT INTO NhanVien (MaNV, TenNV, TenDangNhap, MatKhau, VaiTro) VALUES (?, ?, ?, ?, ?)";
                PreparedStatement ps = conn.prepareStatement(insertSql);
                ps.setString(1, ma);
                ps.setString(2, ten);
                ps.setString(3, user);
                ps.setString(4, pass);
                ps.setString(5, vaiTro);
                ps.executeUpdate();
                ps.close();
                conn.close();

                JOptionPane.showMessageDialog(this, "Thêm nhân viên " + ten + " thành công!");
                lamMoiForm();
                return;
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Lỗi thêm nhân viên: " + e.getMessage(), "Lỗi SQL", JOptionPane.ERROR_MESSAGE);
            return;
        }

        mockList.add(new NhanVien(ma, ten, user, pass, vaiTro));
        JOptionPane.showMessageDialog(this, "Thêm nhân viên thành công (chế độ demo)!");
        lamMoiForm();
    }

    private void xuLySua() {
        int row = tblNhanVien.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Vui lòng click chọn 1 nhân viên trong bảng để sửa!", "Nhắc nhở", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String ma = txtMaNV.getText().trim();
        String ten = txtTenNV.getText().trim();
        String user = txtTenDangNhap.getText().trim();
        String pass = new String(txtMatKhau.getPassword());
        String vaiTro = (String) cboVaiTro.getSelectedItem();

        try {
            Connection conn = KetNoiDB.getKetNoi();
            if (conn != null) {
                String updateSql = "UPDATE NhanVien SET TenNV = ?, TenDangNhap = ?, MatKhau = ?, VaiTro = ? WHERE MaNV = ?";
                PreparedStatement ps = conn.prepareStatement(updateSql);
                ps.setString(1, ten);
                ps.setString(2, user);
                ps.setString(3, pass);
                ps.setString(4, vaiTro);
                ps.setString(5, ma);
                ps.executeUpdate();
                ps.close();
                conn.close();

                JOptionPane.showMessageDialog(this, "Cập nhật nhân viên " + ma + " thành công!");
                lamMoiForm();
                return;
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Lỗi cập nhật: " + e.getMessage(), "Lỗi SQL", JOptionPane.ERROR_MESSAGE);
            return;
        }

        for (NhanVien nv : mockList) {
            if (nv.getMaNV().equalsIgnoreCase(ma)) {
                nv.setTenNV(ten);
                nv.setTenDangNhap(user);
                nv.setMatKhau(pass);
                nv.setVaiTro(vaiTro);
                break;
            }
        }
        JOptionPane.showMessageDialog(this, "Cập nhật thành công (chế độ demo)!");
        lamMoiForm();
    }

    private void xuLyXoa() {
        int row = tblNhanVien.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Vui lòng click chọn 1 nhân viên trong bảng để xóa!", "Nhắc nhở", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String ma = (String) modelBang.getValueAt(row, 0);
        String ten = (String) modelBang.getValueAt(row, 1);

        if (ma.equalsIgnoreCase("NV01") || ma.equalsIgnoreCase(nvDangNhap.getMaNV())) {
            JOptionPane.showMessageDialog(this, "Không thể xóa tài khoản Admin đang hoạt động!", "Bảo Vệ", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int xacNhan = JOptionPane.showConfirmDialog(this,
                "Bạn có chắc chắn muốn xóa nhân viên [" + ten + "] (Mã: " + ma + ")?",
                "Xác Nhận Xóa", JOptionPane.YES_NO_OPTION);

        if (xacNhan != JOptionPane.YES_OPTION) return;

        try {
            Connection conn = KetNoiDB.getKetNoi();
            if (conn != null) {
                String delSql = "DELETE FROM NhanVien WHERE MaNV = ?";
                PreparedStatement ps = conn.prepareStatement(delSql);
                ps.setString(1, ma);
                ps.executeUpdate();
                ps.close();
                conn.close();

                JOptionPane.showMessageDialog(this, "Xóa nhân viên " + ma + " thành công!");
                lamMoiForm();
                return;
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Không thể xóa nhân viên này (có thể đã có lượt gửi xe liên quan): " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
            return;
        }

        mockList.removeIf(nv -> nv.getMaNV().equalsIgnoreCase(ma));
        JOptionPane.showMessageDialog(this, "Đã xóa nhân viên (chế độ demo)!");
        lamMoiForm();
    }

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new QuanLyNhanVienFrame().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnLamMoi;
    private javax.swing.JButton btnQuayLai;
    private javax.swing.JButton btnSua;
    private javax.swing.JButton btnThem;
    private javax.swing.JButton btnTimKiem;
    private javax.swing.JButton btnXoa;
    private javax.swing.JComboBox<String> cboVaiTro;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblTieuDe;
    private javax.swing.JPanel pHeader;
    private javax.swing.JPanel pNhomNut;
    private javax.swing.JPanel pPhai;
    private javax.swing.JPanel pTrai;
    private javax.swing.JTable tblNhanVien;
    private javax.swing.JTextField txtMaNV;
    private javax.swing.JPasswordField txtMatKhau;
    private javax.swing.JTextField txtTenDangNhap;
    private javax.swing.JTextField txtTenNV;
    private javax.swing.JTextField txtTimKiem;
    // End of variables declaration//GEN-END:variables
}
