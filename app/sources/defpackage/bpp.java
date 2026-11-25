package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class bpp {
    public static final bpp t;
    public final nfx a;
    public final nfx b;
    public final String c;
    public final Integer d;
    public final String e;
    public final String f;
    public final String g;
    public final Boolean h;
    public final Boolean i;
    public final String j;
    public final String k;
    public final List l;
    public final boolean m;
    public final List n;
    public final int o;
    public final int p;
    public final int q;
    public final List r;
    public final List s;

    static {
        y9a y9aVar = y9a.b;
        t = new bpp(null, null, null, null, null, null, null, null, null, null, null, y9aVar, false, y9aVar, 0, 0, 0, y9aVar, y9aVar);
    }

    public bpp(nfx nfxVar, nfx nfxVar2, String str, Integer num, String str2, String str3, String str4, Boolean bool, Boolean bool2, String str5, String str6, List list, boolean z, List list2, int i, int i2, int i3, List list3, List list4) {
        list.getClass();
        list2.getClass();
        list3.getClass();
        list4.getClass();
        this.a = nfxVar;
        this.b = nfxVar2;
        this.c = str;
        this.d = num;
        this.e = str2;
        this.f = str3;
        this.g = str4;
        this.h = bool;
        this.i = bool2;
        this.j = str5;
        this.k = str6;
        this.l = list;
        this.m = z;
        this.n = list2;
        this.o = i;
        this.p = i2;
        this.q = i3;
        this.r = list3;
        this.s = list4;
    }

    public final List a() {
        List list = this.n;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            oz4.w(arrayList, ((zop) it.next()).d);
        }
        return CollectionsKt.M0(CollectionsKt.P0(arrayList));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bpp)) {
            return false;
        }
        bpp bppVar = (bpp) obj;
        return Intrinsics.f(this.a, bppVar.a) && Intrinsics.f(this.b, bppVar.b) && Intrinsics.f(this.c, bppVar.c) && Intrinsics.f(this.d, bppVar.d) && Intrinsics.f(this.e, bppVar.e) && Intrinsics.f(this.f, bppVar.f) && Intrinsics.f(this.g, bppVar.g) && Intrinsics.f(this.h, bppVar.h) && Intrinsics.f(this.i, bppVar.i) && Intrinsics.f(this.j, bppVar.j) && Intrinsics.f(this.k, bppVar.k) && Intrinsics.f(this.l, bppVar.l) && this.m == bppVar.m && Intrinsics.f(this.n, bppVar.n) && this.o == bppVar.o && this.p == bppVar.p && this.q == bppVar.q && Intrinsics.f(this.r, bppVar.r) && Intrinsics.f(this.s, bppVar.s);
    }

    public final int hashCode() {
        nfx nfxVar = this.a;
        int iHashCode = (nfxVar == null ? 0 : nfxVar.hashCode()) * 31;
        nfx nfxVar2 = this.b;
        int iHashCode2 = (iHashCode + (nfxVar2 == null ? 0 : nfxVar2.hashCode())) * 31;
        String str = this.c;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.d;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.e;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.g;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Boolean bool = this.h;
        int iHashCode8 = (iHashCode7 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.i;
        int iHashCode9 = (iHashCode8 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str5 = this.j;
        int iHashCode10 = (iHashCode9 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.k;
        return this.s.hashCode() + fbu.b(d6e.a(this.q, d6e.a(this.p, d6e.a(this.o, fbu.b(jg3.b(fbu.b((iHashCode10 + (str6 != null ? str6.hashCode() : 0)) * 31, 31, this.l), 31, this.m), 31, this.n), 31), 31), 31), 31, this.r);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ParsedStyle(declaredRef=");
        sb.append(this.a);
        sb.append(", spriteRef=");
        sb.append(this.b);
        sb.append(", name=");
        h18.u(sb, this.c, ", specVersion=", this.d, ", created=");
        rr4.B(sb, this.e, ", modified=", this.f, ", visibility=");
        sb.append(this.g);
        sb.append(", isProtected=");
        sb.append(this.h);
        sb.append(", isDraft=");
        phd.m(sb, this.i, ", sprite=", this.j, ", glyphs=");
        yjx.w(sb, this.k, ", metadata=", this.l, ", isAutocomposite=");
        sb.append(this.m);
        sb.append(", sources=");
        sb.append(this.n);
        sb.append(", layerCount=");
        h18.o(this.o, this.p, ", hiddenLayerCount=", ", groupCount=", sb);
        sb.append(this.q);
        sb.append(", layerTypeCounts=");
        sb.append(this.r);
        sb.append(", sourceLayers=");
        return u.l(")", sb, this.s);
    }
}
