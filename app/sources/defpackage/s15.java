package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class s15 extends k2i {
    @Override // defpackage.m4n
    /* JADX INFO: renamed from: clone */
    public final Object g() {
        return (s15) super.g();
    }

    @Override // defpackage.m4n
    public final m4n g() {
        return (s15) super.g();
    }

    @Override // defpackage.m4n
    public final void q(Appendable appendable, int i, qk9 qk9Var) throws IOException {
        qk9Var.getClass();
        if (this.c == 0) {
            m4n m4nVar = this.b;
            if ((m4nVar instanceof d0a) && ((d0a) m4nVar).e.e) {
                m4n.m(appendable, i, qk9Var);
            }
        }
        appendable.append("<!--").append(y()).append("-->");
    }

    @Override // defpackage.m4n
    public final String toString() {
        return p();
    }
}
