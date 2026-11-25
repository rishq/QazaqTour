package defpackage;

import io.opentelemetry.api.trace.StatusCode;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class x0s implements w0s, a1s {
    public final l1v a;
    public final b1s b;
    public final buw c;

    public x0s(l1v l1vVar) {
        b1s b1sVar = new b1s(l1vVar);
        this.a = l1vVar;
        this.b = b1sVar;
        this.c = b1sVar.c;
    }

    @Override // defpackage.wtw
    public final void A(String str, Long l, y7a y7aVar) {
        str.getClass();
        ld5 ld5Var = new ld5((byte) 0);
        y7aVar.invoke(ld5Var);
        this.a.n(str, ((lb1) ld5Var.b).j(), l.longValue());
    }

    @Override // defpackage.vb2
    public final void B(String str, List list) {
        str.getClass();
        list.getClass();
        this.a.g(iwg.a(ra2.BOOLEAN_ARRAY, str), list);
    }

    @Override // defpackage.vb2
    public final void D(String str, List list) {
        str.getClass();
        list.getClass();
        this.a.g(iwg.a(ra2.STRING_ARRAY, str), list);
    }

    @Override // defpackage.vb2
    public final void F(String str, List list) {
        str.getClass();
        list.getClass();
        this.a.g(iwg.a(ra2.LONG_ARRAY, str), list);
    }

    @Override // defpackage.a1s
    public final List K() {
        return this.b.K();
    }

    @Override // defpackage.wtw
    public final auw a() {
        return this.c;
    }

    @Override // defpackage.wtw
    public final boolean c() {
        return this.a.c();
    }

    @Override // defpackage.wtw
    public final void e(k92 k92Var) {
        k92Var.getClass();
        nt2 nt2VarM = b3j.M(k92Var);
        String str = nt2VarM.b;
        int length = str.length();
        StatusCode statusCode = nt2VarM.a;
        l1v l1vVar = this.a;
        if (length == 0) {
            l1vVar.H(statusCode, "");
        } else {
            l1vVar.H(statusCode, str);
        }
    }

    @Override // defpackage.la2
    public final Map getAttributes() {
        return this.b.getAttributes();
    }

    @Override // defpackage.a1s
    public final List getLinks() {
        return this.b.getLinks();
    }

    @Override // defpackage.a1s
    public final String getName() {
        return this.b.getName();
    }

    @Override // defpackage.a1s
    public final auw getParent() {
        return this.b.b;
    }

    @Override // defpackage.a1s
    public final k92 getStatus() {
        return this.b.getStatus();
    }

    @Override // defpackage.a1s
    public final Long j() {
        return this.b.j();
    }

    @Override // defpackage.vb2
    public final void k(double d, String str) {
        str.getClass();
        this.a.C(d, str);
    }

    @Override // defpackage.vb2
    public final void l(String str, ArrayList arrayList) {
        str.getClass();
        this.a.g(iwg.a(ra2.DOUBLE_ARRAY, str), arrayList);
    }

    @Override // defpackage.vb2
    public final void p(String str, boolean z) {
        str.getClass();
        this.a.J(str, z);
    }

    @Override // defpackage.wtw
    public final void r(long j) {
        this.a.y(j);
    }

    @Override // defpackage.vb2
    public final void s(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.a.o(str, str2);
    }

    @Override // defpackage.wtw
    public final void setName(String str) {
        str.getClass();
        this.a.d(str);
    }

    @Override // defpackage.a1s
    public final long t() {
        return this.b.d;
    }

    @Override // defpackage.vb2
    public final void u(long j, String str) {
        str.getClass();
        this.a.w(j, str);
    }

    @Override // defpackage.yuw
    public final void v(auw auwVar, y7a y7aVar) {
        ld5 ld5Var = new ld5((byte) 0);
        y7aVar.invoke(ld5Var);
        this.a.E(((buw) auwVar).a, ((lb1) ld5Var.b).j());
    }

    @Override // defpackage.vb2
    public final void x(String str, byte[] bArr) {
        str.getClass();
    }

    @Override // defpackage.vb2
    public final void z(String str, kh1 kh1Var) {
        str.getClass();
        z0v.N(this, str, kh1Var);
    }
}
