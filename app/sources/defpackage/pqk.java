package defpackage;

import android.text.TextUtils;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class pqk {
    public static final pqk C;
    public final Integer A;
    public final sfg B;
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
    public final CharSequence v;
    public final Integer w;
    public final Integer x;
    public final CharSequence y;
    public final CharSequence z;

    static {
        s18 s18Var = new s18();
        ofg ofgVar = sfg.c;
        s18Var.C = cqs.f;
        C = new pqk(s18Var);
        cy3.p(0, 1, 2, 3, 4);
        cy3.p(5, 6, 8, 9, 10);
        cy3.p(11, 12, 13, 14, 15);
        cy3.p(16, 17, 18, 19, 20);
        cy3.p(21, 22, 23, 24, 25);
        cy3.p(26, 27, 28, 29, 30);
        cy3.p(31, 32, 33, 34, 35);
        va20.L(1000);
    }

    public pqk(s18 s18Var) {
        Boolean boolValueOf = (Boolean) s18Var.m;
        Integer numValueOf = (Integer) s18Var.l;
        Integer numValueOf2 = (Integer) s18Var.B;
        int i = 1;
        int i2 = 0;
        int i3 = 0;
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
                        case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
                        case 32:
                        case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
                        case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
                        case ct10.FEATUREENTITLEMENTS_FIELD_NUMBER /* 35 */:
                            break;
                        case 20:
                        case ct10.CITYID_FIELD_NUMBER /* 26 */:
                        case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                        case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                        case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                        case 30:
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
                    i3 = i;
                }
                numValueOf = Integer.valueOf(i3);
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
        }
        this.a = (CharSequence) s18Var.c;
        this.b = (CharSequence) s18Var.d;
        this.c = (CharSequence) s18Var.e;
        this.d = (CharSequence) s18Var.f;
        this.e = (CharSequence) s18Var.g;
        this.f = (byte[]) s18Var.h;
        this.g = (Integer) s18Var.i;
        this.h = (Integer) s18Var.j;
        this.i = (Integer) s18Var.k;
        this.j = numValueOf;
        this.k = boolValueOf;
        Integer num = (Integer) s18Var.n;
        this.l = num;
        this.m = num;
        this.n = (Integer) s18Var.o;
        this.o = (Integer) s18Var.p;
        this.p = (Integer) s18Var.q;
        this.q = (Integer) s18Var.r;
        this.r = (Integer) s18Var.s;
        this.s = (CharSequence) s18Var.t;
        this.t = (CharSequence) s18Var.u;
        this.u = (CharSequence) s18Var.v;
        this.v = (CharSequence) s18Var.w;
        this.w = (Integer) s18Var.x;
        this.x = (Integer) s18Var.y;
        this.y = (CharSequence) s18Var.z;
        this.z = (CharSequence) s18Var.A;
        this.A = numValueOf2;
        this.B = (sfg) s18Var.C;
    }

    public final s18 a() {
        s18 s18Var = new s18();
        s18Var.c = this.a;
        s18Var.d = this.b;
        s18Var.e = this.c;
        s18Var.f = this.d;
        s18Var.g = this.e;
        s18Var.h = this.f;
        s18Var.i = this.g;
        s18Var.j = this.h;
        s18Var.k = this.i;
        s18Var.l = this.j;
        s18Var.m = this.k;
        s18Var.n = this.m;
        s18Var.o = this.n;
        s18Var.p = this.o;
        s18Var.q = this.p;
        s18Var.r = this.q;
        s18Var.s = this.r;
        s18Var.t = this.s;
        s18Var.u = this.t;
        s18Var.v = this.u;
        s18Var.x = this.w;
        s18Var.w = this.v;
        s18Var.y = this.x;
        s18Var.z = this.y;
        s18Var.A = this.z;
        s18Var.B = this.A;
        s18Var.C = this.B;
        return s18Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || pqk.class != obj.getClass()) {
            return false;
        }
        pqk pqkVar = (pqk) obj;
        return TextUtils.equals(this.a, pqkVar.a) && TextUtils.equals(this.b, pqkVar.b) && TextUtils.equals(this.c, pqkVar.c) && TextUtils.equals(this.d, pqkVar.d) && TextUtils.equals(null, null) && TextUtils.equals(null, null) && TextUtils.equals(this.e, pqkVar.e) && Arrays.equals(this.f, pqkVar.f) && Objects.equals(this.g, pqkVar.g) && Objects.equals(this.h, pqkVar.h) && Objects.equals(this.i, pqkVar.i) && Objects.equals(this.j, pqkVar.j) && Objects.equals(this.k, pqkVar.k) && Objects.equals(this.m, pqkVar.m) && Objects.equals(this.n, pqkVar.n) && Objects.equals(this.o, pqkVar.o) && Objects.equals(this.p, pqkVar.p) && Objects.equals(this.q, pqkVar.q) && Objects.equals(this.r, pqkVar.r) && TextUtils.equals(this.s, pqkVar.s) && TextUtils.equals(this.t, pqkVar.t) && TextUtils.equals(this.u, pqkVar.u) && TextUtils.equals(this.v, pqkVar.v) && Objects.equals(this.w, pqkVar.w) && Objects.equals(this.x, pqkVar.x) && TextUtils.equals(this.y, pqkVar.y) && TextUtils.equals(null, null) && TextUtils.equals(this.z, pqkVar.z) && Objects.equals(this.A, pqkVar.A) && Objects.equals(this.B, pqkVar.B);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c, this.d, null, null, this.e, null, null, null, Integer.valueOf(Arrays.hashCode(this.f)), this.g, null, this.h, this.i, this.j, this.k, null, this.m, this.n, this.o, this.p, this.q, this.r, this.s, this.t, this.u, this.v, this.w, this.x, this.y, null, this.z, this.A, true, this.B);
    }
}
