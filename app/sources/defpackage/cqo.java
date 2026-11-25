package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class cqo {
    public static final bqo Companion = new bqo();
    public static final xvh[] c = {myh.a(f2i.PUBLICATION, new vpo(1)), null};
    public final List a;
    public final String b;

    public /* synthetic */ cqo(int i, String str, List list) {
        if (3 != (i & 3)) {
            waj.j0(i, 3, aqo.a.getDescriptor());
            throw null;
        }
        this.a = list;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cqo)) {
            return false;
        }
        cqo cqoVar = (cqo) obj;
        return Intrinsics.f(this.a, cqoVar.a) && Intrinsics.f(this.b, cqoVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Measurement(ticks=" + this.a + ", unit=" + this.b + ")";
    }
}
