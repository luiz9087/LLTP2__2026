package game;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.math.Rectangle;

import java.io.Serializable;

import com.badlogic.gdx.audio.Sound;

public class Gota extends Movel implements Serializable{

    public Gota(Texture image, Sound sound, Rectangle rectangle) {
        super(image, sound, rectangle);
        getRectangle().width = 64;
        getRectangle().height = 64;
    }
        
    @Override
    public void moveX(float deltaTime) {        
        super.moveX(deltaTime);
    }

    @Override
    public void moveY(float deltaTime) {        
        super.moveY(deltaTime);
    }

    public boolean saiuDaTela() {
        return getRectangle().y + 64 < 0;
    }
    
    

}
