package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class jqa {
    public final mqa a;
    public final iqa b;
    public final long c;

    public jqa(mqa mqaVar, iqa iqaVar, long j) {
        this.a = mqaVar;
        this.b = iqaVar;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jqa)) {
            return false;
        }
        jqa jqaVar = (jqa) obj;
        return Intrinsics.f(this.a, jqaVar.a) && Intrinsics.f(this.b, jqaVar.b) && this.c == jqaVar.c;
    }

    public final int hashCode() {
        mqa mqaVar = this.a;
        int iHashCode = (mqaVar == null ? 0 : mqaVar.hashCode()) * 31;
        iqa iqaVar = this.b;
        return Long.hashCode(this.c) + ((iHashCode + (iqaVar != null ? iqaVar.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Details(trail=");
        sb.append(this.a);
        sb.append(", coordinates=");
        sb.append(this.b);
        sb.append(", datetimeMillis=");
        return d6e.r(sb, ")", this.c);
    }
}
