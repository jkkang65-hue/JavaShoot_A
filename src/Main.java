import java.util.ArrayList;
import java.util.Random;

import org.jsfml.graphics.Color;
import org.jsfml.graphics.RenderWindow;
import org.jsfml.window.VideoMode;
import org.jsfml.window.event.Event;
import org.jsfml.window.event.KeyEvent;

public class Main {
	
	public static final int WIDTH = 800;
	public static final int HEIGHT = 600;
	
	Random random = new Random();
	Player player = new Player();
	ArrayList<Enemy> enemy = new ArrayList<Enemy>();
	boolean flag = false;
	
	public Main() {
		RenderWindow window = new RenderWindow();
		window.create(new VideoMode(800, 600), "To Be Finished: The Game");
		window.setFramerateLimit(30);
		
		while (window.isOpen()) {
			window.clear(Color.BLACK);
			
			if (enemy.size() <= 3) {
				float rX = random.nextFloat() * ((HEIGHT - 100) - 0) + 0;
				enemy.add(new Enemy(900, rX));
			}
			
			player.update();
			player.render(window);
			
			for (Enemy e : enemy) {
				e.update();
				e.render(window);
			}
			
			for(int i = 0; i < player.bullets.size(); i++) {
				for (int x = 0; x < enemy.size(); x++) {
					if (player.bullets.get(i).bounds.intersection(enemy.get(x).bounds) != null) {
						enemy.remove(x);
						flag = true;
					}
				}
				if (flag) {
					player.bullets.remove(i);
					flag = false;
				}
			}
			
			for (int i = 0; i < enemy.size(); i++) {
				if (player.bounds.intersection(enemy.get(i).bounds) != null) {
					if (player.health > 0) {
						player.health -= 10;
						enemy.remove(i);
					}
						
				}
			}
			
			window.display();
			
			for (Event event : window.pollEvents()) {
				switch (event.type) {
				case CLOSED:
					window.close();
					break;
				case KEY_PRESSED:
					KeyEvent keyEvent = event.asKeyEvent();
					player.shoot(keyEvent.key);
				}
			}
		}
	}
	
	public static void main(String[] args) {
		Main main = new Main();
	}
	
}
