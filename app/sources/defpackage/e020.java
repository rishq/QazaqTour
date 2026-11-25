package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class e020 implements f020 {
    public final sji a;
    public final cpy b;
    public final cpy c;
    public final gz10 d;
    public final List e;
    public final y0k f;
    public final boolean g;
    public final boolean h;
    public final tf5 i;
    public final boolean j;
    public final b120 k;
    public final boolean l;

    public e020(sji sjiVar, cpy cpyVar, cpy cpyVar2, gz10 gz10Var, List list, y0k y0kVar, boolean z, boolean z2, tf5 tf5Var, boolean z3, b120 b120Var, boolean z4) {
        gz10Var.getClass();
        list.getClass();
        this.a = sjiVar;
        this.b = cpyVar;
        this.c = cpyVar2;
        this.d = gz10Var;
        this.e = list;
        this.f = y0kVar;
        this.g = z;
        this.h = z2;
        this.i = tf5Var;
        this.j = z3;
        this.k = b120Var;
        this.l = z4;
    }

    public static e020 c(e020 e020Var, cpy cpyVar, apy apyVar, gz10 gz10Var, List list, y0k y0kVar, boolean z, tf5 tf5Var, boolean z2, b120 b120Var, boolean z3, int i) {
        sji sjiVar = e020Var.a;
        if ((i & 2) != 0) {
            cpyVar = e020Var.b;
        }
        cpy cpyVar2 = cpyVar;
        cpy cpyVar3 = (i & 4) != 0 ? e020Var.c : apyVar;
        gz10 gz10Var2 = (i & 8) != 0 ? e020Var.d : gz10Var;
        List list2 = (i & 16) != 0 ? e020Var.e : list;
        y0k y0kVar2 = (i & 32) != 0 ? e020Var.f : y0kVar;
        boolean z4 = e020Var.g;
        boolean z5 = (i & 128) != 0 ? e020Var.h : z;
        tf5 tf5Var2 = (i & 256) != 0 ? e020Var.i : tf5Var;
        boolean z6 = (i & 512) != 0 ? e020Var.j : z2;
        b120 b120Var2 = (i & 1024) != 0 ? e020Var.k : b120Var;
        boolean z7 = (i & 2048) != 0 ? e020Var.l : z3;
        e020Var.getClass();
        sjiVar.getClass();
        cpyVar2.getClass();
        gz10Var2.getClass();
        list2.getClass();
        return new e020(sjiVar, cpyVar2, cpyVar3, gz10Var2, list2, y0kVar2, z4, z5, tf5Var2, z6, b120Var2, z7);
    }

    @Override // defpackage.f020
    public final y0k a() {
        return this.f;
    }

    @Override // defpackage.f020
    public final sji b() {
        return this.a;
    }

    public final boolean d() {
        return this.j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e020)) {
            return false;
        }
        e020 e020Var = (e020) obj;
        return Intrinsics.f(this.a, e020Var.a) && Intrinsics.f(this.b, e020Var.b) && Intrinsics.f(this.c, e020Var.c) && this.d == e020Var.d && Intrinsics.f(this.e, e020Var.e) && Intrinsics.f(this.f, e020Var.f) && this.g == e020Var.g && this.h == e020Var.h && Intrinsics.f(this.i, e020Var.i) && this.j == e020Var.j && Intrinsics.f(this.k, e020Var.k) && this.l == e020Var.l;
    }

    public final int hashCode() {
        int iB = rr4.b(this.b, this.a.hashCode() * 31, 31);
        cpy cpyVar = this.c;
        int iB2 = fbu.b((this.d.hashCode() + ((iB + (cpyVar == null ? 0 : cpyVar.hashCode())) * 31)) * 31, 31, this.e);
        y0k y0kVar = this.f;
        int iB3 = jg3.b(jg3.b((iB2 + (y0kVar == null ? 0 : y0kVar.hashCode())) * 31, 31, this.g), 31, this.h);
        tf5 tf5Var = this.i;
        int iB4 = jg3.b((iB3 + (tf5Var == null ? 0 : tf5Var.hashCode())) * 31, 31, this.j);
        b120 b120Var = this.k;
        return Boolean.hashCode(this.l) + ((iB4 + (b120Var != null ? Long.hashCode(b120Var.a) : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Ready(listLoadInfo=");
        sb.append(this.a);
        sb.append(", title=");
        sb.append(this.b);
        sb.append(", description=");
        sb.append(this.c);
        sb.append(", sortStrategy=");
        sb.append(this.d);
        sb.append(", listItems=");
        sb.append(this.e);
        sb.append(", mapDownloadDialogState=");
        sb.append(this.f);
        sb.append(", canEditOrDeleteList=");
        cy3.r(", isProgressTrackerExpanded=", ", completionToast=", sb, this.g, this.h);
        sb.append(this.i);
        sb.append(", showVerifiedCompletedDialog=");
        sb.append(this.j);
        sb.append(", celebratingTrailRemoteId=");
        sb.append(this.k);
        sb.append(", showCelebrationText=");
        sb.append(this.l);
        sb.append(")");
        return sb.toString();
    }
}
