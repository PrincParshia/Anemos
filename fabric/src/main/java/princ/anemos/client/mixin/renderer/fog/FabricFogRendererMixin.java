package princ.anemos.client.mixin.renderer.fog;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.renderer.fog.FogRenderer;
import net.minecraft.world.level.material.FogType;
import org.joml.Vector4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import static princ.anemos.client.Constants.fog;

@Mixin(FogRenderer.class)
public class FabricFogRendererMixin {

    @WrapOperation(
            method = "computeFogColor",
            at = @At(
                    value = "INVOKE",
                    target = "Lorg/joml/Vector4f;set(FFFF)Lorg/joml/Vector4f;"
            )
    )
    Vector4f modifyFogAlpha(Vector4f dest, float x, float y, float z, float w, Operation<Vector4f> set, @Local(name = "fogType") FogType fogType) {
        boolean lava = fogType.equals(FogType.LAVA) && !fog().lava;
        boolean water = fogType.equals(FogType.WATER) && !fog().water;
        boolean powderSnow = fogType.equals(FogType.POWDER_SNOW) && !fog().powderSnow;
        boolean atmospheric = fogType.equals(FogType.ATMOSPHERIC) && !fog().atmospheric;
        if (lava || water || powderSnow || atmospheric) w = 0.0F;
        return set.call(dest, x, y, z, w);
    }
}
