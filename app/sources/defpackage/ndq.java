package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ndq {
    public final long a;
    public final long b;

    public ndq(long j, long j2) {
        this.a = j;
        this.b = j2;
        soy[] soyVarArr = qoy.b;
        if ((j & 1095216660480L) == 0) {
            hmg.a("width cannot be TextUnit.Unspecified");
        }
        if ((j2 & 1095216660480L) == 0) {
            hmg.a("height cannot be TextUnit.Unspecified");
        }
    }

    public final long a() {
        return this.b;
    }

    public final long b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ndq)) {
            return false;
        }
        ndq ndqVar = (ndq) obj;
        return qoy.a(this.a, ndqVar.a) && qoy.a(this.b, ndqVar.b);
    }

    public final int hashCode() {
        soy[] soyVarArr = qoy.b;
        return Integer.hashCode(4) + u.b(Long.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        return "Placeholder(width=" + ((Object) qoy.d(this.a)) + ", height=" + ((Object) qoy.d(this.b)) + ", placeholderVerticalAlign=Center)";
    }
}
