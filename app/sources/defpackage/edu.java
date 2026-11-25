package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class edu {
    public static final ucu Companion = new ucu();
    public static final xvh[] e = {null, myh.a(f2i.PUBLICATION, new mcu(1)), null, null};
    public final nov a;
    public final List b;
    public final boolean c;
    public final adu d;

    public edu(int i, nov novVar, List list, boolean z, adu aduVar) {
        if (1 != (i & 1)) {
            waj.j0(i, 1, tcu.a.getDescriptor());
            throw null;
        }
        this.a = novVar;
        if ((i & 2) == 0) {
            this.b = y9a.b;
        } else {
            this.b = list;
        }
        if ((i & 4) == 0) {
            this.c = false;
        } else {
            this.c = z;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = aduVar;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof edu)) {
            return false;
        }
        edu eduVar = (edu) obj;
        return Intrinsics.f(this.a, eduVar.a) && Intrinsics.f(this.b, eduVar.b) && this.c == eduVar.c && Intrinsics.f(this.d, eduVar.d);
    }

    public final int hashCode() {
        int iB = jg3.b(fbu.b(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        adu aduVar = this.d;
        return iB + (aduVar == null ? 0 : aduVar.hashCode());
    }

    public final String toString() {
        return "RoutingTakeMeThereResponseApiModel(costings=" + this.a + ", routes=" + this.b + ", includeElevation=" + this.c + ", metadata=" + this.d + ")";
    }
}
