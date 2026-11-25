package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import coil.memory.MemoryCache$Key;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class rcg {
    public final Integer A;
    public final Integer B;
    public final jt8 C;
    public final gq8 D;
    public final Context a;
    public final Object b;
    public final zdy c;
    public final qcg d;
    public final MemoryCache$Key e;
    public final String f;
    public final Bitmap.Config g;
    public final cyq h;
    public final List i;
    public final dp00 j;
    public final vkf k;
    public final f9y l;
    public final boolean m;
    public final boolean n;
    public final eu3 o;
    public final eu3 p;
    public final eu3 q;
    public final io6 r;
    public final io6 s;
    public final io6 t;
    public final io6 u;
    public final m7i v;
    public final rhw w;
    public final xtu x;
    public final l3p y;
    public final Integer z;

    public rcg(Context context, Object obj, zdy zdyVar, qcg qcgVar, MemoryCache$Key memoryCache$Key, String str, Bitmap.Config config, cyq cyqVar, List list, dp00 dp00Var, vkf vkfVar, f9y f9yVar, boolean z, boolean z2, eu3 eu3Var, eu3 eu3Var2, eu3 eu3Var3, io6 io6Var, io6 io6Var2, io6 io6Var3, io6 io6Var4, m7i m7iVar, rhw rhwVar, xtu xtuVar, l3p l3pVar, Integer num, Integer num2, Integer num3, jt8 jt8Var, gq8 gq8Var) {
        this.a = context;
        this.b = obj;
        this.c = zdyVar;
        this.d = qcgVar;
        this.e = memoryCache$Key;
        this.f = str;
        this.g = config;
        this.h = cyqVar;
        this.i = list;
        this.j = dp00Var;
        this.k = vkfVar;
        this.l = f9yVar;
        this.m = z;
        this.n = z2;
        this.o = eu3Var;
        this.p = eu3Var2;
        this.q = eu3Var3;
        this.r = io6Var;
        this.s = io6Var2;
        this.t = io6Var3;
        this.u = io6Var4;
        this.v = m7iVar;
        this.w = rhwVar;
        this.x = xtuVar;
        this.y = l3pVar;
        this.z = num;
        this.A = num2;
        this.B = num3;
        this.C = jt8Var;
        this.D = gq8Var;
    }

    public static pcg a(rcg rcgVar) {
        Context context = rcgVar.a;
        rcgVar.getClass();
        return new pcg(rcgVar, context);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rcg)) {
            return false;
        }
        rcg rcgVar = (rcg) obj;
        return Intrinsics.f(this.a, rcgVar.a) && this.b.equals(rcgVar.b) && Intrinsics.f(this.c, rcgVar.c) && Intrinsics.f(this.d, rcgVar.d) && Intrinsics.f(this.e, rcgVar.e) && Intrinsics.f(this.f, rcgVar.f) && this.g == rcgVar.g && this.h == rcgVar.h && Intrinsics.f(this.i, rcgVar.i) && Intrinsics.f(this.j, rcgVar.j) && Intrinsics.f(this.k, rcgVar.k) && this.l.equals(rcgVar.l) && this.m == rcgVar.m && this.n == rcgVar.n && this.o == rcgVar.o && this.p == rcgVar.p && this.q == rcgVar.q && Intrinsics.f(this.r, rcgVar.r) && Intrinsics.f(this.s, rcgVar.s) && Intrinsics.f(this.t, rcgVar.t) && Intrinsics.f(this.u, rcgVar.u) && Intrinsics.f(this.z, rcgVar.z) && Intrinsics.f(this.A, rcgVar.A) && Intrinsics.f(this.B, rcgVar.B) && Intrinsics.f(this.v, rcgVar.v) && this.w.equals(rcgVar.w) && this.x == rcgVar.x && this.y.equals(rcgVar.y) && this.C.equals(rcgVar.C) && Intrinsics.f(this.D, rcgVar.D);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        zdy zdyVar = this.c;
        int iHashCode2 = (iHashCode + (zdyVar != null ? zdyVar.hashCode() : 0)) * 31;
        qcg qcgVar = this.d;
        int iHashCode3 = (iHashCode2 + (qcgVar != null ? qcgVar.hashCode() : 0)) * 31;
        MemoryCache$Key memoryCache$Key = this.e;
        int iHashCode4 = (iHashCode3 + (memoryCache$Key != null ? memoryCache$Key.hashCode() : 0)) * 31;
        String str = this.f;
        int iA = yjx.a((this.x.hashCode() + ((this.w.hashCode() + ((this.v.hashCode() + ((this.u.hashCode() + ((this.t.hashCode() + ((this.s.hashCode() + ((this.r.hashCode() + ((this.q.hashCode() + ((this.p.hashCode() + ((this.o.hashCode() + jg3.b(jg3.b(jg3.b(jg3.b(yjx.a((((this.j.hashCode() + fbu.b((this.h.hashCode() + ((this.g.hashCode() + ((iHashCode4 + (str != null ? str.hashCode() : 0)) * 31)) * 961)) * 29791, 31, this.i)) * 31) + Arrays.hashCode(this.k.b)) * 31, 31, this.l.a), 31, true), 31, this.m), 31, this.n), 31, true)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31, 961, this.y.b);
        Integer num = this.z;
        int iHashCode5 = (iA + (num != null ? num.hashCode() : 0)) * 961;
        Integer num2 = this.A;
        int iHashCode6 = (iHashCode5 + (num2 != null ? num2.hashCode() : 0)) * 961;
        Integer num3 = this.B;
        return this.D.hashCode() + ((this.C.hashCode() + ((iHashCode6 + (num3 != null ? num3.hashCode() : 0)) * 961)) * 31);
    }
}
