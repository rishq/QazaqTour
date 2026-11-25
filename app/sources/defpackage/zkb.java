package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class zkb {
    public static final zkb c = new zkb(null, isg.H(new nuq[0]));
    public final nuq a;
    public final tfg b;

    public zkb(nuq nuqVar, tfg tfgVar) {
        this.a = nuqVar;
        this.b = tfgVar;
    }

    public static zkb a(zkb zkbVar, nuq nuqVar, tfg tfgVar, int i) {
        if ((i & 1) != 0) {
            nuqVar = zkbVar.a;
        }
        if ((i & 2) != 0) {
            tfgVar = zkbVar.b;
        }
        zkbVar.getClass();
        tfgVar.getClass();
        return new zkb(nuqVar, tfgVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zkb)) {
            return false;
        }
        zkb zkbVar = (zkb) obj;
        return Intrinsics.f(this.a, zkbVar.a) && this.b.equals(zkbVar.b);
    }

    public final int hashCode() {
        nuq nuqVar = this.a;
        return this.b.b.hashCode() + ((nuqVar == null ? 0 : nuqVar.hashCode()) * 31);
    }

    public final String toString() {
        return "ExplorePolylineViewState(selectedPolyline=" + this.a + ", polylines=" + this.b + ")";
    }
}
