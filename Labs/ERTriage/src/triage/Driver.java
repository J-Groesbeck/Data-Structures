package triage;
import java.awt.event.ActionEvent;
import java.awt.*;
import javax.swing.*; 

public class Driver{

        private ERTriage simulation;

        private class PatientPanel extends JPanel {
        private PatientPanel() {
            super();
        }
        @Override
        public void paintComponent(Graphics g) {
            super.paintComponent(g);
            int[] patientDim = { 120, 80 };
            int tabY = (this.getHeight() / 2) - 70;
            int tabX = 15;
            int position = 1;
            Patient [] arr = simulation.getERArray();
            for (int i = 0; i < arr.length; i++) {
                if(arr[i] != null && arr[i].getGCS() == 15){
                    g.setColor(Color.GREEN);
                }
                else if(arr[i] != null && arr[i].getGCS() == 14){
                    g.setColor(new Color(250, 218, 94));
                    g.drawString(" " + arr[i].getGCS(), tabX + 50, tabY + 50);
                }
                else if (arr[i] != null && arr[i].getGCS() >= 9 && arr[i].getGCS() <= 13){        
                    g.setColor(new Color(255,140,0));
                    g.drawString(" " + arr[i].getGCS(), tabX + 50, tabY + 50);
                }   
                else if (arr[i] != null && arr[i].getGCS() <= 8){
                    g.setColor(Color.RED);
                    g.drawString(" " + arr[i].getGCS(), tabX + 50, tabY + 50);
                }
                else{
                    g.setColor(Color.GRAY);
                }
                g.fillRect(tabX, tabY, patientDim[0], patientDim[1]);
                g.setColor(Color.WHITE);
                if(i != 0){
                    //This keeps the first index 0 always grey and unlabeled
                    g.drawString("Index " + position++, tabX + 5, tabY + 15);
                    
                }
                //Draws the number of the GCS
                if(arr[i]!=null){
                    Font font = g.getFont();
                    int width  = getStringWidth(g,font,arr[i].getName());
                    int height = getStringHeight(g,font,arr[i].getName());
                    int textAscent = getStringAscent(g,font,arr[i].getName());

                    int x = (tabX) + (width - width)/2;
                    int y = tabY + (height - height)/2 + textAscent;
                    g.drawString(" " + arr[i].getGCS(), tabX + 50, tabY + 55);
                    g.drawString(" " + arr[i].getName(), x, y+20);

                }

                
                tabX += patientDim[0] + 15;
            }
            int panelWidth = (15 + (position * (patientDim[0] + 25)) < 450) ? (450) : (15 + (position * (patientDim[0] + 25)));
            this.setPreferredSize(new Dimension(panelWidth, 175));
        }

    }

    public Driver(){
        //Setting up the JFrame window that everything will be displayed on
        JFrame disp = new JFrame("ER Triage PQ Lab");
        disp.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        disp.setSize(600, 400);
        disp.setLocationRelativeTo(null);

        simulation = new ERTriage(); 

        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20)); 


        //NORTH of BorderLayout: Will hold the JTextfield, JSpinner, and JButton
        JPanel topPanel = new JPanel();
        topPanel.setLayout(new BoxLayout(topPanel, BoxLayout.X_AXIS));
        JLabel name = new JLabel("PATIENT NAME: ");
        JTextField nameField = new JTextField();
        JLabel GCS = new JLabel("GCS: ");
        JSpinner buttonGCS = new JSpinner(new SpinnerNumberModel(15, 3, 15, 1));
        JButton addButton = new JButton("ADD");
        topPanel.add(name);
        topPanel.add(nameField);
        topPanel.add(GCS);
        topPanel.add(buttonGCS);
        topPanel.add(addButton);
        topPanel.setPreferredSize(new Dimension(450, 50));

        //SOUTH of BorderLayout: Holds the Remove button
        JPanel bottomPanel = new JPanel();

        JButton removeButton = new JButton("REMOVE");
        JLabel patientSeen = new JLabel();
        removeButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        bottomPanel.add(removeButton);
        bottomPanel.add(patientSeen);
        bottomPanel.setPreferredSize(new Dimension(450, 50));

        //WHERE THE ARRAY STRUCTURE WILL BE VISUALIZED
        PatientPanel centerPanel = new PatientPanel();

        //FIX THIS SCROLL ISSUE
        JScrollPane scroll = new JScrollPane(centerPanel);
        scroll.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_ALWAYS);
        disp.add(scroll);
        scroll.setBorder(null);


        addButton.addActionListener((ActionEvent e) -> {
            int inGCS = (int) buttonGCS.getValue();
            String getPatientName = (String) (nameField.getText());
            if(getPatientName.equals("")){
                //warning that there's no name entered
                JOptionPane.showMessageDialog(disp, 
                "PLEASE ENTER A NAME", 
                "WARNING MESSAGE", 
                JOptionPane.INFORMATION_MESSAGE);                
            }
            else{
                try { 
                    simulation.insert(getPatientName, inGCS);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(disp, 
                    "Student insert() method threw an exception: " + ex.getMessage(), 
                    "Exception", 
                    JOptionPane.INFORMATION_MESSAGE);
                    return;
                }
                nameField.setText("");
            }
			
            SwingUtilities.invokeLater(new Runnable() {
                @Override
                public void run() {
                    centerPanel.revalidate();
                    centerPanel.repaint();
                    scroll.revalidate();
                    scroll.repaint();
                }
            });
        });

         removeButton.addActionListener((ActionEvent e) -> {
            Patient removed = null;
            try {
                removed = simulation.deleteMin();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(disp, 
                "Student deleteMin() method threw an exception: " + ex.getMessage(), 
                "Exception", 
                JOptionPane.INFORMATION_MESSAGE);
                return;
            }
            String removedName = removed == null ? "null" : removed.getName();
            patientSeen.setText("PATIENT REMOVED: " +  removedName);
            SwingUtilities.invokeLater(new Runnable() {
                @Override
                public void run() { 
                    centerPanel.revalidate();
                    centerPanel.repaint();
                    scroll.revalidate();
                    scroll.repaint();
                }
            });
        });

        panel.add(scroll, BorderLayout.CENTER);
        panel.add(bottomPanel, BorderLayout.SOUTH);
        panel.add(topPanel, BorderLayout.NORTH);
        disp.add(panel);
        disp.setResizable(false);
        disp.setVisible(true);
    }

    public static int getStringWidth(Graphics page, Font f, String s) {
        FontMetrics fm   = page.getFontMetrics(f);
        java.awt.geom.Rectangle2D rect = fm.getStringBounds(s, page);
        return (int)Math.round(rect.getWidth());
    }

    public static int getStringHeight(Graphics page, Font f, String s) {
        FontMetrics fm   = page.getFontMetrics(f);
        java.awt.geom.Rectangle2D rect = fm.getStringBounds(s, page);
        return (int)Math.round(rect.getHeight());
    }

    public static int getStringAscent(Graphics page, Font f, String s) {
        FontMetrics fm   = page.getFontMetrics(f);
        return fm.getAscent();
    }
    //**** DO NOT ALTER ****/

   public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new Driver();

        });
    }

}