package defpackage;

import android.net.Uri;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ovf {
    public final String a;
    public final Uri b;
    public final Uri c;
    public final long d;
    public final long e;
    public final long f;
    public final long g;
    public final ArrayList h;
    public final boolean i;
    public final long j;
    public final long k;
    public final sfg l;
    public final sfg m;
    public final cqs n;
    public final boolean o;
    public final String p;
    public final String q;
    public final long r;
    public final long s;
    public final String t;

    public ovf(String str, Uri uri, Uri uri2, long j, long j2, long j3, long j4, ArrayList arrayList, boolean z, long j5, long j6, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, boolean z2, String str2, String str3, long j7, long j8, String str4) {
        ln1.w((uri == null || uri2 == null) && !(uri == null && uri2 == null));
        this.a = str;
        this.b = uri;
        this.c = uri2;
        this.d = j;
        this.e = j2;
        this.f = j3;
        this.g = j4;
        this.h = arrayList;
        this.i = z;
        this.j = j5;
        this.k = j6;
        this.l = sfg.u(arrayList2);
        this.m = sfg.u(arrayList3);
        this.n = sfg.B(new p((byte) 18), arrayList4);
        this.o = z2;
        this.p = str2;
        this.q = str3;
        this.r = j7;
        this.s = j8;
        this.t = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ovf)) {
            return false;
        }
        ovf ovfVar = (ovf) obj;
        return this.d == ovfVar.d && this.e == ovfVar.e && this.f == ovfVar.f && this.g == ovfVar.g && this.i == ovfVar.i && this.j == ovfVar.j && this.k == ovfVar.k && this.o == ovfVar.o && this.r == ovfVar.r && this.s == ovfVar.s && this.a.equals(ovfVar.a) && Objects.equals(this.b, ovfVar.b) && Objects.equals(this.c, ovfVar.c) && this.h.equals(ovfVar.h) && Objects.equals(this.l, ovfVar.l) && Objects.equals(this.m, ovfVar.m) && Objects.equals(this.n, ovfVar.n) && Objects.equals(this.p, ovfVar.p) && Objects.equals(this.q, ovfVar.q) && Objects.equals(this.t, ovfVar.t);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c, Long.valueOf(this.d), Long.valueOf(this.e), Long.valueOf(this.f), Long.valueOf(this.g), this.h, Boolean.valueOf(this.i), Long.valueOf(this.j), Long.valueOf(this.k), this.l, this.m, this.n, Boolean.valueOf(this.o), this.p, this.q, Long.valueOf(this.r), Long.valueOf(this.s), this.t);
    }
}
