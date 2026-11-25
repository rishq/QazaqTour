package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class sna {
    public static final rna Companion = new rna();
    public static final xvh[] b = {myh.a(f2i.PUBLICATION, new qba(22))};
    public final List a;

    public sna(int i, List list) {
        if ((i & 1) == 0) {
            this.a = y9a.b;
        } else {
            this.a = list;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof sna) && Intrinsics.f(this.a, ((sna) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return yjx.j("Response(lists=", ")", this.a);
    }
}
