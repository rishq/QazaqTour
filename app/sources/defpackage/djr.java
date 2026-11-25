package defpackage;

import android.opengl.GLES20;
import androidx.media3.common.util.GlUtil$GlException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class djr {
    public static final float[] i = {1.0f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, 1.0f, 1.0f};
    public static final float[] j = {1.0f, 0.0f, 0.0f, 0.0f, -0.5f, 0.0f, 0.0f, 0.5f, 1.0f};
    public static final float[] k = {0.5f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, 1.0f, 1.0f};
    public int a;
    public cjr b;
    public zez c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;

    public static boolean b(zir zirVar) {
        xir xirVar = zirVar.a;
        xir xirVar2 = zirVar.b;
        bq8[] bq8VarArr = xirVar.a;
        if (bq8VarArr.length == 1 && bq8VarArr[0].a == 0) {
            bq8[] bq8VarArr2 = xirVar2.a;
            if (bq8VarArr2.length == 1 && bq8VarArr2[0].a == 0) {
                return true;
            }
        }
        return false;
    }

    public final void a() {
        try {
            zez zezVar = new zez("uniform mat4 uMvpMatrix;\nuniform mat3 uTexMatrix;\nattribute vec4 aPosition;\nattribute vec2 aTexCoords;\nvarying vec2 vTexCoords;\n// Standard transformation.\nvoid main() {\n  gl_Position = uMvpMatrix * aPosition;\n  vTexCoords = (uTexMatrix * vec3(aTexCoords, 1)).xy;\n}\n", "// This is required since the texture data is GL_TEXTURE_EXTERNAL_OES.\n#extension GL_OES_EGL_image_external : require\nprecision mediump float;\n// Standard texture rendering shader.\nuniform samplerExternalOES uTexture;\nvarying vec2 vTexCoords;\nvoid main() {\n  gl_FragColor = texture2D(uTexture, vTexCoords);\n}\n");
            this.c = zezVar;
            this.d = GLES20.glGetUniformLocation(zezVar.c, "uMvpMatrix");
            this.e = GLES20.glGetUniformLocation(this.c.c, "uTexMatrix");
            this.f = this.c.n("aPosition");
            this.g = this.c.n("aTexCoords");
            this.h = GLES20.glGetUniformLocation(this.c.c, "uTexture");
        } catch (GlUtil$GlException e) {
            sm30.u("ProjectionRenderer", "Failed to initialize the program", e);
        }
    }
}
