package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ax1 {
    public final ycd a;
    public final ycd b;
    public final ycd c;

    public ax1(cy1 cy1Var, a9 a9Var, m4w m4wVar) {
        cy1Var.getClass();
        a9Var.getClass();
        m4wVar.getClass();
        this.a = cy1Var;
        this.b = a9Var;
        this.c = m4wVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ax1)) {
            return false;
        }
        ax1 ax1Var = (ax1) obj;
        return Intrinsics.f(this.a, ax1Var.a) && Intrinsics.f(this.b, ax1Var.b) && Intrinsics.f(this.c, ax1Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "ArFinderSceneState(camera=" + this.a + ", flags=" + this.b + ", events=" + this.c + ")";
    }
}
