package defpackage;

import com.alltrails.invalid.localmunity.service.privacy.a;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class h50 {
    public final long a;
    public final long b;
    public final long c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;
    public final int j;
    public final k40 k;
    public final g50 l;
    public final a m;
    public final boolean n;
    public final String o;
    public final boolean p;
    public final boolean q;
    public final boolean r;
    public final boolean s;
    public final boolean t;

    public /* synthetic */ h50(long j, long j2, long j3, String str, String str2, String str3, String str4, String str5, String str6, int i, k40 k40Var, g50 g50Var, a aVar, boolean z, String str7, boolean z2, boolean z3, int i2) {
        this(j, j2, j3, str, str2, str3, str4, str5, str6, i, k40Var, g50Var, aVar, z, (i2 & 16384) != 0 ? null : str7, (32768 & i2) != 0 ? false : z2, (i2 & AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) != 0 ? false : z3);
    }

    public static h50 a(h50 h50Var, long j, long j2, String str, String str2, String str3, String str4, String str5, String str6, int i, k40 k40Var, g50 g50Var, a aVar, boolean z, boolean z2, int i2) {
        long j3 = (i2 & 1) != 0 ? h50Var.a : j;
        long j4 = (i2 & 2) != 0 ? h50Var.b : j2;
        long j5 = h50Var.c;
        String str7 = (i2 & 8) != 0 ? h50Var.d : str;
        String str8 = (i2 & 16) != 0 ? h50Var.e : str2;
        String str9 = (i2 & 32) != 0 ? h50Var.f : str3;
        String str10 = (i2 & 64) != 0 ? h50Var.g : str4;
        String str11 = (i2 & 128) != 0 ? h50Var.h : str5;
        String str12 = (i2 & 256) != 0 ? h50Var.i : str6;
        int i3 = (i2 & 512) != 0 ? h50Var.j : i;
        k40 k40Var2 = (i2 & 1024) != 0 ? h50Var.k : k40Var;
        g50 g50Var2 = (i2 & 2048) != 0 ? h50Var.l : g50Var;
        a aVar2 = (i2 & 4096) != 0 ? h50Var.m : aVar;
        boolean z3 = (i2 & 8192) != 0 ? h50Var.n : z;
        String str13 = h50Var.o;
        boolean z4 = (32768 & i2) != 0 ? h50Var.p : z2;
        boolean z5 = (i2 & AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) != 0 ? h50Var.q : true;
        h50Var.getClass();
        str7.getClass();
        k40Var2.getClass();
        return new h50(j3, j4, j5, str7, str8, str9, str10, str11, str12, i3, k40Var2, g50Var2, aVar2, z3, str13, z4, z5);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x003c  */
    /* JADX WARN: Code duplicated, block: B:32:0x0052  */
    /* JADX WARN: Code duplicated, block: B:42:0x0068  */
    /* JADX WARN: Code duplicated, block: B:52:0x007e  */
    /* JADX WARN: Code duplicated, block: B:62:0x0094  */
    /* JADX WARN: Code duplicated, block: B:86:0x00d4  */
    public final boolean equals(Object obj) {
        boolean zEquals;
        boolean zEquals2;
        boolean zEquals3;
        boolean zEquals4;
        boolean zEquals5;
        boolean zEquals6;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h50)) {
            return false;
        }
        h50 h50Var = (h50) obj;
        if (this.a != h50Var.a || !d50.b(this.b, h50Var.b) || this.c != h50Var.c || !Intrinsics.f(this.d, h50Var.d)) {
            return false;
        }
        String str = h50Var.e;
        String str2 = this.e;
        if (str2 == null) {
            if (str == null) {
                zEquals = true;
            } else {
                zEquals = false;
            }
        } else if (str == null) {
            zEquals = false;
        } else {
            zEquals = str2.equals(str);
        }
        if (!zEquals) {
            return false;
        }
        String str3 = h50Var.f;
        String str4 = this.f;
        if (str4 == null) {
            if (str3 == null) {
                zEquals2 = true;
            } else {
                zEquals2 = false;
            }
        } else if (str3 == null) {
            zEquals2 = false;
        } else {
            zEquals2 = str4.equals(str3);
        }
        if (!zEquals2) {
            return false;
        }
        String str5 = h50Var.g;
        String str6 = this.g;
        if (str6 == null) {
            if (str5 == null) {
                zEquals3 = true;
            } else {
                zEquals3 = false;
            }
        } else if (str5 == null) {
            zEquals3 = false;
        } else {
            zEquals3 = str6.equals(str5);
        }
        if (!zEquals3) {
            return false;
        }
        String str7 = h50Var.h;
        String str8 = this.h;
        if (str8 == null) {
            if (str7 == null) {
                zEquals4 = true;
            } else {
                zEquals4 = false;
            }
        } else if (str7 == null) {
            zEquals4 = false;
        } else {
            zEquals4 = str8.equals(str7);
        }
        if (!zEquals4) {
            return false;
        }
        String str9 = h50Var.i;
        String str10 = this.i;
        if (str10 == null) {
            if (str9 == null) {
                zEquals5 = true;
            } else {
                zEquals5 = false;
            }
        } else if (str9 == null) {
            zEquals5 = false;
        } else {
            zEquals5 = str10.equals(str9);
        }
        if (!zEquals5 || this.j != h50Var.j || !Intrinsics.f(this.k, h50Var.k) || this.l != h50Var.l || !Intrinsics.f(this.m, h50Var.m) || this.n != h50Var.n) {
            return false;
        }
        String str11 = h50Var.o;
        String str12 = this.o;
        if (str12 == null) {
            if (str11 == null) {
                zEquals6 = true;
            } else {
                zEquals6 = false;
            }
        } else if (str11 == null) {
            zEquals6 = false;
        } else {
            zEquals6 = str12.equals(str11);
        }
        return zEquals6 && this.p == h50Var.p && this.q == h50Var.q;
    }

    public final int hashCode() {
        int iA = fbu.a(u.b(u.b(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d);
        String str = this.e;
        int iHashCode = (iA + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.g;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.h;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.i;
        int iHashCode5 = (this.k.hashCode() + d6e.a(this.j, (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31, 31)) * 31;
        g50 g50Var = this.l;
        int iHashCode6 = (iHashCode5 + (g50Var == null ? 0 : g50Var.hashCode())) * 31;
        a aVar = this.m;
        int iB = jg3.b((iHashCode6 + (aVar == null ? 0 : aVar.hashCode())) * 31, 31, this.n);
        String str6 = this.o;
        return Boolean.hashCode(this.q) + jg3.b((iB + (str6 != null ? str6.hashCode() : 0)) * 31, 31, this.p);
    }

    public final String toString() {
        String strJ = d6e.j(this.a, "RowId(id=", ")");
        String strC = d50.c(this.b);
        String strJ2 = d6e.j(this.c, "MapLocalId(id=", ")");
        String strB = d6e.B("Name(value=", this.d, ")");
        String str = this.e;
        String strB2 = str == null ? "null" : d6e.B("NameLocale(value=", str, ")");
        String str2 = this.f;
        String strB3 = str2 == null ? "null" : d6e.B("NameOriginal(value=", str2, ")");
        String str3 = this.g;
        String strB4 = str3 == null ? "null" : d6e.B("Description(value=", str3, ")");
        String str4 = this.h;
        String strB5 = str4 == null ? "null" : d6e.B("DescriptionLocale(value=", str4, ")");
        String str5 = this.i;
        String strB6 = str5 == null ? "null" : d6e.B("DescriptionOriginal(value=", str5, ")");
        String strH = d6e.h(this.j, "Order(value=", ")");
        String str6 = this.o;
        String strB7 = str6 != null ? d6e.B("OriginallyCreatedAt(value=", str6, ")") : "null";
        StringBuilder sbW = rr4.w("Waypoint(localId=", strJ, ", canonicalId=", strC, ", mapLocalId=");
        rr4.B(sbW, strJ2, ", name=", strB, ", nameLocale=");
        rr4.B(sbW, strB2, ", nameOriginal=", strB3, ", description=");
        rr4.B(sbW, strB4, ", descriptionLocale=", strB5, ", descriptionOriginal=");
        rr4.B(sbW, strB6, ", order=", strH, ", location=");
        sbW.append(this.k);
        sbW.append(", waypointCategory=");
        sbW.append(this.l);
        sbW.append(", privacyLevel=");
        sbW.append(this.m);
        sbW.append(", isGlobal=");
        sbW.append(this.n);
        sbW.append(", originallyCreatedAt=");
        hza.j(strB7, ", markedForSync=", ", markedForDeletion=", sbW, this.p);
        return u.m(")", sbW, this.q);
    }

    public h50(long j, long j2, long j3, String str, String str2, String str3, String str4, String str5, String str6, int i, k40 k40Var, g50 g50Var, a aVar, boolean z, String str7, boolean z2, boolean z3) {
        str.getClass();
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.g = str4;
        this.h = str5;
        this.i = str6;
        this.j = i;
        this.k = k40Var;
        this.l = g50Var;
        this.m = aVar;
        this.n = z;
        this.o = str7;
        this.p = z2;
        this.q = z3;
        this.r = j > -1;
        this.s = j2 > -1;
        this.t = str7 != null;
    }
}
