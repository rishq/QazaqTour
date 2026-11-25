package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class uat implements bqd {
    public final int a;
    public final grd b;
    public final frd c;

    public uat(int i, grd grdVar, frd frdVar) {
        this.a = i;
        this.b = grdVar;
        this.c = frdVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uat)) {
            return false;
        }
        uat uatVar = (uat) obj;
        return this.a == uatVar.a && Intrinsics.f(this.b, uatVar.b) && this.c.equals(uatVar.c);
    }

    public final int hashCode() {
        return this.c.a.hashCode() + d6e.a(0, d6e.a(0, ((this.a * 31) + this.b.b) * 31, 31), 31);
    }

    public final String toString() {
        return "ResourceFont(resId=" + this.a + ", weight=" + this.b + ", style=Normal, loadingStrategy=Blocking)";
    }
}
