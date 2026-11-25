package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class qgo {
    public static final ufo Companion = new ufo();
    public static final xvh[] g;
    public final List a;
    public final List b;
    public final String c;
    public final String d;
    public final Double e;
    public final String f;

    static {
        f2i f2iVar = f2i.PUBLICATION;
        g = new xvh[]{myh.a(f2iVar, new c3n((byte) 22)), myh.a(f2iVar, new c3n((byte) 23)), null, null, null, null};
    }

    public /* synthetic */ qgo(int i, List list, List list2, String str, String str2, Double d, String str3) {
        if (3 != (i & 3)) {
            waj.j0(i, 3, tfo.a.getDescriptor());
            throw null;
        }
        this.a = list;
        this.b = list2;
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str2;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = d;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = str3;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qgo)) {
            return false;
        }
        qgo qgoVar = (qgo) obj;
        return Intrinsics.f(this.a, qgoVar.a) && Intrinsics.f(this.b, qgoVar.b) && Intrinsics.f(this.c, qgoVar.c) && Intrinsics.f(this.d, qgoVar.d) && Intrinsics.f(this.e, qgoVar.e) && Intrinsics.f(this.f, qgoVar.f);
    }

    public final int hashCode() {
        int iB = fbu.b(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Double d = this.e;
        int iHashCode3 = (iHashCode2 + (d == null ? 0 : d.hashCode())) * 31;
        String str3 = this.f;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbX = rr4.x("OverlayApiModel(points=", ", relatedReviews=", ", source=", this.a, this.b);
        rr4.B(sbX, this.c, ", lastUpdated=", this.d, ", currentTemperature=");
        sbX.append(this.e);
        sbX.append(", alertMessage=");
        sbX.append(this.f);
        sbX.append(")");
        return sbX.toString();
    }
}
