package defpackage;

import android.opengl.EGLSurface;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class gu2 {
    public final EGLSurface a;
    public final int b;
    public final int c;

    public gu2(EGLSurface eGLSurface, int i, int i2) {
        if (eGLSurface == null) {
            k530.j("Null eglSurface");
            throw null;
        }
        this.a = eGLSurface;
        this.b = i;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof gu2) {
            gu2 gu2Var = (gu2) obj;
            if (this.a.equals(gu2Var.a) && this.b == gu2Var.b && this.c == gu2Var.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.c ^ ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b) * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OutputSurface{eglSurface=");
        sb.append(this.a);
        sb.append(", width=");
        sb.append(this.b);
        sb.append(", height=");
        return d6e.q(sb, "}", this.c);
    }
}
