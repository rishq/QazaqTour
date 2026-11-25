package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class yze implements rb10 {
    public final double a;

    public yze(double d) {
        this.a = d;
    }

    @Override // defpackage.rb10
    public final es3 a() {
        return new es3(this.a * 1.073741824E9d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof yze) && Double.compare(this.a, ((yze) obj).a) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.a);
    }

    public final String toString() {
        return u.h("Gigabytes(value=", this.a, ")");
    }
}
