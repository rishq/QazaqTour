package defpackage;

import android.content.Context;
import android.opengl.GLSurfaceView;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class dh20 extends GLSurfaceView implements fh20 {
    public static final /* synthetic */ int c = 0;
    public final ch20 b;

    public dh20(Context context) {
        super(context, null);
        ch20 ch20Var = new ch20(this);
        this.b = ch20Var;
        setPreserveEGLContextOnPause(true);
        setEGLContextClientVersion(2);
        setRenderer(ch20Var);
        setRenderMode(0);
    }

    public void setOutputBuffer(eh20 eh20Var) {
        ch20 ch20Var = this.b;
        if (ch20Var.g.getAndSet(eh20Var) == null) {
            ch20Var.b.requestRender();
        } else {
            rbc.f();
        }
    }

    @Deprecated
    public fh20 getVideoDecoderOutputBufferRenderer() {
        return this;
    }
}
