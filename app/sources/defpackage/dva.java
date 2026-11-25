package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@lmv
public final class dva {
    public static final cva Companion = new cva();
    public static final egh[] d = {new a52(gdx.a, (byte) 0), null, new a52(yua.a, (byte) 0)};
    public final List a;
    public final String b;
    public final List c;

    public /* synthetic */ dva(int i, String str, List list, List list2) {
        if (7 != (i & 7)) {
            waj.j0(i, 7, bva.a.getDescriptor());
            throw null;
        }
        this.a = list;
        this.b = str;
        this.c = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dva)) {
            return false;
        }
        dva dvaVar = (dva) obj;
        return Intrinsics.f(this.a, dvaVar.a) && Intrinsics.f(this.b, dvaVar.b) && Intrinsics.f(this.c, dvaVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + fbu.a(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EvaluationBucket(selector=");
        sb.append(this.a);
        sb.append(", salt=");
        sb.append(this.b);
        sb.append(", allocations=");
        return phd.c(CoreConstants.RIGHT_PARENTHESIS_CHAR, this.c, sb);
    }
}
