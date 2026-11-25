package defpackage;

import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class c6 implements y210 {
    public final /* synthetic */ b89 b;

    public c6(b89 b89Var) {
        this.b = b89Var;
    }

    @Override // defpackage.y210
    public final do4 C() {
        return this.b;
    }

    @Override // defpackage.y210
    public final boolean E() {
        return true;
    }

    @Override // defpackage.y210
    public final Collection c() {
        Collection collectionC = this.b.s0().c0().c();
        collectionC.getClass();
        return collectionC;
    }

    @Override // defpackage.y210
    public final zkh d() {
        return y69.i(this.b).d();
    }

    @Override // defpackage.y210
    public final List getParameters() {
        List list = this.b.r;
        if (list != null) {
            return list;
        }
        Intrinsics.l("typeConstructorParameters");
        throw null;
    }

    public final String toString() {
        return "[typealias " + this.b.getName().b() + ']';
    }
}
