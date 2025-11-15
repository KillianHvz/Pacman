package fr.univartois.butinfo.r304.pacman.model.animated;

public class GhostVulnerableState extends AbstractGhostState {
    private long startTime;
    private static final long VULNERABLE_DURATION = 7000;

    @Override
    public void onEnter(Fantomes ghost) {
        ghost.setSprite(ghost.game.getSpriteStore().getSprite("ghosts/afraid/1"));
        ghost.setBaseSpeed(150.0);
        startTime = System.currentTimeMillis();
    }

    @Override
    public void onCollideWithPacman(Fantomes ghost, Pacman pacman) {
        // Pacman mange le fantôme → +200 points
        pacman.getScore().set(pacman.getScore().get() + 200);

        // Le fantôme disparaît
        ghost.game.removeAnimated(ghost);
    }

    @Override
    public void onLeave(Fantomes ghost) {
        if (System.currentTimeMillis() - startTime > VULNERABLE_DURATION) {
           ghost.setState(new GhostBecomingInvulnerable());
        }
        ghost.setBaseSpeed(200.0);
    }
}
