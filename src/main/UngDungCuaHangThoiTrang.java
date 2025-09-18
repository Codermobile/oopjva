package main;

import gui.ManHinhChinh;
import javax.swing.SwingUtilities;

public class UngDungCuaHangThoiTrang {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new ManHinhChinh();
        });
    }
}