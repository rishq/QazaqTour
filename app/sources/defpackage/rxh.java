package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.a;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class rxh implements qro {
    public final opv a;
    public final ybj b;

    public rxh(b00 b00Var) {
        this.a = new opv(b00Var, jy9.J, new hlg(null));
        this.b = new ybj((fcj) b00Var.a, new ConcurrentHashMap(3, 1.0f, 2), new dy8((byte) 22), (byte) 0);
    }

    @Override // defpackage.qro
    public final boolean a(evd evdVar) {
        evdVar.getClass();
        return false;
    }

    @Override // defpackage.qro
    public final List b(evd evdVar) {
        evdVar.getClass();
        return a.c(d(evdVar));
    }

    @Override // defpackage.qro
    public final void c(evd evdVar, ArrayList arrayList) {
        evdVar.getClass();
        arrayList.add(d(evdVar));
    }

    public final qxh d(evd evdVar) throws Throwable {
        evdVar.getClass();
        Object objInvoke = this.b.invoke(new zbj(evdVar, new y5h((Object) this, (Object) new vns(evdVar), (byte) 9)));
        if (objInvoke != null) {
            return (qxh) objInvoke;
        }
        ybj.a(3);
        throw null;
    }

    @Override // defpackage.qro
    public final Collection j(evd evdVar, Function1 function1) {
        evdVar.getClass();
        Collection collection = (List) d(evdVar).m.invoke();
        if (collection == null) {
            collection = y9a.b;
        }
        return collection;
    }

    public final String toString() {
        return "LazyJavaPackageFragmentProvider of module " + ((aal) ((b00) this.a.b).h);
    }
}
