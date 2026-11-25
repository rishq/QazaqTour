package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class wf8 {
    public static final vf8 Companion = new vf8();
    public final String a;
    public final int b;
    public final long c;
    public final boolean d;
    public final boolean e;

    public /* synthetic */ wf8(int i, String str, int i2, long j, boolean z, boolean z2) {
        this.a = (i & 1) == 0 ? "" : str;
        if ((i & 2) == 0) {
            this.b = 500;
        } else {
            this.b = i2;
        }
        if ((i & 4) == 0) {
            this.c = 5000L;
        } else {
            this.c = j;
        }
        if ((i & 8) == 0) {
            this.d = true;
        } else {
            this.d = z;
        }
        if ((i & 16) == 0) {
            this.e = false;
        } else {
            this.e = z2;
        }
    }

    public static wf8 a(wf8 wf8Var, String str, long j, boolean z, boolean z2, int i) {
        if ((i & 1) != 0) {
            str = wf8Var.a;
        }
        String str2 = str;
        int i2 = wf8Var.b;
        if ((i & 4) != 0) {
            j = wf8Var.c;
        }
        long j2 = j;
        if ((i & 8) != 0) {
            z = wf8Var.d;
        }
        boolean z3 = z;
        if ((i & 16) != 0) {
            z2 = wf8Var.e;
        }
        wf8Var.getClass();
        str2.getClass();
        return new wf8(str2, i2, j2, z3, z2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wf8)) {
            return false;
        }
        wf8 wf8Var = (wf8) obj;
        return Intrinsics.f(this.a, wf8Var.a) && this.b == wf8Var.b && this.c == wf8Var.c && this.d == wf8Var.d && this.e == wf8Var.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + jg3.b(u.b(d6e.a(this.b, this.a.hashCode() * 31, 31), 31, this.c), 31, this.d);
    }

    public final String toString() {
        StringBuilder sbS = u.s(this.b, "Response(matcher=", this.a, ", responseCode=", ", loadingDelayMs=");
        sbS.append(this.c);
        sbS.append(", error=");
        sbS.append(this.d);
        return coi.m(sbS, ", longLoading=", this.e, ")");
    }

    public wf8(String str, int i, long j, boolean z, boolean z2) {
        this.a = str;
        this.b = i;
        this.c = j;
        this.d = z;
        this.e = z2;
    }
}
