package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class pt7 {
    public static final lt7 Companion = new lt7();
    public static final xvh[] c = {myh.a(f2i.PUBLICATION, new b97(19)), null};
    public final List a;
    public final String b;

    public /* synthetic */ pt7(int i, String str, List list) {
        if (3 != (i & 3)) {
            waj.j0(i, 3, kt7.a.getDescriptor());
            throw null;
        }
        this.a = list;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pt7)) {
            return false;
        }
        pt7 pt7Var = (pt7) obj;
        return Intrinsics.f(this.a, pt7Var.a) && Intrinsics.f(this.b, pt7Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "CustomRouteStaticMapImageRequestApiModel(paths=" + this.a + ", size=" + this.b + ")";
    }

    public pt7(String str, ArrayList arrayList) {
        this.a = arrayList;
        this.b = str;
    }
}
