package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class jbi implements mbi {
    public final tfg a;
    public final rci b;

    public jbi(tfg tfgVar, rci rciVar) {
        this.a = tfgVar;
        this.b = rciVar;
    }

    @Override // defpackage.obi
    public final tfg a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jbi)) {
            return false;
        }
        jbi jbiVar = (jbi) obj;
        return this.a.equals(jbiVar.a) && this.b.equals(jbiVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.b.hashCode() * 31);
    }

    public final String toString() {
        return "Brush(sections=" + this.a + ", brush=" + this.b + ")";
    }
}
