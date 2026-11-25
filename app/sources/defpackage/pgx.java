package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class pgx implements rgx {
    public static final ogx Companion = new ogx();
    public static final xvh[] b = {myh.a(f2i.PUBLICATION, new qtw(20))};
    public final dss a;

    public /* synthetic */ pgx(int i, dss dssVar) {
        if (1 == (i & 1)) {
            this.a = dssVar;
        } else {
            waj.j0(i, 1, ngx.a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof pgx) && Intrinsics.f(this.a, ((pgx) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ReiManagement(initialRoute=" + this.a + ")";
    }

    public pgx(dss dssVar) {
        dssVar.getClass();
        this.a = dssVar;
    }
}
