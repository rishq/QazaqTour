package defpackage;

import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class b340 {
    public static final b340 B;
    public final o160 A;
    public final CharSequence a;
    public final CharSequence b;
    public final CharSequence c;
    public final CharSequence d;
    public final CharSequence e;
    public final byte[] f;
    public final Integer g;
    public final Integer h;
    public final Integer i;
    public final Integer j;
    public final Boolean k;
    public final Integer l;
    public final Integer m;
    public final Integer n;
    public final Integer o;
    public final Integer p;
    public final Integer q;
    public final Integer r;
    public final CharSequence s;
    public final CharSequence t;
    public final CharSequence u;
    public final Integer v;
    public final Integer w;
    public final CharSequence x;
    public final CharSequence y;
    public final Integer z;

    static {
        p18 p18Var = new p18();
        m160 m160Var = o160.c;
        p18Var.B = g260.f;
        B = new b340(p18Var);
        int i = vi50.a;
        Integer.toString(0, 36);
        Integer.toString(1, 36);
        Integer.toString(2, 36);
        Integer.toString(3, 36);
        Integer.toString(4, 36);
        Integer.toString(5, 36);
        Integer.toString(6, 36);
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
        Integer.toString(1000, 36);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0030  */
    public b340(p18 p18Var) {
        Boolean boolValueOf = (Boolean) p18Var.l;
        Integer numValueOf = (Integer) p18Var.k;
        Integer numValueOf2 = (Integer) p18Var.A;
        int i = 1;
        int i2 = 0;
        if (boolValueOf != null) {
            if (!boolValueOf.booleanValue()) {
                numValueOf = -1;
            } else if (numValueOf == null || numValueOf.intValue() == -1) {
                if (numValueOf2 != null) {
                    switch (numValueOf2.intValue()) {
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                        case 7:
                        case 8:
                        case 9:
                        case 10:
                        case 11:
                        case 12:
                        case 13:
                        case 14:
                        case 15:
                        case 16:
                        case 17:
                        case 18:
                        case 19:
                            break;
                        case 20:
                        default:
                            i = 0;
                            break;
                        case 21:
                            i = 2;
                            break;
                        case 22:
                            i = 3;
                            break;
                        case 23:
                            i = 4;
                            break;
                        case 24:
                            i = 5;
                            break;
                        case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                            i = 6;
                            break;
                    }
                } else {
                    i = 0;
                }
                numValueOf = Integer.valueOf(i);
            }
        } else if (numValueOf != null) {
            boolean z = numValueOf.intValue() != -1;
            boolValueOf = Boolean.valueOf(z);
            if (z && numValueOf2 == null) {
                switch (numValueOf.intValue()) {
                    case 1:
                        break;
                    case 2:
                        i2 = 21;
                        break;
                    case 3:
                        i2 = 22;
                        break;
                    case 4:
                        i2 = 23;
                        break;
                    case 5:
                        i2 = 24;
                        break;
                    case 6:
                        i2 = 25;
                        break;
                    default:
                        i2 = 20;
                        break;
                }
                numValueOf2 = Integer.valueOf(i2);
            }
        } else {
            numValueOf = null;
        }
        this.a = (CharSequence) p18Var.c;
        this.b = (CharSequence) p18Var.r;
        this.c = (CharSequence) p18Var.d;
        this.d = (CharSequence) p18Var.e;
        this.e = (CharSequence) p18Var.f;
        this.f = (byte[]) p18Var.g;
        this.g = (Integer) p18Var.h;
        this.h = (Integer) p18Var.i;
        this.i = (Integer) p18Var.j;
        this.j = numValueOf;
        this.k = boolValueOf;
        Integer num = (Integer) p18Var.m;
        this.l = num;
        this.m = num;
        this.n = (Integer) p18Var.n;
        this.o = (Integer) p18Var.o;
        this.p = (Integer) p18Var.p;
        this.q = (Integer) p18Var.q;
        this.r = (Integer) p18Var.s;
        this.s = (CharSequence) p18Var.t;
        this.t = (CharSequence) p18Var.u;
        this.u = (CharSequence) p18Var.v;
        this.v = (Integer) p18Var.w;
        this.w = (Integer) p18Var.x;
        this.x = (CharSequence) p18Var.y;
        this.y = (CharSequence) p18Var.z;
        this.z = numValueOf2;
        this.A = (o160) p18Var.B;
    }

    public final p18 a() {
        p18 p18Var = new p18();
        p18Var.c = this.a;
        p18Var.r = this.b;
        p18Var.d = this.c;
        p18Var.e = this.d;
        p18Var.f = this.e;
        p18Var.g = this.f;
        p18Var.h = this.g;
        p18Var.i = this.h;
        p18Var.j = this.i;
        p18Var.k = this.j;
        p18Var.l = this.k;
        p18Var.m = this.m;
        p18Var.n = this.n;
        p18Var.o = this.o;
        p18Var.p = this.p;
        p18Var.q = this.q;
        p18Var.s = this.r;
        p18Var.t = this.s;
        p18Var.u = this.t;
        p18Var.v = this.u;
        p18Var.w = this.v;
        p18Var.x = this.w;
        p18Var.y = this.x;
        p18Var.z = this.y;
        p18Var.A = this.z;
        p18Var.B = this.A;
        return p18Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && b340.class == obj.getClass()) {
            b340 b340Var = (b340) obj;
            CharSequence charSequence = b340Var.a;
            int i = vi50.a;
            if (Objects.equals(this.a, charSequence) && Objects.equals(this.b, b340Var.b) && Objects.equals(this.c, b340Var.c) && Objects.equals(this.d, b340Var.d) && Objects.equals(this.e, b340Var.e) && Arrays.equals(this.f, b340Var.f) && Objects.equals(this.g, b340Var.g) && Objects.equals(this.h, b340Var.h) && Objects.equals(this.i, b340Var.i) && Objects.equals(this.j, b340Var.j) && Objects.equals(this.k, b340Var.k) && Objects.equals(this.m, b340Var.m) && Objects.equals(this.n, b340Var.n) && Objects.equals(this.o, b340Var.o) && Objects.equals(this.p, b340Var.p) && Objects.equals(this.q, b340Var.q) && Objects.equals(this.r, b340Var.r) && Objects.equals(this.s, b340Var.s) && Objects.equals(this.t, b340Var.t) && Objects.equals(this.u, b340Var.u) && Objects.equals(this.v, b340Var.v) && Objects.equals(this.w, b340Var.w) && Objects.equals(this.x, b340Var.x) && Objects.equals(this.y, b340Var.y) && Objects.equals(this.z, b340Var.z) && Objects.equals(this.A, b340Var.A)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, null, null, this.e, null, null, null, Integer.valueOf(Arrays.hashCode(this.f)), this.g, null, this.h, this.i, this.j, this.k, null, this.m, this.n, this.o, this.p, this.q, this.r, this.s, this.t, this.u, this.v, this.w, this.x, null, this.y, this.z, Boolean.TRUE, this.A});
    }
}
