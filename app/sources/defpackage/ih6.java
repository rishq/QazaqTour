package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class ih6 {
    public static final hh6 Companion = new hh6();
    public static final xvh[] e = {null, myh.a(f2i.PUBLICATION, new nj5(9)), null, null};
    public final String a;
    public final List b;
    public final String c;
    public final fh6 d;

    public ih6(int i, String str, List list, String str2, fh6 fh6Var) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
        if ((i & 2) == 0) {
            this.b = y9a.b;
        } else {
            this.b = list;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str2;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = fh6Var;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ih6)) {
            return false;
        }
        ih6 ih6Var = (ih6) obj;
        return Intrinsics.f(this.a, ih6Var.a) && Intrinsics.f(this.b, ih6Var.b) && Intrinsics.f(this.c, ih6Var.c) && Intrinsics.f(this.d, ih6Var.d);
    }

    public final int hashCode() {
        String str = this.a;
        int iB = fbu.b((str == null ? 0 : str.hashCode()) * 31, 31, this.b);
        String str2 = this.c;
        int iHashCode = (iB + (str2 == null ? 0 : str2.hashCode())) * 31;
        fh6 fh6Var = this.d;
        return iHashCode + (fh6Var != null ? fh6Var.hashCode() : 0);
    }

    public final String toString() {
        return "ContentPageMetaDto(title=" + this.a + ", listIds=" + this.b + ", shareUrl=" + this.c + ", eventProperties=" + this.d + ")";
    }
}
