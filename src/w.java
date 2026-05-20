import java.util.*;

class CollisionTracker {
    private static boolean hit = false;
    static int total = 0;
    static void begin()  { hit = false; }
    static void mark()   { hit = true;  }
    static void commit() { if (hit) total++; }
}

class MoveTowardsBehaviour implements IBehaviour {
    private IGameObject self;
    private final double ux, uy, step;

    MoveTowardsBehaviour(double ux, double uy, double step) {
        this.ux = ux;
        this.uy = uy;
        this.step = step;
    }

    @Override public IGameObject gameObject() { return self; }
    @Override public void gameObject(IGameObject go) { this.self = go; }
    @Override public void onInit() {}
    @Override public void onEnabled() {}
    @Override public void onDisabled() {}
    @Override public void onDestroy() {}

    @Override
    public void onUpdate(double dT, IInputEvent ie) {
        self.transform().move(new Ponto(ux * step, uy * step), 0);
    }

    @Override public void onCollision(java.util.List<IGameObject> go) { }
}

class DummyInput implements IInputEvent {
    @Override public boolean isKeyPressed(String k)   { return false; }
    @Override public boolean isKeyReleased(String k)  { return false; }
}

public class w {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        double xA = sc.nextDouble();
        double yA = sc.nextDouble();
        double ang = sc.nextDouble();
        double distAB = sc.nextDouble();
        double rA = sc.nextDouble();
        double rB = sc.nextDouble();
        double step = sc.nextDouble();
        int n = (int) Math.round(sc.nextDouble());
        sc.close();

        double rad = Math.toRadians(ang);
        double dirX = -Math.sin(rad);
        double dirY =  Math.cos(rad);

        Ponto pA0 = new Ponto(xA, yA);
        Ponto pB0 = new Ponto(xA + distAB * dirX, yA + distAB * dirY);

        double ux = dirX, uy = dirY, vx = -ux, vy = -uy;

        Transform tA = new Transform(pA0, 0, 0, 1);
        Transform tB = new Transform(pB0, 0, 0, 1);

        GameObject gA = new GameObject("A", tA, new CircleCollider(tA, new Ponto(0, 0), rA));
        GameObject gB = new GameObject("B", tB, new CircleCollider(tB, new Ponto(0, 0), rB));

        gA.setBehaviour(new MoveTowardsBehaviour(ux, uy, step));
        gB.setBehaviour(new MoveTowardsBehaviour(vx, vy, step));

        GameEngine engine = new GameEngine();
        engine.addEnabled(gA, new double[]{0, 0, 0, 0, 0});
        engine.addEnabled(gB, new double[]{0, 0, 0, 0, 0});

        DummyInput input = new DummyInput();

        for (int i = 0; i < n; i++) {
            CollisionTracker.begin();
            engine.run(1, input);

            double dx = tA.position().getX() - tB.position().getX();
            double dy = tA.position().getY() - tB.position().getY();
            double dist = Math.hypot(dx, dy);
            if (dist <= rA + rB + 1e-9) CollisionTracker.mark();

            CollisionTracker.commit();
        }
        System.out.println(CollisionTracker.total);
    }
}
