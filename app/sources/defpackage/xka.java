package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class xka implements nla {
    public static final tka Companion = new tka();
    public static final xvh[] g = {null, null, null, null, null, myh.a(f2i.PUBLICATION, new qba(19))};
    public final String a;
    public final Long b;
    public final qla c;
    public final String d;
    public final String e;
    public final List f;

    public /* synthetic */ xka(int i, String str, Long l, qla qlaVar, String str2, String str3, List list) {
        if (37 != (i & 37)) {
            waj.j0(i, 37, ska.a.getDescriptor());
            throw null;
        }
        this.a = str;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = l;
        }
        this.c = qlaVar;
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str2;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = str3;
        }
        this.f = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xka)) {
            return false;
        }
        xka xkaVar = (xka) obj;
        return Intrinsics.f(this.a, xkaVar.a) && Intrinsics.f(this.b, xkaVar.b) && Intrinsics.f(this.c, xkaVar.c) && Intrinsics.f(this.d, xkaVar.d) && Intrinsics.f(this.e, xkaVar.e) && Intrinsics.f(this.f, xkaVar.f);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Long l = this.b;
        int iHashCode2 = (this.c.hashCode() + ((iHashCode + (l == null ? 0 : l.hashCode())) * 31)) * 31;
        String str = this.d;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.e;
        return this.f.hashCode() + ((iHashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbH = hza.h("StampGrid(id=", this.a, ", durationMs=", this.b, ", theme=");
        sbH.append(this.c);
        sbH.append(", eyebrow=");
        sbH.append(this.d);
        sbH.append(", headline=");
        sbH.append(this.e);
        sbH.append(", stamps=");
        sbH.append(this.f);
        sbH.append(")");
        return sbH.toString();
    }
}
