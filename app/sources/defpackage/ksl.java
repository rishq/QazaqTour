package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@lmv
public final class ksl extends oul {
    public static final isl Companion = new isl();
    public static final xvh[] g;
    public final jsl b;
    public final Long c;
    public final mm0 d;
    public final String e;
    public final Long f;

    static {
        f2i f2iVar = f2i.PUBLICATION;
        g = new xvh[]{myh.a(f2iVar, new prl((byte) 5)), null, myh.a(f2iVar, new prl((byte) 6)), null, null};
    }

    public /* synthetic */ ksl(int i, jsl jslVar, Long l, mm0 mm0Var, String str, Long l2) {
        if (15 != (i & 15)) {
            waj.j0(i, 15, hsl.a.getDescriptor());
            throw null;
        }
        this.b = jslVar;
        this.c = l;
        this.d = mm0Var;
        this.e = str;
        if ((i & 16) == 0) {
            this.f = null;
        } else {
            this.f = l2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ksl)) {
            return false;
        }
        ksl kslVar = (ksl) obj;
        return this.b == kslVar.b && Intrinsics.f(this.c, kslVar.c) && this.d == kslVar.d && Intrinsics.f(this.e, kslVar.e) && Intrinsics.f(this.f, kslVar.f);
    }

    public final int hashCode() {
        jsl jslVar = this.b;
        int iHashCode = (jslVar == null ? 0 : jslVar.hashCode()) * 31;
        Long l = this.c;
        int iHashCode2 = (this.d.hashCode() + ((iHashCode + (l == null ? 0 : l.hashCode())) * 31)) * 31;
        String str = this.e;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Long l2 = this.f;
        return iHashCode3 + (l2 != null ? l2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Navigator(actionType=");
        sb.append(this.b);
        sb.append(", trailId=");
        sb.append(this.c);
        sb.append(", entryPoint=");
        sb.append(this.d);
        sb.append(", tooltipId=");
        sb.append(this.e);
        sb.append(", mapRemoteId=");
        return h18.m(sb, this.f, ")");
    }

    public ksl(jsl jslVar, Long l, mm0 mm0Var, String str, Long l2) {
        mm0Var.getClass();
        this.b = jslVar;
        this.c = l;
        this.d = mm0Var;
        this.e = str;
        this.f = l2;
    }
}
