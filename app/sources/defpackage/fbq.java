package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class fbq implements hbq {
    public final String a;
    public final tfg b;
    public final vok c;
    public final haq d;

    public fbq(String str, tfg tfgVar, vok vokVar, haq haqVar) {
        vokVar.getClass();
        this.a = str;
        this.b = tfgVar;
        this.c = vokVar;
        this.d = haqVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fbq)) {
            return false;
        }
        fbq fbqVar = (fbq) obj;
        return this.a.equals(fbqVar.a) && this.b.equals(fbqVar.b) && this.c == fbqVar.c && this.d.equals(fbqVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + fbu.b(this.a.hashCode() * 31, 31, this.b.b)) * 31);
    }

    public final String toString() {
        return "Story(title=" + this.a + ", frames=" + this.b + ", measurementSystem=" + this.c + ", eventProperties=" + this.d + ")";
    }
}
