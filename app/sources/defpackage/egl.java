package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class egl implements ceh, cgl {
    public final ieh b;
    public final jn4 c;
    public final xvh d;
    public final xvh e;
    public final xvh f;

    public egl(ieh iehVar, jn4 jn4Var) {
        this.b = iehVar;
        this.c = jn4Var;
        f2i f2iVar = f2i.PUBLICATION;
        this.d = myh.a(f2iVar, new dgl(this, (byte) 0));
        this.e = myh.a(f2iVar, new dgl(this, (byte) 1));
        this.f = myh.a(f2iVar, new dgl(this, (byte) 2));
    }

    @Override // defpackage.ceh
    public final String A() {
        String strB = this.c.f().b();
        strB.getClass();
        return strB;
    }

    @Override // defpackage.ceh
    public final List c() {
        return (List) this.f.getValue();
    }

    @Override // defpackage.ceh
    public final Collection e() {
        return this.b.e();
    }

    public final boolean equals(Object obj) {
        if (obj instanceof cgl) {
            return this.b.equals(((cgl) obj).u());
        }
        return false;
    }

    @Override // defpackage.ceh
    public final boolean g() {
        return this.b.g();
    }

    @Override // defpackage.zdh
    public final List getAnnotations() {
        return this.b.getAnnotations();
    }

    @Override // defpackage.ceh, defpackage.lgh
    public final List getTypeParameters() {
        return ((a410) this.e.getValue()).a;
    }

    @Override // defpackage.ceh
    public final Collection h() {
        return this.b.h();
    }

    @Override // defpackage.ceh
    public final int hashCode() {
        return this.b.hashCode();
    }

    @Override // defpackage.ceh
    public final List i() {
        return this.b.i();
    }

    @Override // defpackage.ceh
    public final Object j() {
        return this.b.j();
    }

    @Override // defpackage.ceh
    public final boolean l() {
        return this.b.l();
    }

    @Override // defpackage.ceh
    public final boolean m() {
        return this.b.m();
    }

    @Override // defpackage.ceh
    public final boolean q(Object obj) {
        return this.b.q(obj);
    }

    @Override // defpackage.ceh
    public final Collection r() {
        return this.b.r();
    }

    @Override // defpackage.ceh
    public final String t() {
        return this.c.a().a.a;
    }

    public final String toString() {
        return "MutableCollectionKClass(" + this.b + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }

    @Override // defpackage.cgl
    public final ceh u() {
        return this.b;
    }

    @Override // defpackage.ceh
    public final boolean z() {
        return this.b.z();
    }
}
