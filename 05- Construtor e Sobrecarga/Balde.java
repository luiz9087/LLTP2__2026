package game;

import java.io.Serializable;

import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.math.Rectangle;

public class Balde extends Movel implements Serializable{
    public Balde(Texture image, Sound sound, Rectangle rectangle) {
        super(image, sound, rectangle);
        getRectangle().width = 64;
        getRectangle().height = 64;
    }
    
    
    @Override
    public void moveX(float deltaTime) {        
        super.moveX(deltaTime);
        testaLimites();
    }

    @Override
    public void moveY(float deltaTime) {        
        super.moveY(deltaTime);
        testaLimites();
    }

    
    private void testaLimites(){
        if (getRectangle().x < 0)
			getRectangle().x = 0;
		if (getRectangle().x > 800 - 64)
			getRectangle().x = 800 - 64;
    }

}
