package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ygp implements ehp {
    public final String a;
    public final String b;

    public ygp(String str, String str2) {
        this.a = str;
        this.b = str2;
        bhp bhpVar = bhp.Gallery;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ygp)) {
            return false;
        }
        ygp ygpVar = (ygp) obj;
        return this.a.equals(ygpVar.a) && this.b.equals(ygpVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return u.k("ParkTitle(name=", mbj.q0(this.a), ", location=", d6e.B("Location(value=", this.b, ")"), ")");
    }
}
