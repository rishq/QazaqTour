package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@lmv
public final class qlx implements ulx {
    public static final plx Companion = new plx();
    public static final xvh[] b = {myh.a(f2i.PUBLICATION, new ekx(5))};
    public final dss a;

    public /* synthetic */ qlx(int i, dss dssVar) {
        if (1 == (i & 1)) {
            this.a = dssVar;
        } else {
            waj.j0(i, 1, olx.a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof qlx) && Intrinsics.f(this.a, ((qlx) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ReiManagement(route=" + this.a + ")";
    }

    public qlx(dss dssVar) {
        dssVar.getClass();
        this.a = dssVar;
    }
}
