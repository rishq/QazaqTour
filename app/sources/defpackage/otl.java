package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@lmv
public final class otl extends oul {
    public static final ntl Companion = new ntl();
    public static final xvh[] c = {myh.a(f2i.PUBLICATION, new prl(18))};
    public final dew b;

    public /* synthetic */ otl(int i, dew dewVar) {
        if (1 == (i & 1)) {
            this.b = dewVar;
        } else {
            waj.j0(i, 1, mtl.a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof otl) && Intrinsics.f(this.b, ((otl) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "SingleCommunityFeedPost(config=" + this.b + ")";
    }

    public otl(cew cewVar) {
        this.b = cewVar;
    }
}
