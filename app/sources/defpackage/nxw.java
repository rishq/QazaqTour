package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class nxw {
    public static final mxw Companion = new mxw();
    public static final xvh[] h;
    public final List a;
    public final int b;
    public final String c;
    public final glv d;
    public final Boolean e;
    public final Double f;
    public final q3n g;

    static {
        f2i f2iVar = f2i.PUBLICATION;
        h = new xvh[]{myh.a(f2iVar, new qtw((byte) 7)), null, null, myh.a(f2iVar, new qtw((byte) 8)), null, null, null};
    }

    public /* synthetic */ nxw(int i, List list, int i2, String str, glv glvVar, Boolean bool, Double d, q3n q3nVar) {
        if (3 != (i & 3)) {
            waj.j0(i, 3, lxw.a.getDescriptor());
            throw null;
        }
        this.a = list;
        this.b = i2;
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = glvVar;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = bool;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = d;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = q3nVar;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nxw)) {
            return false;
        }
        nxw nxwVar = (nxw) obj;
        return Intrinsics.f(this.a, nxwVar.a) && this.b == nxwVar.b && Intrinsics.f(this.c, nxwVar.c) && this.d == nxwVar.d && Intrinsics.f(this.e, nxwVar.e) && Intrinsics.f(this.f, nxwVar.f) && Intrinsics.f(this.g, nxwVar.g);
    }

    public final int hashCode() {
        int iA = d6e.a(this.b, this.a.hashCode() * 31, 31);
        String str = this.c;
        int iHashCode = (iA + (str == null ? 0 : str.hashCode())) * 31;
        glv glvVar = this.d;
        int iHashCode2 = (iHashCode + (glvVar == null ? 0 : glvVar.hashCode())) * 31;
        Boolean bool = this.e;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Double d = this.f;
        int iHashCode4 = (iHashCode3 + (d == null ? 0 : d.hashCode())) * 31;
        q3n q3nVar = this.g;
        return iHashCode4 + (q3nVar != null ? Boolean.hashCode(q3nVar.a) : 0);
    }

    public final String toString() {
        return "SplitRouteRequestApiModel(polylines=" + this.a + ", numSegments=" + this.b + ", userPrompt=" + this.c + ", sentenceUnits=" + this.d + ", includePois=" + this.e + ", segmentLength=" + this.f + ", validation=" + this.g + ")";
    }

    public nxw(List list, int i, String str, glv glvVar, Boolean bool, q3n q3nVar) {
        list.getClass();
        this.a = list;
        this.b = i;
        this.c = str;
        this.d = glvVar;
        this.e = bool;
        this.f = null;
        this.g = q3nVar;
    }
}
