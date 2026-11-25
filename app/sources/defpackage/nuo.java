package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class nuo extends xuo {
    public final muo a;
    public final muo b;
    public final muo c;
    public final muo d;
    public final String e;

    public nuo(muo muoVar, muo muoVar2, muo muoVar3, muo muoVar4, String str) {
        this.a = muoVar;
        this.b = muoVar2;
        this.c = muoVar3;
        this.d = muoVar4;
        this.e = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nuo)) {
            return false;
        }
        nuo nuoVar = (nuo) obj;
        return this.a.equals(nuoVar.a) && this.b.equals(nuoVar.b) && this.c.equals(nuoVar.c) && this.d.equals(nuoVar.d) && this.e.equals(nuoVar.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        String strA = a9v.a(this.e);
        StringBuilder sb = new StringBuilder("ClientUpsellBanner(standard=");
        sb.append(this.a);
        sb.append(", trialEligible=");
        sb.append(this.b);
        sb.append(", promo=");
        sb.append(this.c);
        sb.append(", promoFallback=");
        sb.append(this.d);
        sb.append(", sectionId=");
        return u.p(sb, strA, ")");
    }
}
