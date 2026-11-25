package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class ypo extends zpo {
    public static final xpo Companion = new xpo();
    public static final xvh[] c = {myh.a(f2i.PUBLICATION, new vpo(0))};
    public final List b;

    public /* synthetic */ ypo(int i, List list) {
        if (1 == (i & 1)) {
            this.b = list;
        } else {
            waj.j0(i, 1, wpo.a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ypo) && Intrinsics.f(this.b, ((ypo) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return yjx.j("Values(values=", ")", this.b);
    }
}
