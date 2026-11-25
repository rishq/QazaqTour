package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class iir {
    public final int a;
    public final int b;
    public final xhr c;
    public final boolean d;

    public iir(int i, int i2, xhr xhrVar, boolean z) {
        this.a = i;
        this.b = i2;
        this.c = xhrVar;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iir)) {
            return false;
        }
        iir iirVar = (iir) obj;
        return this.a == iirVar.a && this.b == iirVar.b && Intrinsics.f(this.c, iirVar.c) && this.d == iirVar.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + ((this.c.hashCode() + d6e.a(this.b, Integer.hashCode(this.a) * 31, 31)) * 31);
    }

    public final String toString() {
        StringBuilder sbS = d6e.s(this.a, this.b, "ProgressTrackingBarViewState(current=", ", target=", ", subLabel=");
        sbS.append(this.c);
        sbS.append(", showCelebration=");
        sbS.append(this.d);
        sbS.append(")");
        return sbS.toString();
    }
}
