package com.guessinggame.gui;

import com.guessinggame.model.SessionStats;
import com.guessinggame.util.UIConstants;

import javax.swing.*;
import java.awt.*;

/** Settings window: background theme (Light, Dark, System, Custom) and intro replay. */
public final class SettingsDialog {

    private SettingsDialog() {}

    public static void show(MainFrame frame, SessionStats stats) {
        JDialog dlg = new JDialog(frame, "Settings", true);
        dlg.setLayout(new BorderLayout());

        String[] modes  = { "LIGHT", "DARK", "SYSTEM", "CUSTOM" };
        String[] labels = { "Light", "Dark", "System (follow Windows)", "Custom color" };
        JRadioButton[] radios = new JRadioButton[modes.length];
        ButtonGroup group = new ButtonGroup();

        JPanel body = new JPanel();
        body.setLayout(new BoxLayout(body, BoxLayout.Y_AXIS));
        body.setBorder(BorderFactory.createEmptyBorder(16, 22, 8, 22));

        JLabel title = new JLabel("Background theme");
        title.setFont(UIConstants.FONT_H2);
        body.add(title);
        body.add(Box.createVerticalStrut(8));

        for (int i = 0; i < modes.length; i++) {
            radios[i] = new JRadioButton(labels[i], modes[i].equals(stats.getThemeMode()));
            group.add(radios[i]);
            body.add(radios[i]);
        }

        final int[] custom = { stats.getCustomColor() };
        JButton btnColor = new JButton("Pick color...");
        btnColor.setAlignmentX(Component.LEFT_ALIGNMENT);
        btnColor.addActionListener(e -> {
            Color c = JColorChooser.showDialog(dlg, "Choose background color", new Color(custom[0]));
            if (c != null) {
                custom[0] = c.getRGB() & 0xFFFFFF;
                radios[3].setSelected(true);
            }
        });
        body.add(Box.createVerticalStrut(6));
        body.add(btnColor);

        body.add(Box.createVerticalStrut(14));
        JCheckBox chkIntro = new JCheckBox("Show the intro on next launch", !stats.isIntroSeen());
        body.add(chkIntro);

        JButton btnApply = new JButton("Apply");
        btnApply.addActionListener(e -> {
            for (int i = 0; i < modes.length; i++) {
                if (radios[i].isSelected()) stats.setThemeMode(modes[i]);
            }
            stats.setCustomColor(custom[0]);
            stats.setIntroSeen(!chkIntro.isSelected());
            UIConstants.applyTheme(stats.getThemeMode(), stats.getCustomColor());
            dlg.dispose();
            frame.showWelcome();   // rebuild the menu with the new colors
        });
        JButton btnCancel = new JButton("Cancel");
        btnCancel.addActionListener(e -> dlg.dispose());

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 8));
        buttons.add(btnCancel);
        buttons.add(btnApply);

        dlg.add(body, BorderLayout.CENTER);
        dlg.add(buttons, BorderLayout.SOUTH);
        dlg.pack();
        dlg.setLocationRelativeTo(frame);
        dlg.setVisible(true);
    }
}