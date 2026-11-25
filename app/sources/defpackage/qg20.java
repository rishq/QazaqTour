package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class qg20 {
    public final uzi a;
    public final ii20 b;

    public qg20(uzi uziVar, ii20 ii20Var) {
        ii20Var.getClass();
        this.a = uziVar;
        this.b = ii20Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qg20)) {
            return false;
        }
        qg20 qg20Var = (qg20) obj;
        return this.a.equals(qg20Var.a) && this.b == qg20Var.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + ((this.a.hashCode() - 1632250993) * 31);
    }

    public final String toString() {
        return "VideoCardViewState(url=https://assets.mostpaths.com/mediaconvert-test/2024-07-26-2_0-flyover-test-3dflyover-test-2_0.m3u8, loadControlViewState=" + this.a + ", repeatMode=" + this.b + ")";
    }
}
