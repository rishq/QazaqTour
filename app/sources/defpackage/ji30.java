package defpackage;

import android.graphics.Point;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class ji30 {
    public final Point a;
    public final Point b;

    public ji30(Point point, Point point2) {
        this.a = point;
        this.b = point2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ji30)) {
            return false;
        }
        ji30 ji30Var = (ji30) obj;
        return this.a.equals(ji30Var.a) && this.b.equals(ji30Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "SwipeData(start=" + this.a + ", end=" + this.b + ")";
    }
}
