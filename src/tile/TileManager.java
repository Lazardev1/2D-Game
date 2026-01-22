package tile;

import main.GamePanel;

import java.awt.*;

public class TileManager {

    GamePanel gp;

    public Tile[] tile;
    public int [][] mapTileNum;

    public TileManager(GamePanel gp) {

        this.gp = gp;

        tile = new Tile[10];

        mapTileNum = new int[gp.maxScreenCol][gp.maxScreenRow];

        getTileImage();
        loadMap();
    }

    public void getTileImage() {

        tile[0] = new Tile();

        tile[1] = new Tile();
        tile[1].collision = true;

        tile[2] = new Tile();
        tile[2].collision = true;
    }

    public void loadMap() {

        int mapData[][] = {
                {1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1},
                {1,0,0,0,0,0,0,0,0,0,0,0,0,0,0,1},
                {1,0,0,0,0,0,0,0,0,0,0,0,0,0,0,1},
                {1,0,0,0,0,0,0,0,0,0,0,0,0,0,0,1},
                {1,0,0,0,1,1,1,0,0,0,0,0,0,0,0,1},
                {1,0,0,0,1,2,1,0,0,0,0,0,0,0,0,1},
                {1,0,0,0,1,0,1,0,0,0,0,0,0,0,0,1},
                {1,0,0,0,1,0,1,0,0,0,0,0,0,0,0,1},
                {1,0,0,0,0,0,0,0,0,0,0,0,0,0,0,1},
                {1,0,0,0,0,0,0,0,0,0,0,0,0,0,0,1},
                {1,0,0,0,0,0,0,0,0,0,0,0,0,0,0,1},
                {1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1}
        };

        for (int row = 0; row < gp.maxScreenRow; row++) {
            for (int col = 0; col < gp.maxScreenCol; col++) {
                mapTileNum[col][row] = mapData[row][col];
            }
        }
    }

    public void draw(Graphics2D g2) {

        int col = 0;
        int row = 0;
        int x = 0;
        int y = 0;

        while (col < gp.maxScreenCol && row < gp.maxScreenRow) {

            int tileNum = mapTileNum[col][row];

            if (tileNum == 0) { g2.setColor(new Color(0, 150, 0)); }
            if (tileNum == 1) { g2.setColor(Color.gray); }
            if (tileNum == 2) { g2.setColor(Color.blue); }

            g2.fillRect(x, y, gp.tileSize, gp.tileSize);

            col++;
            x += gp.tileSize;

            if (col == gp.maxScreenCol) {
                col = 0;
                x = 0;
                row++;
                y += gp.tileSize;
            }
        }
    }
}
