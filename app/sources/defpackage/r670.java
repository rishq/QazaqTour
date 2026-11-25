package defpackage;

import android.text.TextUtils;
import com.google.android.gms.internal.ads.zzs;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class r670 {
    public static final /* synthetic */ int L = 0;
    public final ur60 A;
    public final int B;
    public final int C;
    public final int D;
    public final int E;
    public final int F;
    public final int G;
    public final int H;
    public final int I;
    public final int J;
    public int K;
    public final String a;
    public final String b;
    public final o160 c;
    public final String d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final String j;
    public final f440 k;
    public final String l;
    public final String m;
    public final int n;
    public final int o;
    public final List p;
    public final zzs q;
    public final long r;
    public final boolean s;
    public final int t;
    public final int u;
    public final float v;
    public final int w;
    public final float x;
    public final byte[] y;
    public final int z;

    static {
        new r670(new r570());
        int i = vi50.a;
        Integer.toString(0, 36);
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
        Integer.toString(14, 36);
        Integer.toString(15, 36);
        Integer.toString(16, 36);
        Integer.toString(17, 36);
        Integer.toString(18, 36);
        Integer.toString(19, 36);
        Integer.toString(20, 36);
        Integer.toString(21, 36);
        Integer.toString(22, 36);
        Integer.toString(23, 36);
        Integer.toString(24, 36);
        Integer.toString(25, 36);
        Integer.toString(26, 36);
        Integer.toString(27, 36);
        Integer.toString(28, 36);
        Integer.toString(29, 36);
        Integer.toString(30, 36);
        Integer.toString(31, 36);
        Integer.toString(32, 36);
        Integer.toString(33, 36);
        Integer.toString(34, 36);
    }

    public r670(r570 r570Var) {
        boolean z;
        String str;
        this.a = r570Var.a;
        String strA = vi50.a(r570Var.d);
        this.d = strA;
        if (r570Var.c.isEmpty() && r570Var.b != null) {
            this.c = o160.v(new mr30(strA, r570Var.b));
            this.b = r570Var.b;
        } else if (r570Var.c.isEmpty() || r570Var.b != null) {
            if (!r570Var.c.isEmpty() || r570Var.b != null) {
                int i = 0;
                while (true) {
                    if (i >= r570Var.c.size()) {
                        z = false;
                        break;
                    } else {
                        if (((mr30) r570Var.c.get(i)).b.equals(r570Var.b)) {
                            z = true;
                            break;
                        }
                        i++;
                    }
                }
            } else {
                z = true;
                break;
            }
            i150.f(z);
            this.c = r570Var.c;
            this.b = r570Var.b;
        } else {
            o160 o160Var = r570Var.c;
            this.c = o160Var;
            Iterator it = o160Var.iterator();
            while (true) {
                m160 m160Var = (m160) it;
                if (!m160Var.hasNext()) {
                    str = ((mr30) o160Var.get(0)).b;
                    break;
                }
                mr30 mr30Var = (mr30) m160Var.next();
                if (TextUtils.equals(mr30Var.a, strA)) {
                    str = mr30Var.b;
                    break;
                }
            }
            this.b = str;
        }
        this.e = r570Var.e;
        this.f = r570Var.f;
        int i2 = r570Var.g;
        this.g = i2;
        int i3 = r570Var.h;
        this.h = i3;
        this.i = i3 != -1 ? i3 : i2;
        this.j = r570Var.i;
        this.k = r570Var.j;
        this.l = r570Var.k;
        this.m = r570Var.l;
        this.n = r570Var.m;
        this.o = r570Var.n;
        List list = r570Var.o;
        this.p = list == null ? Collections.EMPTY_LIST : list;
        zzs zzsVar = r570Var.p;
        this.q = zzsVar;
        this.r = r570Var.q;
        this.s = r570Var.r;
        this.t = r570Var.s;
        this.u = r570Var.t;
        this.v = r570Var.u;
        int i4 = r570Var.v;
        this.w = i4 == -1 ? 0 : i4;
        float f = r570Var.w;
        this.x = f == -1.0f ? 1.0f : f;
        this.y = r570Var.x;
        this.z = r570Var.y;
        this.A = r570Var.z;
        this.B = r570Var.A;
        this.C = r570Var.B;
        this.D = r570Var.C;
        this.E = r570Var.D;
        int i5 = r570Var.E;
        this.F = i5 == -1 ? 0 : i5;
        int i6 = r570Var.F;
        this.G = i6 != -1 ? i6 : 0;
        this.H = r570Var.G;
        this.I = r570Var.H;
        int i7 = r570Var.I;
        if (i7 != 0 || zzsVar == null) {
            this.J = i7;
        } else {
            this.J = 1;
        }
    }

    public final r570 a() {
        return new r570(this);
    }

    public final boolean b(r670 r670Var) {
        List list = this.p;
        if (list.size() != r670Var.p.size()) {
            return false;
        }
        for (int i = 0; i < list.size(); i++) {
            if (!Arrays.equals((byte[]) list.get(i), (byte[]) r670Var.p.get(i))) {
                return false;
            }
        }
        return true;
    }

    public final boolean equals(Object obj) {
        int i;
        if (this == obj) {
            return true;
        }
        if (obj == null || r670.class != obj.getClass()) {
            return false;
        }
        r670 r670Var = (r670) obj;
        int i2 = this.K;
        return (i2 == 0 || (i = r670Var.K) == 0 || i2 == i) && this.e == r670Var.e && this.f == r670Var.f && this.g == r670Var.g && this.h == r670Var.h && this.n == r670Var.n && this.r == r670Var.r && this.t == r670Var.t && this.u == r670Var.u && this.w == r670Var.w && this.z == r670Var.z && this.B == r670Var.B && this.C == r670Var.C && this.D == r670Var.D && this.E == r670Var.E && this.F == r670Var.F && this.G == r670Var.G && this.H == r670Var.H && this.J == r670Var.J && Float.compare(this.v, r670Var.v) == 0 && Float.compare(this.x, r670Var.x) == 0 && Objects.equals(this.a, r670Var.a) && Objects.equals(this.b, r670Var.b) && this.c.equals(r670Var.c) && Objects.equals(this.j, r670Var.j) && Objects.equals(this.l, r670Var.l) && Objects.equals(this.m, r670Var.m) && Objects.equals(this.d, r670Var.d) && Arrays.equals(this.y, r670Var.y) && Objects.equals(this.k, r670Var.k) && Objects.equals(this.A, r670Var.A) && Objects.equals(this.q, r670Var.q) && b(r670Var);
    }

    public final int hashCode() {
        int i = this.K;
        if (i != 0) {
            return i;
        }
        String str = this.a;
        int iHashCode = str == null ? 0 : str.hashCode();
        String str2 = this.b;
        int iHashCode2 = this.c.hashCode() + ((((iHashCode + 527) * 31) + (str2 == null ? 0 : str2.hashCode())) * 31);
        String str3 = this.d;
        int iHashCode3 = ((((((((((iHashCode2 * 31) + (str3 == null ? 0 : str3.hashCode())) * 31) + this.e) * 31) + this.f) * 961) + this.g) * 31) + this.h) * 31;
        String str4 = this.j;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        f440 f440Var = this.k;
        int iHashCode5 = iHashCode4 + (f440Var == null ? 0 : f440Var.hashCode());
        String str5 = this.l;
        int iHashCode6 = ((iHashCode5 * 961) + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.m;
        int iFloatToIntBits = ((((((((((((((((((((((Float.floatToIntBits(this.x) + ((((Float.floatToIntBits(this.v) + ((((((((((iHashCode6 + (str6 != null ? str6.hashCode() : 0)) * 31) + this.n) * 31) + ((int) this.r)) * 31) + this.t) * 31) + this.u) * 31)) * 31) + this.w) * 31)) * 31) + this.z) * 31) + this.B) * 31) + this.C) * 31) + this.D) * 31) + this.E) * 31) + this.F) * 31) + this.G) * 31) + this.H) * 31) - 1) * 31) - 1) * 31) + this.J;
        this.K = iFloatToIntBits;
        return iFloatToIntBits;
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.A);
        StringBuilder sb = new StringBuilder("Format(");
        sb.append(this.a);
        sb.append(", ");
        sb.append(this.b);
        sb.append(", ");
        sb.append(this.l);
        sb.append(", ");
        sb.append(this.m);
        sb.append(", ");
        sb.append(this.j);
        sb.append(", ");
        sb.append(this.i);
        sb.append(", ");
        sb.append(this.d);
        sb.append(", [");
        sb.append(this.t);
        sb.append(", ");
        sb.append(this.u);
        sb.append(", ");
        sb.append(this.v);
        sb.append(", ");
        sb.append(strValueOf);
        sb.append("], [");
        sb.append(this.C);
        sb.append(", ");
        return d6e.q(sb, "])", this.D);
    }
}
