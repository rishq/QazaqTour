package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@lmv
public final class dul extends oul {
    public static final utl Companion = new utl();
    public static final xvh[] e;
    public final cul b;
    public final String c;
    public final plz d;

    static {
        f2i f2iVar = f2i.PUBLICATION;
        e = new xvh[]{myh.a(f2iVar, new prl((byte) 21)), null, myh.a(f2iVar, new prl((byte) 22))};
    }

    public /* synthetic */ dul(int i, cul culVar, String str, plz plzVar) {
        if (7 != (i & 7)) {
            waj.j0(i, 7, ttl.a.getDescriptor());
            throw null;
        }
        this.b = culVar;
        this.c = str;
        this.d = plzVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dul)) {
            return false;
        }
        dul dulVar = (dul) obj;
        return Intrinsics.f(this.b, dulVar.b) && Intrinsics.f(this.c, dulVar.c) && Intrinsics.f(this.d, dulVar.d);
    }

    public final int hashCode() {
        int iHashCode = this.b.hashCode() * 31;
        String str = this.c;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        plz plzVar = this.d;
        return iHashCode2 + (plzVar != null ? plzVar.hashCode() : 0);
    }

    public final String toString() {
        return "TrailDetails(identifier=" + this.b + ", dynamicTooltip=" + this.c + ", action=" + this.d + ")";
    }

    public dul(cul culVar, String str, plz plzVar) {
        this.b = culVar;
        this.c = str;
        this.d = plzVar;
    }
}
