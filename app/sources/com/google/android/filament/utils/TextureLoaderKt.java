package com.google.android.filament.utils;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.google.android.filament.Engine;
import com.google.android.filament.Texture;
import com.google.android.filament.android.TextureHelper;
import defpackage.k530;
import io.ktor.http.LinkHeader;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000<\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a&\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b\u001a\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000bH\u0002\u001a\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002\u001a\u0010\u0010\n\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u0011H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"SKIP_BITMAP_COPY", "", "loadTexture", "Lcom/google/android/filament/Texture;", "engine", "Lcom/google/android/filament/Engine;", "resources", "Landroid/content/res/Resources;", "resourceId", "", LinkHeader.Parameters.Type, "Lcom/google/android/filament/utils/TextureType;", "internalFormat", "Lcom/google/android/filament/Texture$InternalFormat;", "format", "Lcom/google/android/filament/Texture$Format;", "bitmap", "Landroid/graphics/Bitmap;", "Lcom/google/android/filament/Texture$Type;", "filament-utils-android_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class TextureLoaderKt {
    public static final boolean SKIP_BITMAP_COPY = true;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TextureType.values().length];
            try {
                iArr[TextureType.COLOR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TextureType.NORMAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TextureType.DATA.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private static final Texture.Format format(Bitmap bitmap) {
        String strName = bitmap.getConfig().name();
        switch (strName.hashCode()) {
            case -189895305:
                if (strName.equals("ALPHA_8")) {
                    return Texture.Format.ALPHA;
                }
                break;
            case 223337875:
                if (strName.equals("ARGB_8888")) {
                    return Texture.Format.RGBA;
                }
                break;
            case 1717230432:
                if (strName.equals("RGBA_F16")) {
                    return Texture.Format.RGBA;
                }
                break;
            case 1857362722:
                if (strName.equals("RGB_565")) {
                    return Texture.Format.RGB;
                }
                break;
        }
        k530.l("Unknown bitmap configuration");
        return null;
    }

    private static final Texture.InternalFormat internalFormat(TextureType textureType) {
        int i = WhenMappings.$EnumSwitchMapping$0[textureType.ordinal()];
        if (i == 1) {
            return Texture.InternalFormat.SRGB8_A8;
        }
        if (i == 2) {
            return Texture.InternalFormat.RGBA8;
        }
        if (i == 3) {
            return Texture.InternalFormat.RGBA8;
        }
        k530.a();
        return null;
    }

    public static final Texture loadTexture(Engine engine, Resources resources, int i, TextureType textureType) {
        engine.getClass();
        resources.getClass();
        textureType.getClass();
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inPremultiplied = textureType == TextureType.COLOR;
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(resources, i, options);
        Texture textureBuild = new Texture.Builder().width(bitmapDecodeResource.getWidth()).height(bitmapDecodeResource.getHeight()).sampler(Texture.Sampler.SAMPLER_2D).format(internalFormat(textureType)).levels(255).build(engine);
        textureBuild.getClass();
        TextureHelper.setBitmap(engine, textureBuild, 0, bitmapDecodeResource);
        textureBuild.generateMipmaps(engine);
        return textureBuild;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private static final Texture.Type type(Bitmap bitmap) {
        String strName = bitmap.getConfig().name();
        switch (strName.hashCode()) {
            case -189895305:
                if (strName.equals("ALPHA_8")) {
                    return Texture.Type.USHORT;
                }
                break;
            case 223337875:
                if (strName.equals("ARGB_8888")) {
                    return Texture.Type.UBYTE;
                }
                break;
            case 1717230432:
                if (strName.equals("RGBA_F16")) {
                    return Texture.Type.HALF;
                }
                break;
            case 1857362722:
                if (strName.equals("RGB_565")) {
                    return Texture.Type.USHORT_565;
                }
                break;
        }
        k530.l("Unsupported bitmap configuration");
        return null;
    }
}
