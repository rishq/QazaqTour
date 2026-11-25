package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class yu6 {
    public final sob a;
    public final sbb b;
    public final wc5 c;
    public final psw d;

    public yu6(sob sobVar, sbb sbbVar, wc5 wc5Var, psw pswVar) {
        sobVar.getClass();
        sbbVar.getClass();
        wc5Var.getClass();
        pswVar.getClass();
        this.a = sobVar;
        this.b = sbbVar;
        this.c = wc5Var;
        this.d = pswVar;
    }

    public final sbb a() {
        return this.b;
    }

    public final wc5 b() {
        return this.c;
    }

    public final psw c() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yu6)) {
            return false;
        }
        yu6 yu6Var = (yu6) obj;
        return Intrinsics.f(this.a, yu6Var.a) && Intrinsics.f(this.b, yu6Var.b) && Intrinsics.f(this.c, yu6Var.c) && Intrinsics.f(this.d, yu6Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "SearchInput(viewport=" + this.a + ", filterUpdate=" + this.b + ", systemList=" + this.c + ", sortUpdate=" + this.d + ")";
    }
}
