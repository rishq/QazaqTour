package defpackage;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class yhz {
    public final long a;
    public final Double b;
    public final String c;
    public final cpy d;
    public final cpy e;
    public final sf9 f;
    public final String g;
    public final boolean h;
    public final long i;
    public final c6x j;
    public final boolean k;
    public final boolean l;
    public final boolean m;
    public final String n;
    public final boolean o;

    public /* synthetic */ yhz(long j, Double d, String str, cpy cpyVar, cpy cpyVar2, sf9 sf9Var, String str2, boolean z, long j2, c6x c6xVar, boolean z2, boolean z3, String str3, int i) {
        this(j, d, str, cpyVar, cpyVar2, sf9Var, str2, z, j2, c6xVar, (i & 1024) != 0 ? true : z2, (i & 2048) != 0 ? true : z3, (i & 4096) == 0, (i & 8192) != 0 ? null : str3, false);
    }

    public static yhz a(yhz yhzVar, String str, boolean z, vhl vhlVar, boolean z2, int i) {
        long j = yhzVar.a;
        Double d = yhzVar.b;
        String str2 = (i & 4) != 0 ? yhzVar.c : "Mount Storm King";
        cpy cpyVar = yhzVar.d;
        cpy cpyVar2 = yhzVar.e;
        sf9 sf9Var = yhzVar.f;
        String str3 = (i & 64) != 0 ? yhzVar.g : str;
        boolean z3 = (i & 128) != 0 ? yhzVar.h : z;
        long j2 = yhzVar.i;
        c6x c6xVar = (i & 512) != 0 ? yhzVar.j : vhlVar;
        boolean z4 = (i & 1024) != 0 ? yhzVar.k : false;
        boolean z5 = yhzVar.l;
        boolean z6 = z3;
        c6x c6xVar2 = c6xVar;
        boolean z7 = z4;
        boolean z8 = yhzVar.m;
        String str4 = yhzVar.n;
        boolean z9 = (i & 16384) != 0 ? yhzVar.o : z2;
        yhzVar.getClass();
        str2.getClass();
        cpyVar.getClass();
        cpyVar2.getClass();
        c6xVar2.getClass();
        return new yhz(j, d, str2, cpyVar, cpyVar2, sf9Var, str3, z6, j2, c6xVar2, z7, z5, z8, str4, z9);
    }

    public final String b(rk5 rk5Var) {
        ri1 ri1Var = ri1.a;
        Context context = (Context) ((wce) rk5Var).n(AndroidCompositionLocals_androidKt.b);
        ri1Var.getClass();
        return new oeg(ri1.a(context), d6e.j(this.a, "trails/", "/profile_photo"), beg.c, tdg.b, null, false, null, false, false, null, null, null, null, null, null, 65520).p;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yhz)) {
            return false;
        }
        yhz yhzVar = (yhz) obj;
        return v30.b(this.a, yhzVar.a) && Intrinsics.f(this.b, yhzVar.b) && Intrinsics.f(this.c, yhzVar.c) && Intrinsics.f(this.d, yhzVar.d) && Intrinsics.f(this.e, yhzVar.e) && this.f == yhzVar.f && Intrinsics.f(this.g, yhzVar.g) && this.h == yhzVar.h && this.i == yhzVar.i && Intrinsics.f(this.j, yhzVar.j) && this.k == yhzVar.k && this.l == yhzVar.l && this.m == yhzVar.m && Intrinsics.f(this.n, yhzVar.n) && this.o == yhzVar.o;
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.a) * 31;
        Double d = this.b;
        int iB = rr4.b(this.e, rr4.b(this.d, fbu.a((iHashCode + (d == null ? 0 : d.hashCode())) * 31, 31, this.c), 31), 31);
        sf9 sf9Var = this.f;
        int iHashCode2 = (iB + (sf9Var == null ? 0 : sf9Var.hashCode())) * 31;
        String str = this.g;
        int iB2 = jg3.b(jg3.b(jg3.b((this.j.hashCode() + u.b(jg3.b((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31, 31, this.h), 31, this.i)) * 31, 31, this.k), 31, this.l), 31, this.m);
        String str2 = this.n;
        return Boolean.hashCode(this.o) + ((iB2 + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        String strD = v30.d(this.a);
        StringBuilder sb = new StringBuilder("TrailCardListItemViewState(trailId=");
        sb.append(strD);
        sb.append(", rating=");
        sb.append(this.b);
        sb.append(", title=");
        sb.append(this.c);
        sb.append(", length=");
        sb.append(this.d);
        sb.append(", difficulty=");
        sb.append(this.e);
        sb.append(", difficultyIcon=");
        sb.append(this.f);
        sb.append(", imgUrl=");
        hza.j(this.g, ", isSaved=", ", mapId=", sb, this.h);
        sb.append(this.i);
        sb.append(", downloadIndicatorViewState=");
        sb.append(this.j);
        hza.k(", showSaveIcon=", ", showDownloadIcon=", sb, this.k, this.l);
        sb.append(", useSecondarySubtitleStyle=");
        sb.append(this.m);
        sb.append(", location=");
        sb.append(this.n);
        return coi.m(sb, ", isCompleted=", this.o, ")");
    }

    public yhz(long j, Double d, String str, cpy cpyVar, cpy cpyVar2, sf9 sf9Var, String str2, boolean z, long j2, c6x c6xVar, boolean z2, boolean z3, boolean z4, String str3, boolean z5) {
        str.getClass();
        c6xVar.getClass();
        this.a = j;
        this.b = d;
        this.c = str;
        this.d = cpyVar;
        this.e = cpyVar2;
        this.f = sf9Var;
        this.g = str2;
        this.h = z;
        this.i = j2;
        this.j = c6xVar;
        this.k = z2;
        this.l = z3;
        this.m = z4;
        this.n = str3;
        this.o = z5;
    }
}
