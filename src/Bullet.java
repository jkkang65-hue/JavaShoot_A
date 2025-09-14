import java.io.IOException;
import java.nio.file.Paths;

import org.jsfml.graphics.FloatRect;
import org.jsfml.graphics.RenderWindow;
import org.jsfml.graphics.Sprite;
import org.jsfml.graphics.Texture;
import org.jsfml.system.Vector2f;

public class Bullet {

	public float x, y;
	public float speed;
	private Texture bTexture = new Texture();
	private Sprite bSprite;
	public FloatRect bounds;
	
	public Bullet(float x, float y) {
		this.x = x + 10;
		this.y = y + 10;
		speed = 15;
		
		try {
			bTexture.loadFromFile(Paths.get("assets/bullet.png"));
			bTexture.setSmooth(true);
		} catch(IOException e) {
			e.printStackTrace();
		}
		
		bSprite = new Sprite(bTexture);
		bSprite.setOrigin(Vector2f.div(new Vector2f(bTexture.getSize()), 2));
		bSprite.setPosition(x, y);
		bounds = bSprite.getGlobalBounds();
	}
	
	public void update() {
		x += speed;
		bSprite.setPosition(x + 30, y - 30);
		bSprite.setScale(0.5f, 0.5f);
		bounds = new FloatRect(x, y, bTexture.getSize().x, bTexture.getSize().y);
	}
	
	public void render(RenderWindow window) {
		window.draw(bSprite);
	}
	
}
