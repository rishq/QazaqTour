package defpackage;

import java.util.AbstractList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class wts implements bus {
    public static final vts Companion = new vts();
    public static final xvh[] d = {null, null, myh.a(f2i.PUBLICATION, new kzr(23))};
    public final String a;
    public final rkx b;
    public final List c;

    public /* synthetic */ wts(int i, String str, rkx rkxVar, List list) {
        if (7 != (i & 7)) {
            waj.j0(i, 7, uts.a.getDescriptor());
            throw null;
        }
        this.a = str;
        this.b = rkxVar;
        this.c = list;
    }

    @Override // defpackage.cus
    public final rkx a() {
        return this.b;
    }

    @Override // defpackage.dus
    public final String b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wts)) {
            return false;
        }
        wts wtsVar = (wts) obj;
        return Intrinsics.f(this.a, wtsVar.a) && Intrinsics.f(this.b, wtsVar.b) && Intrinsics.f(this.c, wtsVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ClaimEligible(memberId=");
        sb.append(this.a);
        sb.append(", currentSub=");
        sb.append(this.b);
        sb.append(", offers=");
        return u.l(")", sb, this.c);
    }

    public wts(String str, rkx rkxVar, AbstractList abstractList) {
        str.getClass();
        rkxVar.getClass();
        abstractList.getClass();
        this.a = str;
        this.b = rkxVar;
        this.c = abstractList;
    }
}
