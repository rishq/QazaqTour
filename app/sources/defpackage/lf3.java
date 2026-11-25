package defpackage;

import android.graphics.RenderEffect;
import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class lf3 extends df1 {
    public final float d;
    public final float e;
    public final int f;

    public lf3(int i, float f, float f2) {
        super((byte) 5);
        this.d = f;
        this.e = f2;
        this.f = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lf3)) {
            return false;
        }
        lf3 lf3Var = (lf3) obj;
        return this.d == lf3Var.d && this.e == lf3Var.e && this.f == lf3Var.f;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f) + h18.b(Float.hashCode(this.d) * 31, this.e, 31);
    }

    @Override // defpackage.df1
    public final RenderEffect i0() {
        return t41.a(this.f, this.d, this.e);
    }

    @Override // defpackage.df1
    public final String toString() {
        return "BlurEffect(renderEffect=null, radiusX=" + this.d + ", radiusY=" + this.e + ", edgeTreatment=" + ((Object) wsy.f(this.f)) + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
