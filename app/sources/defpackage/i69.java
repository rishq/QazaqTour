package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class i69 implements ceh, cgl {
    public final ceh b;
    public final x9l c;
    public final xvh d;
    public final xvh e;

    public i69(ceh cehVar, x9l x9lVar) {
        this.b = cehVar;
        this.c = x9lVar;
        f2i f2iVar = f2i.PUBLICATION;
        this.d = myh.a(f2iVar, new h69(this, (byte) 0));
        this.e = myh.a(f2iVar, new h69(this, (byte) 1));
    }

    @Override // defpackage.ceh
    public final String A() {
        String strB = this.c.getName().b();
        strB.getClass();
        return strB;
    }

    @Override // defpackage.ceh
    public final List c() {
        return (List) this.e.getValue();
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
        return (List) this.d.getValue();
    }

    @Override // defpackage.ceh
    public final Collection h() {
        return this.b.h();
    }

    @Override // defpackage.ceh
    public final int hashCode() {
        return this.b.hashCode() * 31;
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
        return y69.g(this.c).a.a;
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
