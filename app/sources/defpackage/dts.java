package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class dts implements dus {
    public static final cts Companion = new cts();
    public static final xvh[] c = {null, myh.a(f2i.PUBLICATION, new kzr(15))};
    public final String a;
    public final List b;

    public /* synthetic */ dts(int i, String str, List list) {
        if (3 != (i & 3)) {
            waj.j0(i, 3, bts.a.getDescriptor());
            throw null;
        }
        this.a = str;
        this.b = list;
    }

    @Override // defpackage.dus
    public final String b() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dts)) {
            return false;
        }
        dts dtsVar = (dts) obj;
        return Intrinsics.f(this.a, dtsVar.a) && Intrinsics.f(this.b, dtsVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return coi.h("FreeUser(memberId=", this.a, ", offers=", this.b, ")");
    }

    public dts(String str, ArrayList arrayList) {
        str.getClass();
        this.a = str;
        this.b = arrayList;
    }
}
