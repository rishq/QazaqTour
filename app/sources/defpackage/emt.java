package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class emt {
    public final cot a;
    public final boolean b;
    public final ert c;
    public final String d;
    public final Float e;
    public final String f;
    public final List g;
    public final String h;
    public final String i;
    public final String j;
    public final upt k;
    public final String l;
    public final boolean m;
    public final vkt n;
    public final List o;
    public final String p;
    public final String q;
    public final String r;
    public final String s;
    public final int t;
    public final int u;
    public final int v;
    public final int w;
    public final int x;
    public final int y;

    public emt(cot cotVar, boolean z, ert ertVar, String str, Float f, String str2, List list, String str3, String str4, String str5, upt uptVar, String str6, boolean z2, vkt vktVar, List list2, String str7, String str8, String str9, String str10) {
        int i;
        boolean z3 = vktVar.g;
        String str11 = vktVar.i;
        CharSequence charSequence = vktVar.h;
        this.a = cotVar;
        this.b = z;
        this.c = ertVar;
        this.d = str;
        this.e = f;
        this.f = str2;
        this.g = list;
        this.h = str3;
        this.i = str4;
        this.j = str5;
        this.k = uptVar;
        this.l = str6;
        this.m = z2;
        this.n = vktVar;
        this.o = list2;
        this.p = str7;
        this.q = str8;
        this.r = str9;
        this.s = str10;
        ertVar.c.shouldShowStatus();
        boolean z4 = true;
        this.t = doy.c(((charSequence == null || StringsKt.T(charSequence)) || z2) ? false : true);
        this.u = doy.c(!(charSequence == null || StringsKt.T(charSequence)) && z2);
        q6c.r(str11);
        this.v = doy.c(!list.isEmpty());
        this.w = doy.c(q6c.r(str4));
        if (charSequence != null && !StringsKt.T(charSequence)) {
            z4 = false;
        }
        int i2 = 8;
        if (z4) {
            i = 8;
        } else {
            i = !z3 ? 0 : 4;
        }
        this.x = i;
        if (q6c.r(str11)) {
            i2 = z3 ? 4 : 0;
        }
        this.y = i2;
    }

    public static emt a(emt emtVar, ert ertVar, vkt vktVar, int i) {
        return new emt(emtVar.a, emtVar.b, (i & 4) != 0 ? emtVar.c : ertVar, emtVar.d, emtVar.e, emtVar.f, emtVar.g, emtVar.h, emtVar.i, emtVar.j, emtVar.k, emtVar.l, emtVar.m, (i & 8192) != 0 ? emtVar.n : vktVar, emtVar.o, emtVar.p, emtVar.q, emtVar.r, emtVar.s);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof emt)) {
            return false;
        }
        emt emtVar = (emt) obj;
        return this.a.equals(emtVar.a) && this.b == emtVar.b && this.c.equals(emtVar.c) && this.d.equals(emtVar.d) && Intrinsics.f(this.e, emtVar.e) && this.f.equals(emtVar.f) && this.g.equals(emtVar.g) && this.h.equals(emtVar.h) && this.i.equals(emtVar.i) && this.j.equals(emtVar.j) && this.k.equals(emtVar.k) && this.l.equals(emtVar.l) && this.m == emtVar.m && this.n.equals(emtVar.n) && this.o.equals(emtVar.o) && this.p.equals(emtVar.p) && this.q.equals(emtVar.q) && Intrinsics.f(this.r, emtVar.r) && this.s.equals(emtVar.s);
    }

    public final int hashCode() {
        int iA = fbu.a((this.c.hashCode() + jg3.b(this.a.hashCode() * 31, 31, this.b)) * 31, 31, this.d);
        Float f = this.e;
        int iA2 = fbu.a(fbu.a(fbu.b((this.n.hashCode() + jg3.b(fbu.a((this.k.hashCode() + fbu.a(fbu.a(fbu.a(fbu.b(fbu.a((iA + (f == null ? 0 : f.hashCode())) * 31, 31, this.f), 31, this.g), 31, this.h), 31, this.i), 31, this.j)) * 31, 31, this.l), 31, this.m)) * 31, 31, this.o), 31, this.p), 31, this.q);
        String str = this.r;
        return this.s.hashCode() + ((iA2 + (str != null ? str.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ReviewItemViewState(remoteIds=");
        sb.append(this.a);
        sb.append(", belongsToCurrentUser=");
        sb.append(this.b);
        sb.append(", followStatusViewState=");
        sb.append(this.c);
        sb.append(", userDisplayName=");
        sb.append(this.d);
        sb.append(", rating=");
        sb.append(this.e);
        sb.append(", timeDescription=");
        sb.append(this.f);
        sb.append(", activityTags=");
        sb.append(this.g);
        sb.append(", profileImageUrl=");
        sb.append(this.h);
        sb.append(", relatedActivityLink=");
        rr4.B(sb, this.i, ", relatedTrailLink=", this.j, ", subject=");
        sb.append(this.k);
        sb.append(", replyTimeDescription=");
        sb.append(this.l);
        sb.append(", isFirstReview=");
        sb.append(this.m);
        sb.append(", commentState=");
        sb.append(this.n);
        sb.append(", ratingReasonTags=");
        sb.append(this.o);
        sb.append(", parkingText=");
        sb.append(this.p);
        sb.append(", conditionsText=");
        rr4.B(sb, this.q, ", difficultyText=", this.r, ", activityType=");
        return u.p(sb, this.s, ")");
    }
}
