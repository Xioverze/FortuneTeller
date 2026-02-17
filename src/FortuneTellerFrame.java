import javax.swing.*;
import java.awt.*;
import java.util.Random;

public class FortuneTellerFrame extends JFrame {

    private JTextArea fortuneArea;
    private Random random = new Random();
    private int lastIndex = -1;

    private String[] fortunes = {
            "You will debug something on the first try. Suspicious.",
            "A null pointer lurks in your future.",
            "Your code will compile but not behave.",
            "Coffee will solve at least one problem today. No creamer 2 sugars.",
            "Someone will say 'it works on my machine.'",
            "You should play ULTRAKILL.",
            "You will refactor and regret it.",
            "Your github commits will look productive.",
            "Sleep is optional. Apparently.",
            "Have you tried turning it off and back on again",
            "Stack overflow will guide you.",
            "You will relapse back into vibe-coding."
    };

    public FortuneTellerFrame() {
        setTitle("Fortune Terminal");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        getContentPane().setBackground(Color.BLACK);

        createTopPanel();
        createMiddlePanel();
        createBottomPanel();
        setFrameSizeAndCenter();

        setVisible(true);
    }

    private Font loadCustomFont(float size) {
        try {
            Font baseFont = Font.createFont(
                    Font.TRUETYPE_FONT,
                    getClass().getResourceAsStream("/VCR_OSD_MONO.ttf")
            );
            return baseFont.deriveFont(size);
        } catch (Exception e) {
            return new Font("Monospaced", Font.PLAIN, (int) size);
        }
    }

    private void createTopPanel() {
        JPanel topPanel = new JPanel();
        topPanel.setBackground(Color.BLACK);

        ImageIcon originalIcon = new ImageIcon(
                getClass().getResource("/fortune.png")
        );

        Image scaledImage = originalIcon.getImage().getScaledInstance(
                180, 180, Image.SCALE_SMOOTH
        );

        ImageIcon scaledIcon = new ImageIcon(scaledImage);

        JLabel titleLabel = new JLabel("FORTUNE TERMINAL", scaledIcon, JLabel.CENTER);
        titleLabel.setHorizontalTextPosition(JLabel.CENTER);
        titleLabel.setVerticalTextPosition(JLabel.BOTTOM);
        titleLabel.setIconTextGap(15);

        titleLabel.setFont(loadCustomFont(42f));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setBackground(Color.BLACK);
        titleLabel.setOpaque(true);

        topPanel.add(titleLabel);
        add(topPanel, BorderLayout.NORTH);
    }

    private void createMiddlePanel() {
        JPanel middlePanel = new JPanel(new BorderLayout());
        middlePanel.setBackground(Color.BLACK);

        fortuneArea = new JTextArea();
        fortuneArea.setEditable(false);
        fortuneArea.setBackground(Color.BLACK);
        fortuneArea.setForeground(Color.WHITE);
        fortuneArea.setCaretColor(Color.WHITE);

        // slightly larger size prevents descender clipping
        fortuneArea.setFont(loadCustomFont(22f));

        // spacing so letters like b, g, p don't get cut
        fortuneArea.setMargin(new Insets(10, 10, 10, 10));
        fortuneArea.setLineWrap(true);
        fortuneArea.setWrapStyleWord(true);

        JScrollPane scrollPane = new JScrollPane(fortuneArea);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        scrollPane.getViewport().setBackground(Color.BLACK);

        middlePanel.add(scrollPane, BorderLayout.CENTER);
        add(middlePanel, BorderLayout.CENTER);
    }


    private void createBottomPanel() {
        JPanel bottomPanel = new JPanel();
        bottomPanel.setBackground(Color.BLACK);

        JButton readButton = new JButton("READ_MY_FORTUNE");
        JButton quitButton = new JButton("EXIT");

        readButton.setFont(loadCustomFont(18f));
        quitButton.setFont(loadCustomFont(18f));

        styleButton(readButton);
        styleButton(quitButton);

        readButton.addActionListener(e -> displayFortune());
        quitButton.addActionListener(e -> System.exit(0));

        bottomPanel.add(readButton);
        bottomPanel.add(quitButton);

        add(bottomPanel, BorderLayout.SOUTH);
    }

    private void styleButton(JButton button) {
        button.setBackground(Color.BLACK);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createLineBorder(Color.WHITE));
        button.setContentAreaFilled(false);
    }

    private void displayFortune() {
        int index;
        do {
            index = random.nextInt(fortunes.length);
        } while (index == lastIndex);

        lastIndex = index;

        fortuneArea.append("> " + fortunes[index] + "\n");
    }

    private void setFrameSizeAndCenter() {
        Toolkit toolkit = Toolkit.getDefaultToolkit();
        Dimension screenSize = toolkit.getScreenSize();

        int width = (int)(screenSize.width * 0.75);
        int height = (int)(screenSize.height * 0.75);

        setSize(width, height);
        setLocationRelativeTo(null);
    }
}
