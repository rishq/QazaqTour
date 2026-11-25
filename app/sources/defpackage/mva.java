package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@lmv
public final class mva {
    public static final lva Companion = new lva();
    public static final egh[] c = {null, new a52(sug.a, (byte) 0)};
    public final String a;
    public final List b;

    public /* synthetic */ mva(int i, String str, List list) {
        if (3 != (i & 3)) {
            waj.j0(i, 3, kva.a.getDescriptor());
            throw null;
        }
        this.a = str;
        this.b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mva)) {
            return false;
        }
        mva mvaVar = (mva) obj;
        return Intrinsics.f(this.a, mvaVar.a) && Intrinsics.f(this.b, mvaVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EvaluationDistribution(variant=");
        sb.append(this.a);
        sb.append(", range=");
        return phd.c(CoreConstants.RIGHT_PARENTHESIS_CHAR, this.b, sb);
    }
}
