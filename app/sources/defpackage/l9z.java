package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class l9z implements s9z {
    public final tfg a;
    public final int b;
    public final q8z c;
    public final boolean d;
    public final i1r e;
    public final boolean f;

    public l9z(tfg tfgVar, int i, q8z q8zVar, boolean z, i1r i1rVar, boolean z2) {
        this.a = tfgVar;
        this.b = i;
        this.c = q8zVar;
        this.d = z;
        this.e = i1rVar;
        this.f = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l9z)) {
            return false;
        }
        l9z l9zVar = (l9z) obj;
        return this.a.equals(l9zVar.a) && this.b == l9zVar.b && this.c.equals(l9zVar.c) && this.d == l9zVar.d && this.e == l9zVar.e && this.f == l9zVar.f;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f) + ((this.e.hashCode() + jg3.b((this.c.hashCode() + d6e.a(this.b, this.a.b.hashCode() * 31, 31)) * 31, 31, this.d)) * 31);
    }

    public final String toString() {
        return "Carousel(photos=" + this.a + ", currentPhotoIndex=" + this.b + ", playback=" + this.c + ", lockTour=" + this.d + ", premiumBadge=" + this.e + ", isUpsellShowing=" + this.f + ")";
    }
}
