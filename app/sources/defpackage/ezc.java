package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ezc implements hzc {
    public final String a;
    public final cpy b;

    public ezc(cpy cpyVar, String str) {
        this.a = str;
        this.b = cpyVar;
    }

    @Override // defpackage.hzc
    public final String a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ezc)) {
            return false;
        }
        ezc ezcVar = (ezc) obj;
        return this.a.equals(ezcVar.a) && this.b.equals(ezcVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Clearable(id=" + fzc.a(this.a) + ", displayText=" + this.b + ")";
    }
}
