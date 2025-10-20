package com.raznikk.space_shooter;

import com.badlogic.gdx.Game;

/** {@link com.badlogic.gdx.ApplicationListener} implementation shared by all platforms. */
public class main extends Game {
    @Override
    public void create() {
        setScreen(new FirstScreen());
    }
}