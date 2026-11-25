package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class xf9 implements zf9 {
    public final wf9 a;

    public final boolean equals(Object obj) {
        if (obj instanceof xf9) {
            return this.a.equals(((xf9) obj).a);
        }
        return false;
    }

    @Override // defpackage.zf9
    public final wf9 getValue() {
        return this.a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Cached(value=" + this.a + ")";
    }
}
