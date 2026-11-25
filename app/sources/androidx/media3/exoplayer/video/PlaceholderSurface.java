package androidx.media3.exoplayer.video;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import androidx.media3.common.util.GlUtil$GlException;
import defpackage.j62;
import defpackage.sm30;
import defpackage.tdq;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class PlaceholderSurface extends Surface {
    public static int e;
    public static boolean f;
    public final boolean b;
    public final tdq c;
    public boolean d;

    public PlaceholderSurface(tdq tdqVar, SurfaceTexture surfaceTexture, boolean z) {
        super(surfaceTexture);
        this.c = tdqVar;
        this.b = z;
    }

    public static synchronized boolean a() {
        int i;
        try {
            if (!f) {
                try {
                    if (j62.P("EGL_EXT_protected_content")) {
                        i = j62.P("EGL_KHR_surfaceless_context") ? 1 : 2;
                    } else {
                        i = 0;
                    }
                } catch (GlUtil$GlException e2) {
                    sm30.t("PlaceholderSurface", "Failed to determine secure mode due to GL error: " + e2.getMessage());
                }
                e = i;
                f = true;
            }
        } catch (Throwable th) {
            throw th;
        }
        return e != 0;
    }

    @Override // android.view.Surface
    public final void release() {
        super.release();
        synchronized (this.c) {
            try {
                if (!this.d) {
                    tdq tdqVar = this.c;
                    tdqVar.c.getClass();
                    tdqVar.c.sendEmptyMessage(2);
                    this.d = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
