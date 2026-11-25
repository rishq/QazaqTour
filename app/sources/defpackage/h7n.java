package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class h7n implements j7n {
    public final String a;
    public final String b;
    public final long c;
    public final List d;
    public final String e;
    public final boolean f;
    public final boolean g;
    public final f7n h;
    public final String i;
    public final i7n j;
    public final String k;
    public final acg l;

    public h7n(String str, String str2, long j, List list, String str3, boolean z, boolean z2, f7n f7nVar, String str4, i7n i7nVar, String str5, acg acgVar) {
        list.getClass();
        acgVar.getClass();
        this.a = str;
        this.b = str2;
        this.c = j;
        this.d = list;
        this.e = str3;
        this.f = z;
        this.g = z2;
        this.h = f7nVar;
        this.i = str4;
        this.j = i7nVar;
        this.k = str5;
        this.l = acgVar;
    }

    @Override // defpackage.j7n
    public final List a() {
        return this.d;
    }

    @Override // defpackage.r7n
    public final String b() {
        return this.k;
    }

    @Override // defpackage.r7n
    public final String c() {
        return this.e;
    }

    @Override // defpackage.r7n
    public final String e() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h7n)) {
            return false;
        }
        h7n h7nVar = (h7n) obj;
        return this.a.equals(h7nVar.a) && this.b.equals(h7nVar.b) && this.c == h7nVar.c && Intrinsics.f(this.d, h7nVar.d) && this.e.equals(h7nVar.e) && this.f == h7nVar.f && this.g == h7nVar.g && Intrinsics.f(this.h, h7nVar.h) && this.i.equals(h7nVar.i) && Intrinsics.f(this.j, h7nVar.j) && this.k.equals(h7nVar.k) && Intrinsics.f(this.l, h7nVar.l);
    }

    @Override // defpackage.r7n
    public final String getTitle() {
        return this.i;
    }

    @Override // defpackage.r7n
    public final boolean h() {
        return this.f;
    }

    public final int hashCode() {
        int iB = jg3.b(jg3.b(fbu.a(fbu.b(u.b(fbu.a(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f), 31, this.g);
        f7n f7nVar = this.h;
        int iA = fbu.a((iB + (f7nVar == null ? 0 : f7nVar.hashCode())) * 31, 31, this.i);
        i7n i7nVar = this.j;
        return this.l.hashCode() + fbu.a((iA + (i7nVar != null ? cq10.m393hashCodeimpl(i7nVar.a) : 0)) * 31, 31, this.k);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("Like(id=", uzs.a(this.a), ", postId=", vzs.a(this.b), ", remoteAuthorUserId=");
        sbW.append(this.c);
        sbW.append(", reactionUsers=");
        sbW.append(this.d);
        sbW.append(", timestampMessage=");
        sbW.append(this.e);
        sbW.append(", isRead=");
        sbW.append(this.f);
        sbW.append(", isSeen=");
        sbW.append(this.g);
        sbW.append(", markAsReadLink=");
        sbW.append(this.h);
        sbW.append(", title=");
        sbW.append(this.i);
        sbW.append(", viewPostLink=");
        sbW.append(this.j);
        sbW.append(", timestamp=");
        sbW.append(this.k);
        sbW.append(", image=");
        sbW.append(this.l);
        sbW.append(")");
        return sbW.toString();
    }

    @Override // defpackage.j7n
    public final acg u() {
        return this.l;
    }
}
