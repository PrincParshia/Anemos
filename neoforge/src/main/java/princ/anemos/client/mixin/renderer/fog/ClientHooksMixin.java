package princ.anemos.client.mixin.renderer.fog;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.Camera;
import net.minecraft.world.level.material.FogType;
import net.neoforged.neoforge.client.ClientHooks;
import org.joml.Vector4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import static princ.anemos.client.Constants.fog;

@Mixin(ClientHooks.class)
public class ClientHooksMixin {

    @WrapOperation(
            method = "getFogColor",
            at = @At(
                    value = "INVOKE",
                    target = "Lorg/joml/Vector4f;set(FFFF)Lorg/joml/Vector4f;"
            )
    )
    private static Vector4f modifyFogAlpha(Vector4f dest, float x, float y, float z, float w, Operation<Vector4f> set, Camera camera) {
        FogType fogType = camera.getFogType();
        boolean lava = fogType.equals(FogType.LAVA) && !fog().lava;
        boolean water = fogType.equals(FogType.WATER) && !fog().water;
        boolean powderSnow = fogType.equals(FogType.POWDER_SNOW) && !fog().powderSnow;
        boolean atmospheric = fogType.equals(FogType.ATMOSPHERIC) && !fog().atmospheric;
        if (lava || water || powderSnow || atmospheric) w = 0.0F;
        return set.call(dest, x, y, z, w);
    }
}
