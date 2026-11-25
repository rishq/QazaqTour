package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@lmv
public final class ava {
    public static final zua Companion = new zua();
    public static final egh[] c = {new a52(sug.a, (byte) 0), new a52(kva.a, (byte) 0)};
    public final List a;
    public final List b;

    public /* synthetic */ ava(List list, List list2, int i) {
        if (3 != (i & 3)) {
            waj.j0(i, 3, yua.a.getDescriptor());
            throw null;
        }
        this.a = list;
        this.b = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ava)) {
            return false;
        }
        ava avaVar = (ava) obj;
        return Intrinsics.f(this.a, avaVar.a) && Intrinsics.f(this.b, avaVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EvaluationAllocation(range=");
        sb.append(this.a);
        sb.append(", distributions=");
        return phd.c(CoreConstants.RIGHT_PARENTHESIS_CHAR, this.b, sb);
    }
}
