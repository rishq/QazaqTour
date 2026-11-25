package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class g330 {
    public static final v230 Companion = new v230();
    public static final xvh[] e;
    public final List a;
    public final List b;
    public final Integer c;
    public final c330 d;

    static {
        f2i f2iVar = f2i.PUBLICATION;
        e = new xvh[]{myh.a(f2iVar, new wx10((byte) 19)), myh.a(f2iVar, new wx10((byte) 20)), null, null};
    }

    public g330(int i, List list, List list2, Integer num, c330 c330Var) {
        this.a = (i & 1) == 0 ? y9a.b : list;
        if ((i & 2) == 0) {
            this.b = y9a.b;
        } else {
            this.b = list2;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = num;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = c330Var;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g330)) {
            return false;
        }
        g330 g330Var = (g330) obj;
        return Intrinsics.f(this.a, g330Var.a) && Intrinsics.f(this.b, g330Var.b) && Intrinsics.f(this.c, g330Var.c) && Intrinsics.f(this.d, g330Var.d);
    }

    public final int hashCode() {
        int iB = fbu.b(this.a.hashCode() * 31, 31, this.b);
        Integer num = this.c;
        int iHashCode = (iB + (num == null ? 0 : num.hashCode())) * 31;
        c330 c330Var = this.d;
        return iHashCode + (c330Var != null ? c330Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbX = rr4.x("WidgetsApiModel(temperature=", ", precipitation=", ", aqi=", this.a, this.b);
        sbX.append(this.c);
        sbX.append(", sunAndMoon=");
        sbX.append(this.d);
        sbX.append(")");
        return sbX.toString();
    }
}
