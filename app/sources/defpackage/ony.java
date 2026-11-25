package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public class ony extends k2i {
    public ony(String str) {
        this.e = str;
    }

    public static boolean B(StringBuilder sb) {
        return sb.length() != 0 && sb.charAt(sb.length() - 1) == ' ';
    }

    @Override // defpackage.m4n
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public ony g() {
        return (ony) super.g();
    }

    @Override // defpackage.m4n
    public String o() {
        return "#text";
    }

    @Override // defpackage.m4n
    public void q(Appendable appendable, int i, qk9 qk9Var) throws IOException {
        boolean z;
        boolean z2;
        qk9Var.getClass();
        m4n m4nVar = this.b;
        d0a d0aVar = m4nVar instanceof d0a ? (d0a) m4nVar : null;
        boolean zG = d0a.G(m4nVar);
        boolean z3 = !zG;
        boolean z4 = false;
        if (zG) {
            z = false;
            z2 = false;
        } else {
            boolean z5 = (this.c == 0 && d0aVar != null && d0aVar.e.d) || (this.b instanceof sk9);
            if (n() == null && d0aVar != null && d0aVar.e.d) {
                z4 = true;
            }
            m4n m4nVarN = n();
            if ((((m4nVarN instanceof d0a) && ((d0a) m4nVarN).I(qk9Var)) || ((m4nVarN instanceof ony) && hdx.d(((ony) m4nVarN).y()))) && hdx.d(y())) {
                return;
            }
            if (this.c == 0 && d0aVar != null && d0aVar.e.e && !hdx.d(y())) {
                m4n.m(appendable, i, qk9Var);
            }
            z = z5;
            z2 = z4;
        }
        mpa.b(appendable, y(), qk9Var, false, z3, z, z2);
    }

    @Override // defpackage.m4n
    public final String toString() {
        return p();
    }

    @Override // defpackage.m4n
    public void r(Appendable appendable, int i, qk9 qk9Var) {
    }
}
