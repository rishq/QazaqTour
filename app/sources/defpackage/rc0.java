package defpackage;

import io.netty.channel.AdaptiveRecvByteBufAllocator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class rc0 {
    public final Long a;
    public final int b;
    public final String c;
    public final qr0 d;
    public final mr0 e;
    public final w9w f;
    public final String g;
    public final String h;
    public final Set i;
    public final Integer j;
    public final xe9 k;
    public final List l;
    public final Set m;
    public final Set n;
    public final qt o;
    public final int p;
    public final boolean q;

    public rc0(Long l, int i, String str, qr0 qr0Var, mr0 mr0Var, w9w w9wVar, String str2, String str3, Set set, Integer num, xe9 xe9Var, List list, Set set2, Set set3, qt qtVar, int i2, boolean z) {
        qr0Var.getClass();
        w9wVar.getClass();
        set.getClass();
        list.getClass();
        set2.getClass();
        set3.getClass();
        this.a = l;
        this.b = i;
        this.c = str;
        this.d = qr0Var;
        this.e = mr0Var;
        this.f = w9wVar;
        this.g = str2;
        this.h = str3;
        this.i = set;
        this.j = num;
        this.k = xe9Var;
        this.l = list;
        this.m = set2;
        this.n = set3;
        this.o = qtVar;
        this.p = i2;
        this.q = z;
    }

    public static rc0 a(rc0 rc0Var, Long l, int i, qr0 qr0Var, mr0 mr0Var, w9w w9wVar, String str, String str2, Set set, Integer num, xe9 xe9Var, List list, Set set2, Set set3, qt qtVar, int i2) {
        Long l2 = (i2 & 1) != 0 ? rc0Var.a : l;
        int i3 = (i2 & 2) != 0 ? rc0Var.b : i;
        String str3 = (i2 & 4) != 0 ? rc0Var.c : null;
        qr0 qr0Var2 = (i2 & 8) != 0 ? rc0Var.d : qr0Var;
        mr0 mr0Var2 = (i2 & 16) != 0 ? rc0Var.e : mr0Var;
        w9w w9wVar2 = (i2 & 32) != 0 ? rc0Var.f : w9wVar;
        String str4 = (i2 & 64) != 0 ? rc0Var.g : str;
        String str5 = (i2 & 128) != 0 ? rc0Var.h : str2;
        Set set4 = (i2 & 256) != 0 ? rc0Var.i : set;
        Integer num2 = (i2 & 512) != 0 ? rc0Var.j : num;
        xe9 xe9Var2 = (i2 & 1024) != 0 ? rc0Var.k : xe9Var;
        List list2 = (i2 & 2048) != 0 ? rc0Var.l : list;
        Set set5 = (i2 & 4096) != 0 ? rc0Var.m : set2;
        Set set6 = (i2 & 8192) != 0 ? rc0Var.n : set3;
        qt qtVar2 = (i2 & 16384) != 0 ? rc0Var.o : qtVar;
        int i4 = (32768 & i2) != 0 ? rc0Var.p : 0;
        boolean z = (i2 & AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) != 0 ? rc0Var.q : true;
        qr0Var2.getClass();
        w9wVar2.getClass();
        set4.getClass();
        list2.getClass();
        set5.getClass();
        set6.getClass();
        return new rc0(l2, i3, str3, qr0Var2, mr0Var2, w9wVar2, str4, str5, set4, num2, xe9Var2, list2, set5, set6, qtVar2, i4, z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rc0)) {
            return false;
        }
        rc0 rc0Var = (rc0) obj;
        return Intrinsics.f(this.a, rc0Var.a) && this.b == rc0Var.b && Intrinsics.f(this.c, rc0Var.c) && this.d == rc0Var.d && this.e == rc0Var.e && this.f == rc0Var.f && Intrinsics.f(this.g, rc0Var.g) && Intrinsics.f(this.h, rc0Var.h) && Intrinsics.f(this.i, rc0Var.i) && Intrinsics.f(this.j, rc0Var.j) && this.k == rc0Var.k && Intrinsics.f(this.l, rc0Var.l) && Intrinsics.f(this.m, rc0Var.m) && Intrinsics.f(this.n, rc0Var.n) && Intrinsics.f(this.o, rc0Var.o) && this.p == rc0Var.p && this.q == rc0Var.q;
    }

    public final int hashCode() {
        Long l = this.a;
        int iA = d6e.a(this.b, (l == null ? 0 : l.hashCode()) * 31, 31);
        String str = this.c;
        int iHashCode = (this.d.hashCode() + ((iA + (str == null ? 0 : str.hashCode())) * 31)) * 31;
        mr0 mr0Var = this.e;
        int iHashCode2 = (this.f.hashCode() + ((iHashCode + (mr0Var == null ? 0 : mr0Var.hashCode())) * 31)) * 31;
        String str2 = this.g;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.h;
        int iC = fbu.c(this.i, (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31, 31);
        Integer num = this.j;
        int iHashCode4 = (iC + (num == null ? 0 : num.hashCode())) * 31;
        xe9 xe9Var = this.k;
        int iC2 = fbu.c(this.n, fbu.c(this.m, fbu.b((iHashCode4 + (xe9Var == null ? 0 : xe9Var.hashCode())) * 31, 31, this.l), 31), 31);
        qt qtVar = this.o;
        return Boolean.hashCode(this.q) + d6e.a(this.p, (iC2 + (qtVar != null ? qtVar.hashCode() : 0)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AnalyticsData(trailId=");
        sb.append(this.a);
        sb.append(", numRatingChipsDisplayed=");
        sb.append(this.b);
        sb.append(", mapName=");
        sb.append(this.c);
        sb.append(", reviewSource=");
        sb.append(this.d);
        sb.append(", editReviewSource=");
        sb.append(this.e);
        sb.append(", permissionStatus=");
        sb.append(this.f);
        sb.append(", originalActivityUid=");
        rr4.B(sb, this.g, ", originalTextReview=", this.h, ", originalConditions=");
        sb.append(this.i);
        sb.append(", originalReviewStarRating=");
        sb.append(this.j);
        sb.append(", originalDifficulty=");
        sb.append(this.k);
        sb.append(", originalParkingConditions=");
        sb.append(this.l);
        sb.append(", originalRatingReasonUids=");
        sb.append(this.m);
        sb.append(", originalPhotoItems=");
        sb.append(this.n);
        sb.append(", originalCoverPhotoItem=");
        sb.append(this.o);
        sb.append(", numConditionsChipsDisplayed=");
        sb.append(this.p);
        sb.append(", issueReported=");
        return u.m(")", sb, this.q);
    }
}
