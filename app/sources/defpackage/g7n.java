package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class g7n implements j7n {
    public final String a;
    public final String b;
    public final String c;
    public final long d;
    public final List e;
    public final String f;
    public final boolean g;
    public final boolean h;
    public final f7n i;
    public final String j;
    public final i7n k;
    public final String l;
    public final acg m;

    public g7n(String str, String str2, String str3, long j, List list, String str4, boolean z, boolean z2, f7n f7nVar, String str5, i7n i7nVar, String str6, acg acgVar) {
        str2.getClass();
        list.getClass();
        acgVar.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = j;
        this.e = list;
        this.f = str4;
        this.g = z;
        this.h = z2;
        this.i = f7nVar;
        this.j = str5;
        this.k = i7nVar;
        this.l = str6;
        this.m = acgVar;
    }

    @Override // defpackage.j7n
    public final List a() {
        return this.e;
    }

    @Override // defpackage.r7n
    public final String b() {
        return this.l;
    }

    @Override // defpackage.r7n
    public final String c() {
        return this.f;
    }

    @Override // defpackage.r7n
    public final String e() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g7n)) {
            return false;
        }
        g7n g7nVar = (g7n) obj;
        return this.a.equals(g7nVar.a) && jys.m554equalsimpl0(this.b, g7nVar.b) && this.c.equals(g7nVar.c) && this.d == g7nVar.d && Intrinsics.f(this.e, g7nVar.e) && this.f.equals(g7nVar.f) && this.g == g7nVar.g && this.h == g7nVar.h && Intrinsics.f(this.i, g7nVar.i) && this.j.equals(g7nVar.j) && Intrinsics.f(this.k, g7nVar.k) && this.l.equals(g7nVar.l) && Intrinsics.f(this.m, g7nVar.m);
    }

    @Override // defpackage.r7n
    public final String getTitle() {
        return this.j;
    }

    @Override // defpackage.r7n
    public final boolean h() {
        return this.g;
    }

    public final int hashCode() {
        int iB = jg3.b(jg3.b(fbu.a(fbu.b(u.b(fbu.a((jys.m555hashCodeimpl(this.b) + (this.a.hashCode() * 31)) * 31, 31, this.c), 31, this.d), 31, this.e), 31, this.f), 31, this.g), 31, this.h);
        f7n f7nVar = this.i;
        int iA = fbu.a((iB + (f7nVar == null ? 0 : f7nVar.hashCode())) * 31, 31, this.j);
        i7n i7nVar = this.k;
        return this.m.hashCode() + fbu.a((iA + (i7nVar != null ? cq10.m393hashCodeimpl(i7nVar.a) : 0)) * 31, 31, this.l);
    }

    public final String toString() {
        String strA = uzs.a(this.a);
        String strM556toStringimpl = jys.m556toStringimpl(this.b);
        String strA2 = vzs.a(this.c);
        StringBuilder sbW = rr4.w("Comment(id=", strA, ", commentId=", strM556toStringimpl, ", postId=");
        sh5.t(this.d, strA2, ", remoteAuthorUserId=", sbW);
        sbW.append(", reactionUsers=");
        sbW.append(this.e);
        sbW.append(", timestampMessage=");
        sbW.append(this.f);
        hza.k(", isRead=", ", isSeen=", sbW, this.g, this.h);
        sbW.append(", markAsReadLink=");
        sbW.append(this.i);
        sbW.append(", title=");
        sbW.append(this.j);
        sbW.append(", viewPostLink=");
        sbW.append(this.k);
        sbW.append(", timestamp=");
        sbW.append(this.l);
        sbW.append(", image=");
        sbW.append(this.m);
        sbW.append(")");
        return sbW.toString();
    }

    @Override // defpackage.j7n
    public final acg u() {
        return this.m;
    }
}
