package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class ddu {
    public static final cdu Companion = new cdu();
    public static final xvh[] c = {myh.a(f2i.PUBLICATION, new mcu(2)), null};
    public final List a;
    public final String b;

    public ddu(int i, String str, List list) {
        this.a = (i & 1) == 0 ? y9a.b : list;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ddu)) {
            return false;
        }
        ddu dduVar = (ddu) obj;
        return Intrinsics.f(this.a, dduVar.a) && Intrinsics.f(this.b, dduVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "RouteTakeMeThereResponseApiModel(paths=" + this.a + ", smoothedElevations=" + this.b + ")";
    }
}
