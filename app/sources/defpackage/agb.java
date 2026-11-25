package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class agb implements bgb {
    public final zfb a;
    public final dj3 b;
    public final zkb c;

    public agb(zfb zfbVar, dj3 dj3Var, zkb zkbVar) {
        zfbVar.getClass();
        zkbVar.getClass();
        this.a = zfbVar;
        this.b = dj3Var;
        this.c = zkbVar;
    }

    public static agb a(agb agbVar, zfb zfbVar, dj3 dj3Var, zkb zkbVar, int i) {
        if ((i & 1) != 0) {
            zfbVar = agbVar.a;
        }
        if ((i & 2) != 0) {
            dj3Var = agbVar.b;
        }
        if ((i & 4) != 0) {
            zkbVar = agbVar.c;
        }
        agbVar.getClass();
        zfbVar.getClass();
        zkbVar.getClass();
        return new agb(zfbVar, dj3Var, zkbVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof agb)) {
            return false;
        }
        agb agbVar = (agb) obj;
        return Intrinsics.f(this.a, agbVar.a) && Intrinsics.f(this.b, agbVar.b) && Intrinsics.f(this.c, agbVar.c);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        dj3 dj3Var = this.b;
        return this.c.hashCode() + ((iHashCode + (dj3Var == null ? 0 : dj3Var.hashCode())) * 31);
    }

    public final String toString() {
        return "Search(pins=" + this.a + ", bounds=" + this.b + ", polylineState=" + this.c + ")";
    }
}
