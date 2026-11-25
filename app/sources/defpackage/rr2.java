package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class rr2 extends cr6 {
    public final String a;
    public final String b;
    public final String c;
    public final long d;
    public final Long e;
    public final boolean f;
    public final kq6 g;
    public final br6 h;
    public final ar6 i;
    public final lq6 j;
    public final List k;
    public final int l;

    public rr2(String str, String str2, String str3, long j, Long l, boolean z, kq6 kq6Var, br6 br6Var, ar6 ar6Var, lq6 lq6Var, List list, int i) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = j;
        this.e = l;
        this.f = z;
        this.g = kq6Var;
        this.h = br6Var;
        this.i = ar6Var;
        this.j = lq6Var;
        this.k = list;
        this.l = i;
    }

    @Override // defpackage.cr6
    public final qr2 a() {
        qr2 qr2Var = new qr2();
        qr2Var.a = this.a;
        qr2Var.b = this.b;
        qr2Var.c = this.c;
        qr2Var.d = this.d;
        qr2Var.e = this.e;
        qr2Var.f = this.f;
        qr2Var.g = this.g;
        qr2Var.h = this.h;
        qr2Var.i = this.i;
        qr2Var.j = this.j;
        qr2Var.k = this.k;
        qr2Var.l = this.l;
        qr2Var.m = (byte) 7;
        return qr2Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof cr6) {
            rr2 rr2Var = (rr2) ((cr6) obj);
            if (this.a.equals(rr2Var.a) && this.b.equals(rr2Var.b)) {
                String str = rr2Var.c;
                String str2 = this.c;
                if (str2 != null ? str2.equals(str) : str == null) {
                    if (this.d == rr2Var.d) {
                        Long l = rr2Var.e;
                        Long l2 = this.e;
                        if (l2 != null ? l2.equals(l) : l == null) {
                            if (this.f == rr2Var.f && this.g.equals(rr2Var.g)) {
                                br6 br6Var = rr2Var.h;
                                br6 br6Var2 = this.h;
                                if (br6Var2 != null ? br6Var2.equals(br6Var) : br6Var == null) {
                                    ar6 ar6Var = rr2Var.i;
                                    ar6 ar6Var2 = this.i;
                                    if (ar6Var2 != null ? ar6Var2.equals(ar6Var) : ar6Var == null) {
                                        lq6 lq6Var = rr2Var.j;
                                        lq6 lq6Var2 = this.j;
                                        if (lq6Var2 != null ? lq6Var2.equals(lq6Var) : lq6Var == null) {
                                            List list = rr2Var.k;
                                            List list2 = this.k;
                                            if (list2 != null ? list2.equals(list) : list == null) {
                                                if (this.l == rr2Var.l) {
                                                    return true;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003;
        String str = this.c;
        int iHashCode2 = str == null ? 0 : str.hashCode();
        long j = this.d;
        int i = (((iHashCode ^ iHashCode2) * 1000003) ^ ((int) ((j >>> 32) ^ j))) * 1000003;
        Long l = this.e;
        int iHashCode3 = (((((i ^ (l == null ? 0 : l.hashCode())) * 1000003) ^ (this.f ? 1231 : 1237)) * 1000003) ^ this.g.hashCode()) * 1000003;
        br6 br6Var = this.h;
        int iHashCode4 = (iHashCode3 ^ (br6Var == null ? 0 : br6Var.hashCode())) * 1000003;
        ar6 ar6Var = this.i;
        int iHashCode5 = (iHashCode4 ^ (ar6Var == null ? 0 : ar6Var.hashCode())) * 1000003;
        lq6 lq6Var = this.j;
        int iHashCode6 = (iHashCode5 ^ (lq6Var == null ? 0 : lq6Var.hashCode())) * 1000003;
        List list = this.k;
        return this.l ^ ((iHashCode6 ^ (list != null ? list.hashCode() : 0)) * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Session{generator=");
        sb.append(this.a);
        sb.append(", identifier=");
        sb.append(this.b);
        sb.append(", appQualitySessionId=");
        sb.append(this.c);
        sb.append(", startedAt=");
        sb.append(this.d);
        sb.append(", endedAt=");
        sb.append(this.e);
        sb.append(", crashed=");
        sb.append(this.f);
        sb.append(", app=");
        sb.append(this.g);
        sb.append(", user=");
        sb.append(this.h);
        sb.append(", os=");
        sb.append(this.i);
        sb.append(", device=");
        sb.append(this.j);
        sb.append(", events=");
        sb.append(this.k);
        sb.append(", generatorType=");
        return d6e.q(sb, "}", this.l);
    }
}
