
import java.io.IOException;
import java.nio.file.Paths;

import org.jsfml.graphics.FloatRect;
import org.jsfml.graphics.RenderWindow;
import org.jsfml.graphics.Sprite;
import org.jsfml.graphics.Texture;
import org.jsfml.system.Vector2f;

public class Enemy {

	public float x, y;
	public float speed;
	private Texture eTexture = new Texture();
	private Sprite eSprite;
	private Texture healthTexture = new Texture();
	private Texture healthBgText = new Texture();
	private Sprite healthSprite;
	private Sprite healthBgSprite;
	public FloatRect bounds;
	public boolean isVisible = true;
	public int health = 50;
	
	public Enemy(float x, float y) {
		this.x = x;
		this.y = y;
		speed = 5;
		
		try {
			eTexture.loadFromFile(Paths.get("assets/enemy.png"));
			healthTexture.loadFromFile(Paths.get("assets/health.png"));
			healthBgText.loadFromFile(Paths.get("assets/healthbg.png"));
		} catch (IOException e) {
			e.printStackTrace();
		}
		
		eSprite = new Sprite(eTexture);
		eSprite.setOrigin(Vector2f.div(new Vector2f(eTexture.getSize()), 2));
		
		healthSprite = new Sprite(healthTexture);
		healthSprite.setOrigin(Vector2f.div(new Vector2f(healthTexture.getSize()), 2));
		
		healthBgSprite = new Sprite(healthBgText);
		healthBgSprite.setOrigin(Vector2f.div(new Vector2f(healthBgText.getSize()), 2));
		
		bounds = eSprite.getGlobalBounds();
	}
	
	public void update() {
		x -= speed;
		eSprite.setPosition(x, y);
		healthSprite.setPosition(x, y - 85);
		healthSprite.setScale(new Vector2f(0.1f * health, 0.15f));
		healthBgSprite.setPosition(x, y - 85);
		healthBgSprite.setScale(new Vector2f(0.1f * health, 0.2f));
		bounds = eSprite.getGlobalBounds();
	}
	
	public void render(RenderWindow window) {
		window.draw(eSprite);
		window.draw(healthBgSprite);
		window.draw(healthSprite);
	}
	
}
