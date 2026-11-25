package defpackage;

import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import androidx.media3.common.util.GlUtil$GlException;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import java.util.concurrent.atomic.AtomicReference;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ch20 implements GLSurfaceView.Renderer {
    public static final String[] i = {"y_tex", "u_tex", "v_tex"};
    public static final FloatBuffer j = j62.H(new float[]{-1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f, -1.0f});
    public final dh20 b;
    public final int[] c = new int[3];
    public final int[] d = new int[3];
    public final int[] e = new int[3];
    public final int[] f = new int[3];
    public final AtomicReference g = new AtomicReference();
    public zez h;

    public ch20(dh20 dh20Var) {
        this.b = dh20Var;
        for (int i2 = 0; i2 < 3; i2++) {
            int[] iArr = this.e;
            this.f[i2] = -1;
            iArr[i2] = -1;
        }
    }

    public final void a() {
        int[] iArr = this.c;
        try {
            GLES20.glGenTextures(3, iArr, 0);
            for (int i2 = 0; i2 < 3; i2++) {
                zez zezVar = this.h;
                GLES20.glUniform1i(GLES20.glGetUniformLocation(zezVar.c, i[i2]), i2);
                GLES20.glActiveTexture(33984 + i2);
                j62.B(3553, iArr[i2]);
            }
            j62.C();
        } catch (GlUtil$GlException e) {
            sm30.u("VideoDecoderGLSV", "Failed to set up the textures", e);
        }
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public final void onDrawFrame(GL10 gl10) {
        if (this.g.getAndSet(null) == null) {
            return;
        }
        rbc.f();
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public final void onSurfaceChanged(GL10 gl10, int i2, int i3) {
        GLES20.glViewport(0, 0, i2, i3);
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public final void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
        int[] iArr = this.d;
        try {
            zez zezVar = new zez("varying vec2 interp_tc_y;\nvarying vec2 interp_tc_u;\nvarying vec2 interp_tc_v;\nattribute vec4 in_pos;\nattribute vec2 in_tc_y;\nattribute vec2 in_tc_u;\nattribute vec2 in_tc_v;\nvoid main() {\n  gl_Position = in_pos;\n  interp_tc_y = in_tc_y;\n  interp_tc_u = in_tc_u;\n  interp_tc_v = in_tc_v;\n}\n", "precision mediump float;\nvarying vec2 interp_tc_y;\nvarying vec2 interp_tc_u;\nvarying vec2 interp_tc_v;\nuniform sampler2D y_tex;\nuniform sampler2D u_tex;\nuniform sampler2D v_tex;\nuniform mat3 mColorConversion;\nvoid main() {\n  vec3 yuv;\n  yuv.x = texture2D(y_tex, interp_tc_y).r - 0.0625;\n  yuv.y = texture2D(u_tex, interp_tc_u).r - 0.5;\n  yuv.z = texture2D(v_tex, interp_tc_v).r - 0.5;\n  gl_FragColor = vec4(mColorConversion * yuv, 1.0);\n}\n");
            this.h = zezVar;
            GLES20.glVertexAttribPointer(zezVar.n("in_pos"), 2, 5126, false, 0, (Buffer) j);
            iArr[0] = this.h.n("in_tc_y");
            iArr[1] = this.h.n("in_tc_u");
            iArr[2] = this.h.n("in_tc_v");
            GLES20.glGetUniformLocation(this.h.c, "mColorConversion");
            j62.C();
            a();
            j62.C();
        } catch (GlUtil$GlException e) {
            sm30.u("VideoDecoderGLSV", "Failed to set up the textures and program", e);
        }
    }
}
