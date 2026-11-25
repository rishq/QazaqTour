package defpackage;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class tum {
    public static final tum g = new tum(isg.H(new df00[0]), isg.H(new ef00[0]), isg.H(new cf00[0]), null);
    public final tfg a;
    public final tfg b;
    public final tfg c;
    public final b9k d;
    public final tfg e;
    public final v2y f = myh.b(new tck(this, 18));

    public tum(tfg tfgVar, tfg tfgVar2, tfg tfgVar3, b9k b9kVar) {
        this.a = tfgVar;
        this.b = tfgVar2;
        this.c = tfgVar3;
        this.d = b9kVar;
        this.e = isg.c0(CollectionsKt.s0(CollectionsKt.s0(tfgVar2, tfgVar), tfgVar3));
    }

    public static tum a(tum tumVar, tfg tfgVar, tfg tfgVar2, tfg tfgVar3, b9k b9kVar, int i) {
        if ((i & 1) != 0) {
            tfgVar = tumVar.a;
        }
        if ((i & 2) != 0) {
            tfgVar2 = tumVar.b;
        }
        if ((i & 4) != 0) {
            tfgVar3 = tumVar.c;
        }
        if ((i & 8) != 0) {
            b9kVar = tumVar.d;
        }
        tumVar.getClass();
        return new tum(tfgVar, tfgVar2, tfgVar3, b9kVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tum)) {
            return false;
        }
        tum tumVar = (tum) obj;
        return this.a.equals(tumVar.a) && this.b.equals(tumVar.b) && this.c.equals(tumVar.c) && Intrinsics.f(this.d, tumVar.d);
    }

    public final int hashCode() {
        int iB = fbu.b(fbu.b(this.a.b.hashCode() * 31, 31, this.b.b), 31, this.c.b);
        b9k b9kVar = this.d;
        return iB + (b9kVar == null ? 0 : b9kVar.hashCode());
    }

    public final String toString() {
        return "NearbyTrailsState(trailHeadPins=" + this.a + ", verifiedTrailPins=" + this.b + ", customRouteTrailPins=" + this.c + ", selectedMapPin=" + this.d + ")";
    }
}
