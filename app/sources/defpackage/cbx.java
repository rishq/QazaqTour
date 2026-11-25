package defpackage;

import io.ktor.sse.ServerSentEventKt;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class cbx {
    public final long a;
    public final String b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final byte[] j;
    public final long k;
    public final String l;
    public final String m;

    static {
        new cbx(-1L, "", -1, -1, -1, -1, 0, 0, 0, null, 0L, null, null);
    }

    public cbx(long j, String str, int i, int i2, int i3, int i4, int i5, int i6, int i7, byte[] bArr, long j2, String str2, String str3) {
        str.getClass();
        this.a = j;
        this.b = str;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.f = i4;
        this.g = i5;
        this.h = i6;
        this.i = i7;
        this.j = bArr;
        this.k = j2;
        this.l = str2;
        this.m = str3;
    }

    public static cbx a(cbx cbxVar, String str) {
        long j = cbxVar.a;
        String str2 = cbxVar.b;
        int i = cbxVar.c;
        int i2 = cbxVar.d;
        int i3 = cbxVar.e;
        int i4 = cbxVar.f;
        int i5 = cbxVar.g;
        int i6 = cbxVar.h;
        int i7 = cbxVar.i;
        byte[] bArr = cbxVar.j;
        long j2 = cbxVar.k;
        String str3 = cbxVar.l;
        str2.getClass();
        return new cbx(j, str2, i, i2, i3, i4, i5, i6, i7, bArr, j2, str3, str);
    }

    public final String b() {
        return this.l;
    }

    public final int c() {
        return this.i;
    }

    public final int d() {
        return this.h;
    }

    public final int e() {
        return this.g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cbx)) {
            return false;
        }
        cbx cbxVar = (cbx) obj;
        return this.a == cbxVar.a && Intrinsics.f(this.b, cbxVar.b) && this.c == cbxVar.c && this.d == cbxVar.d && this.e == cbxVar.e && this.f == cbxVar.f && this.g == cbxVar.g && this.h == cbxVar.h && this.i == cbxVar.i && Intrinsics.f(this.j, cbxVar.j) && this.k == cbxVar.k && Intrinsics.f(this.l, cbxVar.l) && Intrinsics.f(this.m, cbxVar.m);
    }

    public final long f() {
        return this.k;
    }

    public final byte[] g() {
        return this.j;
    }

    public final String h() {
        return this.m;
    }

    public final int hashCode() {
        int iA = d6e.a(this.i, d6e.a(this.h, d6e.a(this.g, d6e.a(this.f, d6e.a(this.e, d6e.a(this.d, d6e.a(this.c, fbu.a(Long.hashCode(this.a) * 31, 31, this.b), 31), 31), 31), 31), 31), 31), 31);
        byte[] bArr = this.j;
        int iB = u.b((iA + (bArr == null ? 0 : Arrays.hashCode(bArr))) * 31, 31, this.k);
        String str = this.l;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.m;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String i() {
        return this.b;
    }

    public final long j() {
        return this.a;
    }

    public final int k() {
        return this.f;
    }

    public final int l() {
        return this.c;
    }

    public final int m() {
        return this.d;
    }

    public final int n() {
        return this.e;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.b);
        sb.append(ServerSentEventKt.SPACE);
        sb.append(this.c);
        sb.append(ServerSentEventKt.SPACE);
        sb.append(this.d);
        fbu.r(this.e, this.f, ServerSentEventKt.SPACE, " - ", sb);
        return rr4.q(sb, " - ", this.g);
    }
}
