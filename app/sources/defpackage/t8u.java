package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class t8u {
    public static final s8u Companion = new s8u();
    public static final xvh[] b = {myh.a(f2i.PUBLICATION, new o4u(10))};
    public final List a;

    public t8u(int i, List list) {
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
        return (obj instanceof t8u) && Intrinsics.f(this.a, ((t8u) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return yjx.j("EnumOption(values=", ")", this.a);
    }

    public t8u() {
        y9a y9aVar = y9a.b;
        y9aVar.getClass();
        this.a = y9aVar;
    }
}
