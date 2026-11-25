package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class rdz {
    public final int a;
    public final String b;
    public final String c;
    public final String d;

    public rdz(String str, int i, String str2, String str3) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rdz)) {
            return false;
        }
        rdz rdzVar = (rdz) obj;
        return this.a == rdzVar.a && this.b.equals(rdzVar.b) && this.c.equals(rdzVar.c) && this.d.equals(rdzVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + fbu.a(fbu.a(Integer.hashCode(this.a) * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        return rr4.r(yjx.m(this.a, "TrackRecorderExitReason(reasonCode=", ", reasonCodeName=", this.b, ", reasonDescription="), this.c, ", processName=", this.d, ")");
    }
}
