package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class uvs {
    public static final tvs Companion = new tvs();
    public static final xvh[] b = {myh.a(f2i.PUBLICATION, new kzr(28))};
    public final dus a;

    public /* synthetic */ uvs(int i, dus dusVar) {
        if (1 == (i & 1)) {
            this.a = dusVar;
        } else {
            waj.j0(i, 1, svs.a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof uvs) && Intrinsics.f(this.a, ((uvs) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Mocked(state=" + this.a + ")";
    }

    public uvs(dus dusVar) {
        dusVar.getClass();
        this.a = dusVar;
    }
}
