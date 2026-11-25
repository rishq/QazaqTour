package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class agc {
    public final cpy a;
    public final boolean b;
    public final boolean c;

    public agc(cpy cpyVar, boolean z, boolean z2) {
        cpyVar.getClass();
        this.a = cpyVar;
        this.b = z;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof agc)) {
            return false;
        }
        agc agcVar = (agc) obj;
        return Intrinsics.f(this.a, agcVar.a) && this.b == agcVar.b && this.c == agcVar.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + jg3.b(jg3.b(this.a.hashCode() * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FeatureComparisonChartViewState(description=");
        sb.append(this.a);
        sb.append(", showFreeCheck=");
        sb.append(this.b);
        sb.append(", showPlusCheck=");
        return u.m(", showPeakCheck=true)", sb, this.c);
    }
}
