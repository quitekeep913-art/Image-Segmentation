/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package imagesegmentationgui;

import java.awt.Color;
import java.awt.Graphics;
import javax.swing.JFrame;
import javax.swing.JPanel;

/**
 *
 * @author User
 */
public class ImageSegmentationGUI extends JPanel{
static int R = 6;
    static int C = 6;
    static int[][] image = {
        {10, 10, 12, 80, 82, 85},
        {11, 10, 13, 81, 83, 84},
        {10, 12, 11, 82, 80, 83},
        {90, 92, 91, 15, 14, 13},
        {89, 90, 93, 16, 15, 14},
        {91, 92, 94, 17, 16, 15}
    };
    static int[][] visited = new int[R][C];
    static int[][] segment = new int[R][C];
    static int threshold = 5;
    static int segmentID = 1;
    static int PIXEL_SIZE = 80;
    static int[] dx = {-1, 1, 0, 0};
    static int[] dy = {0, 0, -1, 1};
public static void DFS(int x, int y) {
        visited[x][y] = 1;
        segment[x][y] = segmentID;

        for (int i = 0; i < 4; i++) {
            int nx = x + dx[i];
            int ny = y + dy[i];

            if (nx >= 0 && ny >= 0 && nx < R && ny < C) {
                if (visited[nx][ny] == 0 && Math.abs(image[nx][ny] - image[x][y]) <= threshold) {
                    DFS(nx, ny);
                }
            }
        }
    }
public void paintComponent(Graphics g) {
        super.paintComponent(g);
        Color[] colors = {Color.RED, Color.GREEN, Color.BLUE, Color.YELLOW, Color.MAGENTA, Color.CYAN};

        for (int i = 0; i < R; i++) {
            for (int j = 0; j < C; j++) {
                int id = segment[i][j] - 1;
                g.setColor(colors[id % colors.length]);
                g.fillRect(j * PIXEL_SIZE, i * PIXEL_SIZE, PIXEL_SIZE - 2, PIXEL_SIZE - 2);
            }
        }
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        for (int i = 0; i < R; i++) {
            for (int j = 0; j < C; j++) {
                if (visited[i][j] == 0) {
                    DFS(i, j);
                    segmentID++;
                }
            }
        }

        // GUI Window
        JFrame frame = new JFrame("Graph Traversal Image Segmentation");
        ImageSegmentationGUI panel = new ImageSegmentationGUI();
        frame.add(panel);
        frame.setSize(C * PIXEL_SIZE + 20, R * PIXEL_SIZE + 40);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
        // TODO code application logic here
    

