package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class cdl {
    public static final bdl Companion = new bdl();
    public static final xvh[] c = {myh.a(f2i.PUBLICATION, new guk(9)), null};
    public final List a;
    public final String b;

    public /* synthetic */ cdl(int i, String str, List list) {
        if (3 != (i & 3)) {
            waj.j0(i, 3, adl.a.getDescriptor());
            throw null;
        }
        this.a = list;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cdl)) {
            return false;
        }
        cdl cdlVar = (cdl) obj;
        return Intrinsics.f(this.a, cdlVar.a) && Intrinsics.f(this.b, cdlVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "MultiCopyListRequest(listIds=" + this.a + ", name=" + this.b + ")";
    }

    public cdl(String str, ArrayList arrayList) {
        str.getClass();
        this.a = arrayList;
        this.b = str;
    }
}
