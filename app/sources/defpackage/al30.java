package defpackage;

import android.graphics.Rect;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class al30 {
    public final String a;
    public final boolean b;
    public final boolean c;
    public final Rect d;

    public al30(String str, boolean z, boolean z2, Rect rect) {
        this.a = str;
        this.b = z;
        this.c = z2;
        this.d = rect;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof al30)) {
            return false;
        }
        al30 al30Var = (al30) obj;
        return this.a.equals(al30Var.a) && this.b == al30Var.b && this.c == al30Var.c && this.d.equals(al30Var.d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        boolean z = this.b;
        ?? r2 = z;
        if (z) {
            r2 = 1;
        }
        int i = (iHashCode + r2) * 31;
        boolean z2 = this.c;
        return this.d.hashCode() + ((i + (z2 ? 1 : z2)) * 31);
    }

    public final String toString() {
        StringBuilder sbR = sh5.r(this.b, "ViewRenderingDetails(className=", this.a, ", isSprigWebView=", ", redacted=");
        sbR.append(this.c);
        sbR.append(", frame=");
        sbR.append(this.d);
        sbR.append(")");
        return sbR.toString();
    }
}
