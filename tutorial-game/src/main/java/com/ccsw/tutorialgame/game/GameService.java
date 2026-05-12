package com.ccsw.tutorialgame.game;

import com.ccsw.tutorialgame.game.model.Game;
import com.ccsw.tutorialgame.game.model.GameDto;

import java.util.List;

public interface GameService {

    Game get(Long id);

    List<Game> find(String title, Long idCategory);

    void save(Long id, GameDto gameDto);
}
