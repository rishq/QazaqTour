package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class b2s implements rhw {
    public final dhw b;

    public b2s(dhw dhwVar) {
        this.b = dhwVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof b2s) {
            return this.b.equals(((b2s) obj).b);
        }
        return false;
    }

    @Override // defpackage.rhw
    public final Object g(t1s t1sVar) {
        return this.b;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }
}
