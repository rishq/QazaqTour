package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class mgx implements rgx {
    public static final lgx Companion = new lgx();
    public static final xvh[] b = {myh.a(f2i.PUBLICATION, new qtw(19))};
    public final ffc a;

    public /* synthetic */ mgx(int i, ffc ffcVar) {
        if (1 == (i & 1)) {
            this.a = ffcVar;
        } else {
            waj.j0(i, 1, kgx.a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof mgx) && Intrinsics.f(this.a, ((mgx) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "FeatureBenefits(state=" + this.a + ")";
    }

    public mgx(ffc ffcVar) {
        ffcVar.getClass();
        this.a = ffcVar;
    }
}
