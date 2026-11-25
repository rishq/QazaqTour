package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class gla implements nla {
    public static final zka Companion = new zka();
    public static final xvh[] f = {null, null, null, null, myh.a(f2i.PUBLICATION, new qba(20))};
    public final String a;
    public final Long b;
    public final qla c;
    public final String d;
    public final List e;

    public /* synthetic */ gla(int i, String str, Long l, qla qlaVar, String str2, List list) {
        if (21 != (i & 21)) {
            waj.j0(i, 21, yka.a.getDescriptor());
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
        this.e = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gla)) {
            return false;
        }
        gla glaVar = (gla) obj;
        return Intrinsics.f(this.a, glaVar.a) && Intrinsics.f(this.b, glaVar.b) && Intrinsics.f(this.c, glaVar.c) && Intrinsics.f(this.d, glaVar.d) && Intrinsics.f(this.e, glaVar.e);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Long l = this.b;
        int iHashCode2 = (this.c.hashCode() + ((iHashCode + (l == null ? 0 : l.hashCode())) * 31)) * 31;
        String str = this.d;
        return this.e.hashCode() + ((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbH = hza.h("StatList(id=", this.a, ", durationMs=", this.b, ", theme=");
        sbH.append(this.c);
        sbH.append(", title=");
        sbH.append(this.d);
        sbH.append(", stats=");
        return u.l(")", sbH, this.e);
    }
}
