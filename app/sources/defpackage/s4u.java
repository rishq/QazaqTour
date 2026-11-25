package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class s4u {
    public static final k4u Companion = new k4u();
    public static final xvh[] c = {null, myh.a(f2i.PUBLICATION, new lws(29))};
    public final boolean a;
    public final List b;

    public /* synthetic */ s4u(List list, boolean z, int i) {
        if (3 != (i & 3)) {
            waj.j0(i, 3, j4u.a.getDescriptor());
            throw null;
        }
        this.a = z;
        this.b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s4u)) {
            return false;
        }
        s4u s4uVar = (s4u) obj;
        return this.a == s4uVar.a && Intrinsics.f(this.b, s4uVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Boolean.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "RouteProfilePhotoTourRequestApiModel(landscape=" + this.a + ", routes=" + this.b + ")";
    }

    public s4u(List list) {
        list.getClass();
        this.a = false;
        this.b = list;
    }
}
