package dbcspace;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraftforge.client.IRenderHandler;
import org.lwjgl.opengl.GL11;
import org.lwjgl.util.glu.Sphere;

import java.util.Random;

/** Ceu do espaco: estrelas + Terra, Namek e Vegeta. Sem texturas (esferas coloridas). */
@SideOnly(Side.CLIENT)
public class SpaceSky extends IRenderHandler {
    public static final SpaceSky INSTANCE = new SpaceSky();
    public static final IRenderHandler EMPTY = new IRenderHandler() {
        @Override
        public void render(float pt, WorldClient w, Minecraft mc) {}
    };
    private static final float[][] STARS = new float[1500][3];

    static {
        Random r = new Random(1234);
        for (float[] s : STARS) {
            double a = r.nextDouble() * Math.PI * 2;
            double y = r.nextDouble() * 2 - 1;
            double k = Math.sqrt(1 - y * y);
            s[0] = (float) (Math.cos(a) * k * 95);
            s[1] = (float) (y * 95);
            s[2] = (float) (Math.sin(a) * k * 95);
        }
    }

    @Override
    public void render(float pt, WorldClient w, Minecraft mc) {
        GL11.glDisable(GL11.GL_TEXTURE_2D);
        GL11.glDisable(GL11.GL_LIGHTING);
        GL11.glDisable(GL11.GL_FOG);
        GL11.glDisable(GL11.GL_ALPHA_TEST);
        GL11.glDepthMask(false);
        GL11.glColor3f(1f, 1f, 1f);
        GL11.glPointSize(2f);
        GL11.glBegin(GL11.GL_POINTS);
        for (float[] s : STARS) {
            GL11.glVertex3f(s[0], s[1], s[2]);
        }
        GL11.glEnd();

        for (Planet p : Planet.values()) {
            GL11.glPushMatrix();
            GL11.glTranslated(p.dx * 80, p.dy * 80, p.dz * 80);
            GL11.glColor3ub((byte) p.r, (byte) p.g, (byte) p.b);
            new Sphere().draw(p.radius, 28, 28);
            GL11.glPopMatrix();
        }

        GL11.glDepthMask(true);
        GL11.glEnable(GL11.GL_ALPHA_TEST);
        GL11.glEnable(GL11.GL_FOG);
        GL11.glEnable(GL11.GL_TEXTURE_2D);
    }
}
