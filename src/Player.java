import java.io.IOException;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Iterator;

import org.jsfml.graphics.FloatRect;
import org.jsfml.graphics.RenderWindow;
import org.jsfml.graphics.Sprite;
import org.jsfml.graphics.Texture;
import org.jsfml.system.Vector2f;
import org.jsfml.window.Keyboard;

public class Player {

	public float x, y;	
	public float speed;
	private Texture pTexture = new Texture();
	private Texture healthTexture = new Texture();
	private Texture healthBgText = new Texture();
	private Sprite pSprite;
	private Sprite healthSprite;
	private Sprite healthBgSprite;
	public FloatRect bounds;
	
	public int health = 50;
	public ArrayList<Bullet> bullets = new ArrayList<Bullet>();
 	
	public Player() {
		x = 400;
		y = 300;
		speed = 10;
		try {
			pTexture.loadFromFile(Paths.get("assets/player.png"));
			pTexture.setSmooth(true);
			
			healthTexture.loadFromFile(Paths.get("assets/health.png"));
			healthBgText.loadFromFile(Paths.get("assets/healthbg.png"));
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		pSprite = new Sprite(pTexture);
		pSprite.setOrigin(Vector2f.div(new Vector2f(pTexture.getSize()), 2));
		pSprite.setScale(new Vector2f(0.5f, 0.5f));
		pSprite.setPosition(400, 300);
		
		healthSprite = new Sprite(healthTexture);
		healthSprite.setOrigin(Vector2f.div(new Vector2f(healthTexture.getSize()), 2));
		
		healthBgSprite = new Sprite(healthBgText);
		healthBgSprite.setOrigin(Vector2f.div(new Vector2f(healthBgText.getSize()), 2));
		
		bounds = pSprite.getGlobalBounds();
	}
	
	public void update() {
		if (Keyboard.isKeyPressed(Keyboard.Key.S)) {
			y += speed;
		}
		if (Keyboard.isKeyPressed(Keyboard.Key.W)) {
			y -= speed;
		}
		if (Keyboard.isKeyPressed(Keyboard.Key.A)) {
			x -= speed;
		}
		if (Keyboard.isKeyPressed(Keyboard.Key.D)) {
			x += speed;
		}
		
		Iterator<Bullet> i = bullets.iterator();
		while(i.hasNext()) {
			Bullet b = i.next();
			b.update();
			if (b.y >= 800) {
				i.remove();
			}
		}
		
		pSprite.setPosition(x, y);
		healthSprite.setPosition(x, y - 85);
		healthSprite.setScale(new Vector2f(0.1f * health, 0.15f));
		healthBgSprite.setPosition(x, y - 85);
		healthBgSprite.setScale(new Vector2f(0.1f * health, 0.2f));
		
		bounds = pSprite.getGlobalBounds();
	}
	
	public void shoot(Keyboard.Key key) {
		if (key == Keyboard.Key.SPACE) {
			bullets.add(new Bullet(x, y));
		}
	}
	
	public void render(RenderWindow window) {
		window.draw(pSprite);
		//window.draw(healthBgSprite);
		window.draw(healthSprite);
		for (Bullet b : bullets) {
			b.render(window);
		}
	}
	
}
