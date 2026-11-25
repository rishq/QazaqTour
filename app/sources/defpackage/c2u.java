package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class c2u {
    public static final v1u Companion = new v1u();
    public static final xvh[] c = {null, myh.a(f2i.PUBLICATION, new lws(24))};
    public final boolean a;
    public final List b;

    public /* synthetic */ c2u(List list, boolean z, int i) {
        if (3 != (i & 3)) {
            waj.j0(i, 3, u1u.a.getDescriptor());
            throw null;
        }
        this.a = z;
        this.b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c2u)) {
            return false;
        }
        c2u c2uVar = (c2u) obj;
        return this.a == c2uVar.a && Intrinsics.f(this.b, c2uVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Boolean.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "RoutePhotoTourRequestApiModel(landscape=" + this.a + ", routes=" + this.b + ")";
    }

    public c2u(List list) {
        list.getClass();
        this.a = false;
        this.b = list;
    }
}
