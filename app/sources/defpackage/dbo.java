package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class dbo {
    public final Context a;
    public final Bitmap.Config b;
    public final ColorSpace c;
    public final dhw d;
    public final xtu e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final String i;
    public final vkf j;
    public final f9y k;
    public final l3p l;
    public final eu3 m;
    public final eu3 n;
    public final eu3 o;

    public dbo(Context context, Bitmap.Config config, ColorSpace colorSpace, dhw dhwVar, xtu xtuVar, boolean z, boolean z2, boolean z3, String str, vkf vkfVar, f9y f9yVar, l3p l3pVar, eu3 eu3Var, eu3 eu3Var2, eu3 eu3Var3) {
        this.a = context;
        this.b = config;
        this.c = colorSpace;
        this.d = dhwVar;
        this.e = xtuVar;
        this.f = z;
        this.g = z2;
        this.h = z3;
        this.i = str;
        this.j = vkfVar;
        this.k = f9yVar;
        this.l = l3pVar;
        this.m = eu3Var;
        this.n = eu3Var2;
        this.o = eu3Var3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dbo)) {
            return false;
        }
        dbo dboVar = (dbo) obj;
        return Intrinsics.f(this.a, dboVar.a) && this.b == dboVar.b && Intrinsics.f(this.c, dboVar.c) && Intrinsics.f(this.d, dboVar.d) && this.e == dboVar.e && this.f == dboVar.f && this.g == dboVar.g && this.h == dboVar.h && Intrinsics.f(this.i, dboVar.i) && Intrinsics.f(this.j, dboVar.j) && Intrinsics.f(this.k, dboVar.k) && Intrinsics.f(this.l, dboVar.l) && this.m == dboVar.m && this.n == dboVar.n && this.o == dboVar.o;
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        ColorSpace colorSpace = this.c;
        int iB = jg3.b(jg3.b(jg3.b((this.e.hashCode() + ((this.d.hashCode() + ((iHashCode + (colorSpace != null ? colorSpace.hashCode() : 0)) * 31)) * 31)) * 31, 31, this.f), 31, this.g), 31, this.h);
        String str = this.i;
        return this.o.hashCode() + ((this.n.hashCode() + ((this.m.hashCode() + yjx.a(yjx.a((((iB + (str != null ? str.hashCode() : 0)) * 31) + Arrays.hashCode(this.j.b)) * 31, 31, this.k.a), 31, this.l.b)) * 31)) * 31);
    }
}
