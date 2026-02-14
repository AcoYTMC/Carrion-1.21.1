package net.acoyt.carrion.impl.event.client;

import com.nitron.nitrogen.Nitrogen;
import com.nitron.nitrogen.render.RenderUtils;
import net.acoyt.carrion.impl.entity.CleaverEntity;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderContext;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import org.joml.Vector3f;

import java.util.*;

@SuppressWarnings("DataFlowIssue")
public class CleaverTrailEvent implements WorldRenderEvents.AfterEntities {
    public static final Map<UUID, Deque<Vec3d>> TRAILS = new HashMap<>();

    public void afterEntities(WorldRenderContext context) {
        MinecraftClient client = MinecraftClient.getInstance();
        Vec3d pos = client.player.getPos();
        Box box = new Box(pos.x - 1, pos.y - 1, pos.z - 1, pos.x + 1, pos.y + 1, pos.z + 1);
        box = box.expand(40);

        RenderLayer colorLayer = RenderLayer.getEntitySolid(Identifier.of(Nitrogen.MOD_ID, "textures/render/color.png"));

        for (CleaverEntity entity : client.world.getEntitiesByClass(CleaverEntity.class, box, l -> true)) {
            Deque<Vec3d> trail = TRAILS.computeIfAbsent(entity.getUuid(), id -> new ArrayDeque<>());
            Vector3f color = new Vector3f(210 / 255f, 32 / 255f, 111 / 255f);

            if (entity.isRegionUnloaded()) {
                TRAILS.remove(entity.getUuid());
            }

            RenderUtils.renderEntityTrail(
                    context.matrixStack(),
                    context.consumers().getBuffer(colorLayer),
                    context.camera(),
                    entity,
                    context.tickCounter().getTickDelta(false),
                    trail,
                    200,
                    0.2f,
                    0.001f,
                    25,
                    0,
                    color.x,
                    color.y,
                    color.z,
                    new Vec3d(0.0, 0.0, 0.0)
            );
        }
    }
}
