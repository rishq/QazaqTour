package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class ip3 {
    public static final hp3 Companion = new hp3();
    public static final xvh[] b = {myh.a(f2i.PUBLICATION, new au1(18))};
    public final List a;

    public /* synthetic */ ip3(int i, List list) {
        if (1 == (i & 1)) {
            this.a = list;
        } else {
            waj.j0(i, 1, gp3.a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ip3) && Intrinsics.f(this.a, ((ip3) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return yjx.j("BulkSectionsRequestApiModel(mapIds=", ")", this.a);
    }

    public ip3(List list) {
        list.getClass();
        this.a = list;
    }
}
