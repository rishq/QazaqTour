package defpackage;

import android.graphics.Bitmap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class st1 implements yt1 {
    public final Bitmap a;
    public final oph b;

    public st1(Bitmap bitmap, oph ophVar) {
        this.a = bitmap;
        this.b = ophVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof st1)) {
            return false;
        }
        st1 st1Var = (st1) obj;
        return this.a.equals(st1Var.a) && this.b == st1Var.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "OverlayLogoCaptured(overlay=" + this.a + ", orientation=" + this.b + ")";
    }
}
