package defpackage;

import android.net.Uri;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class tuy {
    public static final Object p = new Object();
    public static final hqk q;
    public Object a = p;
    public hqk b = q;
    public Object c;
    public long d;
    public long e;
    public long f;
    public boolean g;
    public boolean h;
    public dqk i;
    public boolean j;
    public long k;
    public long l;
    public int m;
    public int n;
    public long o;

    static {
        s5d s5dVar = new s5d((byte) 1);
        new pv5();
        List list = Collections.EMPTY_LIST;
        ofg ofgVar = sfg.c;
        cqs cqsVar = cqs.f;
        cqk cqkVar = new cqk();
        fqk fqkVar = fqk.a;
        Uri uri = Uri.EMPTY;
        q = new hqk("androidx.media3.common.Timeline", new bqk(s5dVar), uri != null ? new eqk(uri, null, null, list, cqsVar, -9223372036854775807L) : null, new dqk(cqkVar), pqk.C, fqkVar);
        cy3.p(1, 2, 3, 4, 5);
        cy3.p(6, 7, 8, 9, 10);
        va20.L(11);
        va20.L(12);
        va20.L(13);
        va20.L(14);
    }

    public final boolean a() {
        return this.i != null;
    }

    public final void b(hqk hqkVar, Object obj, long j, long j2, long j3, boolean z, boolean z2, dqk dqkVar, long j4, long j5, long j6) {
        this.a = p;
        this.b = hqkVar != null ? hqkVar : q;
        if (hqkVar != null) {
            eqk eqkVar = hqkVar.b;
        }
        this.c = obj;
        this.d = j;
        this.e = j2;
        this.f = j3;
        this.g = z;
        this.h = z2;
        this.i = dqkVar;
        this.k = j4;
        this.l = j5;
        this.m = 0;
        this.n = 0;
        this.o = j6;
        this.j = false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !tuy.class.equals(obj.getClass())) {
            return false;
        }
        tuy tuyVar = (tuy) obj;
        return Objects.equals(this.a, tuyVar.a) && Objects.equals(this.b, tuyVar.b) && Objects.equals(this.c, tuyVar.c) && Objects.equals(this.i, tuyVar.i) && this.d == tuyVar.d && this.e == tuyVar.e && this.f == tuyVar.f && this.g == tuyVar.g && this.h == tuyVar.h && this.j == tuyVar.j && this.k == tuyVar.k && this.l == tuyVar.l && this.m == tuyVar.m && this.n == tuyVar.n && this.o == tuyVar.o;
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + ((this.a.hashCode() + 217) * 31)) * 31;
        Object obj = this.c;
        int iHashCode2 = (iHashCode + (obj == null ? 0 : obj.hashCode())) * 31;
        dqk dqkVar = this.i;
        int iHashCode3 = (iHashCode2 + (dqkVar != null ? dqkVar.hashCode() : 0)) * 31;
        long j = this.d;
        int i = (iHashCode3 + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.e;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.f;
        int i3 = (((((((i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + (this.g ? 1 : 0)) * 31) + (this.h ? 1 : 0)) * 31) + (this.j ? 1 : 0)) * 31;
        long j4 = this.k;
        int i4 = (i3 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
        long j5 = this.l;
        int i5 = (((((i4 + ((int) (j5 ^ (j5 >>> 32)))) * 31) + this.m) * 31) + this.n) * 31;
        long j6 = this.o;
        return i5 + ((int) (j6 ^ (j6 >>> 32)));
    }
}
