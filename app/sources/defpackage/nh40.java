package defpackage;

import android.net.Uri;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class nh40 {
    public static final Object m = new Object();
    public static final o040 n;
    public Object a = m;
    public o040 b = n;
    public long c;
    public long d;
    public long e;
    public boolean f;
    public boolean g;
    public ex30 h;
    public boolean i;
    public long j;
    public int k;
    public int l;

    static {
        m160 m160Var = o160.c;
        g260 g260Var = g260.f;
        List list = Collections.EMPTY_LIST;
        g260 g260Var2 = g260.f;
        ez30 ez30Var = ez30.a;
        Uri uri = Uri.EMPTY;
        n = new o040("androidx.media3.common.Timeline", new av30(), uri != null ? new vx30(uri, g260Var2) : null, new ex30(), b340.B);
        int i = vi50.a;
        Integer.toString(1, 36);
        Integer.toString(2, 36);
        Integer.toString(3, 36);
        Integer.toString(4, 36);
        Integer.toString(5, 36);
        Integer.toString(6, 36);
        Integer.toString(7, 36);
        Integer.toString(8, 36);
        Integer.toString(9, 36);
        Integer.toString(10, 36);
        Integer.toString(11, 36);
        Integer.toString(12, 36);
        Integer.toString(13, 36);
    }

    public final void a(o040 o040Var, boolean z, boolean z2, ex30 ex30Var, long j) {
        this.a = m;
        if (o040Var == null) {
            o040Var = n;
        }
        this.b = o040Var;
        this.c = -9223372036854775807L;
        this.d = -9223372036854775807L;
        this.e = -9223372036854775807L;
        this.f = z;
        this.g = z2;
        this.h = ex30Var;
        this.j = j;
        this.k = 0;
        this.l = 0;
        this.i = false;
    }

    public final boolean b() {
        return this.h != null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !nh40.class.equals(obj.getClass())) {
            return false;
        }
        nh40 nh40Var = (nh40) obj;
        Object obj2 = this.a;
        Object obj3 = nh40Var.a;
        int i = vi50.a;
        return Objects.equals(obj2, obj3) && Objects.equals(this.b, nh40Var.b) && Objects.equals(this.h, nh40Var.h) && this.c == nh40Var.c && this.d == nh40Var.d && this.e == nh40Var.e && this.f == nh40Var.f && this.g == nh40Var.g && this.i == nh40Var.i && this.j == nh40Var.j && this.k == nh40Var.k && this.l == nh40Var.l;
    }

    public final int hashCode() {
        int iHashCode = ((this.a.hashCode() + 217) * 31) + this.b.hashCode();
        ex30 ex30Var = this.h;
        int iHashCode2 = ((iHashCode * 961) + (ex30Var == null ? 0 : ex30Var.hashCode())) * 31;
        long j = this.c;
        int i = (iHashCode2 + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.d;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.e;
        int i3 = ((((((i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + (this.f ? 1 : 0)) * 31) + (this.g ? 1 : 0)) * 31) + (this.i ? 1 : 0);
        long j4 = this.j;
        return ((((((i3 * 961) + ((int) (j4 ^ (j4 >>> 32)))) * 31) + this.k) * 31) + this.l) * 31;
    }
}
