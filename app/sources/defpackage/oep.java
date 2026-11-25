package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class oep implements qep {
    public final php a;

    public oep(php phpVar) {
        this.a = phpVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof oep) && this.a.equals(((oep) obj).a);
    }

    @Override // defpackage.qep
    public final php f() {
        return this.a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Complete(parkParameters=" + this.a + ")";
    }
}
