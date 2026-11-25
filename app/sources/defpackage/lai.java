package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class lai {
    public static final lai d = new lai(y9a.b);
    public final List a;
    public final ufx b;
    public final ufx c;

    public lai(List list) {
        mx8 mx8Var = zfx.a;
        hz8 hz8Var = hz8.d;
        py8 py8Var = py8.d;
        list.getClass();
        this.a = list;
        this.b = hz8Var;
        this.c = py8Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lai)) {
            return false;
        }
        lai laiVar = (lai) obj;
        return Intrinsics.f(this.a, laiVar.a) && this.b.equals(laiVar.b) && fp9.b(1.0f, 1.0f) && fp9.b(2.0f, 2.0f) && this.c.equals(laiVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + h18.b(h18.b(h18.c(this.b, this.a.hashCode() * 31, 31), 1.0f, 31), 2.0f, 31);
    }

    public final String toString() {
        String strC = fp9.c(1.0f);
        String strC2 = fp9.c(2.0f);
        StringBuilder sb = new StringBuilder("LineGraphDividers(pointIndices=");
        sb.append(this.a);
        sb.append(", color=");
        sb.append(this.b);
        sb.append(", strokeWidth=");
        rr4.B(sb, strC, ", borderWidth=", strC2, ", borderColor=");
        sb.append(this.c);
        sb.append(")");
        return sb.toString();
    }
}
