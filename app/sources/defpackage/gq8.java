package defpackage;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class gq8 {
    public final io6 a;
    public final io6 b;
    public final io6 c;
    public final io6 d;
    public final dp00 e;
    public final cyq f;
    public final Bitmap.Config g;
    public final boolean h;
    public final boolean i;
    public final Drawable j;
    public final Drawable k;
    public final Drawable l;
    public final eu3 m;
    public final eu3 n;
    public final eu3 o;

    public gq8(io6 io6Var, io6 io6Var2, io6 io6Var3, io6 io6Var4, dp00 dp00Var, cyq cyqVar, Bitmap.Config config, boolean z, boolean z2, Drawable drawable, Drawable drawable2, Drawable drawable3, eu3 eu3Var, eu3 eu3Var2, eu3 eu3Var3) {
        this.a = io6Var;
        this.b = io6Var2;
        this.c = io6Var3;
        this.d = io6Var4;
        this.e = dp00Var;
        this.f = cyqVar;
        this.g = config;
        this.h = z;
        this.i = z2;
        this.j = drawable;
        this.k = drawable2;
        this.l = drawable3;
        this.m = eu3Var;
        this.n = eu3Var2;
        this.o = eu3Var3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gq8)) {
            return false;
        }
        gq8 gq8Var = (gq8) obj;
        return Intrinsics.f(this.a, gq8Var.a) && Intrinsics.f(this.b, gq8Var.b) && Intrinsics.f(this.c, gq8Var.c) && Intrinsics.f(this.d, gq8Var.d) && Intrinsics.f(this.e, gq8Var.e) && this.f == gq8Var.f && this.g == gq8Var.g && this.h == gq8Var.h && this.i == gq8Var.i && Intrinsics.f(this.j, gq8Var.j) && Intrinsics.f(this.k, gq8Var.k) && Intrinsics.f(this.l, gq8Var.l) && this.m == gq8Var.m && this.n == gq8Var.n && this.o == gq8Var.o;
    }

    public final int hashCode() {
        int iB = jg3.b(jg3.b((this.g.hashCode() + ((this.f.hashCode() + ((this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31, 31, this.h), 31, this.i);
        Drawable drawable = this.j;
        int iHashCode = (iB + (drawable != null ? drawable.hashCode() : 0)) * 31;
        Drawable drawable2 = this.k;
        int iHashCode2 = (iHashCode + (drawable2 != null ? drawable2.hashCode() : 0)) * 31;
        Drawable drawable3 = this.l;
        return this.o.hashCode() + ((this.n.hashCode() + ((this.m.hashCode() + ((iHashCode2 + (drawable3 != null ? drawable3.hashCode() : 0)) * 31)) * 31)) * 31);
    }
}
