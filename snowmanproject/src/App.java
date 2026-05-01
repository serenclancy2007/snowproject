import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;

import java.awt.Color;
import java.awt.GridLayout;

/*
one class per file 
clean / elegant 
*/

//inheritance 
//look at chess example on the slides 



public class App extends JFrame {
    private static final int WIDTH = 5;
    private static final int HEIGHT = 4;
    private ImageIcon headBlue;
    private ImageIcon headRed;
    private ImageIcon headYellow;
    private ImageIcon hole;
    private ImageIcon snowballLarge;
    private ImageIcon snowballSmall;
    private ImageIcon snowmanBlue;
    private ImageIcon snowmanRed;
    private ImageIcon snowmanStack;
    private ImageIcon snowmanYellow;
    private ImageIcon tree;
    private int [][] model;
    private static final int GRID_EMPTY = 0;
    private static final int GRID_SNOWBALLSMALL = 1;
    private static final int GRID_SNOWBALLLARGE = 2;
    private static final int GRID_HEADBLUE = 3;
    private static final int GRID_HEADRED = 4;
    private static final int GRID_HEADYELLOW = 5;
    private static final int GRID_HOLE = 6;
    private static final int GRID_TREE =7;
    private static final int GRID_SNOWMANBLUE = 8;
    private static final int GRID_SNOWMANRED = 9;
    private static final int GRID_SNOWMANSTACK = 10;
    private static final int GRID_SNOWMANYELLOW = 11;
    private int selected = -1;
    


public App (){
    setTitle("Snow problem");
    setSize(600,600);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    setLayout(new GridLayout(HEIGHT , WIDTH));
    loadImages();
    setUpModel();
    setUpGrid();
    setVisible(true);
}

private void setUpModel(){
    model = new int [HEIGHT] [WIDTH];

    //create level 1 
    model [0][1] = GRID_SNOWBALLSMALL;
    model [3][0] = GRID_HEADBLUE;
    model [3][4] = GRID_SNOWBALLLARGE;

}

private void loadImages(){
    headBlue = new ImageIcon("resources/head_blue.png");
    headRed = new ImageIcon("resources/head_red.png");
    headYellow = new ImageIcon("resources/head_yellow.png");
    hole = new ImageIcon("resources/hole.png");
    snowballLarge = new ImageIcon("resources/snowball_large.png");
    snowballSmall = new ImageIcon("resources/snowball_small.png");
    snowmanBlue = new ImageIcon("resources/snowman_blue.png");
    snowmanRed = new ImageIcon("resources/snowman_red.png");
    snowmanStack = new ImageIcon("resources/snowman_stack.png");
    snowmanYellow = new ImageIcon("resources/snowman_yellow.png");
    tree = new ImageIcon("resources/tree.png");
}

private void setUpGrid(){
    for(int row =0; row<HEIGHT; row++){
        for(int col =0; col<WIDTH; col++){
            JButton button = new JButton();
            String label = getLabel(model[row][col]);
            button.setText(label);
            final int rowF = row;
            final int colF = col;
            final int iconF = model [row][col];
            button.addActionListener(e -> {
                System.out.println("click");
                if(iconF != GRID_EMPTY){

                    int clicked = (rowF * WIDTH) + colF;
                        if( clicked == selected){
                            selected = -1;
                            JButton b = (JButton) e.getSource();
                            b.setBorder(BorderFactory.createLineBorder (Color.cyan));
                        }
                        else if (selected == -1){
                            selected = clicked;
                            JButton b = (JButton) e.getSource();
                            b.setBorder(BorderFactory.createLineBorder (Color.green));
                            }
                }
            });
            button.setOpaque(true);
            button.setBorder(BorderFactory.createLineBorder (Color.cyan));
            add(button);
            
        }
    }
}

private String getLabel(int icon){
    //case statement
    switch(icon){
        case (GRID_EMPTY) : return "";
        case (GRID_SNOWBALLSMALL): return "smallSnowball";
        case (GRID_SNOWBALLLARGE) : return "snowballLarge";
        case (GRID_HEADBLUE) : return "headBlue";
        case (GRID_HEADRED) : return "headRed";
        case (GRID_HEADYELLOW) : return "headYellow";
        case (GRID_HOLE) : return "Hole";
        case (GRID_TREE) : return "Tree";
        case (GRID_SNOWMANBLUE) : return "snowmanBlue";
        case (GRID_SNOWMANRED) : return "snowmanRed";
        case (GRID_SNOWMANSTACK) : return "snwomanStack";
        case (GRID_SNOWMANYELLOW) : return "snowmanYellow";
        default : return "";
    }
}

    public static void main(String[] args) throws Exception {
        new App();
    }
}
