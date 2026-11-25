package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class spt implements upt {
    public final long a;
    public final String b;
    public final x8g c;
    public final boolean d;

    public spt(long j, String str, x8g x8gVar, boolean z) {
        this.a = j;
        this.b = str;
        this.c = x8gVar;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof spt)) {
            return false;
        }
        spt sptVar = (spt) obj;
        return this.a == sptVar.a && this.b.equals(sptVar.b) && this.c.equals(sptVar.c) && this.d == sptVar.d;
    }

    @Override // defpackage.upt
    public final String getName() {
        return this.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + ((this.c.hashCode() + fbu.a(Long.hashCode(this.a) * 31, 31, this.b)) * 31);
    }

    public final String toString() {
        StringBuilder sbS = rr4.s(this.a, "Activity(remoteId=", ", name=", this.b);
        sbS.append(", icon=");
        sbS.append(this.c);
        sbS.append(", isOpenable=");
        sbS.append(this.d);
        sbS.append(")");
        return sbS.toString();
    }
}
