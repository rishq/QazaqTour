package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class ycu {
    public static final xcu Companion = new xcu();
    public final String a;
    public final String b;

    public /* synthetic */ ycu(int i, String str, String str2) {
        if (3 != (i & 3)) {
            waj.j0(i, 3, wcu.a.getDescriptor());
            throw null;
        }
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ycu)) {
            return false;
        }
        ycu ycuVar = (ycu) obj;
        return Intrinsics.f(this.a, ycuVar.a) && Intrinsics.f(this.b, ycuVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return u.k("AverageTimeToComplete(value=", this.a, ", unit=", this.b, ")");
    }
}
