package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class wb00 {
    public static final wb00 m = new wb00(0, new y60(0, 0, new x60(null, null), 0), null, "", "", "", y9a.b, false, mf5.a, "", false, sf9.Hard);
    public final int a;
    public final y60 b;
    public final tc5 c;
    public final String d;
    public final String e;
    public final String f;
    public final List g;
    public final boolean h;
    public final nf5 i;
    public final String j;
    public final boolean k;
    public final sf9 l;

    public wb00(int i, y60 y60Var, tc5 tc5Var, String str, String str2, String str3, List list, boolean z, nf5 nf5Var, String str4, boolean z2, sf9 sf9Var) {
        y60Var.getClass();
        str.getClass();
        str2.getClass();
        list.getClass();
        str4.getClass();
        sf9Var.getClass();
        this.a = i;
        this.b = y60Var;
        this.c = tc5Var;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.g = list;
        this.h = z;
        this.i = nf5Var;
        this.j = str4;
        this.k = z2;
        this.l = sf9Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wb00)) {
            return false;
        }
        wb00 wb00Var = (wb00) obj;
        return this.a == wb00Var.a && Intrinsics.f(this.b, wb00Var.b) && Intrinsics.f(this.c, wb00Var.c) && Intrinsics.f(this.d, wb00Var.d) && Intrinsics.f(this.e, wb00Var.e) && this.f.equals(wb00Var.f) && Intrinsics.f(this.g, wb00Var.g) && this.h == wb00Var.h && this.i.equals(wb00Var.i) && Intrinsics.f(this.j, wb00Var.j) && this.k == wb00Var.k && this.l == wb00Var.l;
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (Integer.hashCode(this.a) * 31)) * 31;
        tc5 tc5Var = this.c;
        return this.l.hashCode() + jg3.b(fbu.a((this.i.hashCode() + jg3.b(fbu.b(fbu.a(fbu.a(fbu.a((iHashCode + (tc5Var == null ? 0 : tc5Var.hashCode())) * 31, 31, this.d), 31, this.e), 31, this.f), 31, this.g), 31, this.h)) * 31, 31, this.j), 31, this.k);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TrailMiniCardUiModel(position=");
        sb.append(this.a);
        sb.append(", trailIdentity=");
        sb.append(this.b);
        sb.append(", mapIdentifier=");
        sb.append(this.c);
        sb.append(", trailTitle=");
        sb.append(this.d);
        sb.append(", locationText=");
        rr4.B(sb, this.e, ", lengthAndTimeText=", this.f, ", subtitleItems=");
        sb.append(this.g);
        sb.append(", isSaved=");
        sb.append(this.h);
        sb.append(", completedStatus=");
        sb.append(this.i);
        sb.append(", imageUrl=");
        sb.append(this.j);
        sb.append(", showSaveAndDownloadIcons=");
        sb.append(this.k);
        sb.append(", difficultyIcon=");
        sb.append(this.l);
        sb.append(")");
        return sb.toString();
    }
}
