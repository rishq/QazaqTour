package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class vmo implements wmo {
    public final f7w a;
    public final f7w b;

    public vmo(f7w f7wVar, f7w f7wVar2) {
        f7wVar.getClass();
        f7wVar2.getClass();
        this.a = f7wVar;
        this.b = f7wVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vmo)) {
            return false;
        }
        vmo vmoVar = (vmo) obj;
        return this.a == vmoVar.a && this.b == vmoVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "StateChanged(target=" + this.a + ", current=" + this.b + ")";
    }
}
