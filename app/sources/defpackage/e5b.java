package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class e5b {
    public static final d5b Companion = new d5b();
    public static final xvh[] b = {myh.a(f2i.PUBLICATION, new g4b(3))};
    public final List a;

    public /* synthetic */ e5b(int i, List list) {
        if (1 == (i & 1)) {
            this.a = list;
        } else {
            waj.j0(i, 1, c5b.a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e5b) && Intrinsics.f(this.a, ((e5b) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return yjx.j("ExperimentListResponse(experiments=", ")", this.a);
    }

    public e5b(y9a y9aVar) {
        y9aVar.getClass();
        this.a = y9aVar;
    }
}
