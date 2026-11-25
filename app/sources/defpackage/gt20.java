package defpackage;

import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class gt20 extends bl20 implements a6x, hxa {
    public final /* synthetic */ b6x c;
    public final /* synthetic */ dl20 d;
    public final tnt e;
    public final s0o f;
    public final e6x g;
    public final e6x h;

    public gt20(kmu kmuVar, p8b p8bVar, tnt tntVar, s0o s0oVar, xk9 xk9Var) {
        s0oVar.getClass();
        xk9Var.getClass();
        this.c = new b6x(new ht20(new LinkedHashMap(), y9a.b));
        this.d = new dl20(p8bVar, 2);
        this.e = tntVar;
        this.f = s0oVar;
        e6x e6xVarO = al6.O(null);
        this.g = e6xVarO;
        this.h = e6xVarO;
    }

    @Override // defpackage.a6x
    /* JADX INFO: renamed from: B6, reason: merged with bridge method [inline-methods] */
    public final ht20 U4() {
        return (ht20) this.c.U4();
    }

    public final void C6(List list) {
        list.getClass();
        ln1.f0(a930.G(this), null, null, new qh10(this, list, null, (byte) 12), 3);
    }

    @Override // defpackage.a6x
    public final void I4(Function1 function1) {
        this.c.I4(function1);
    }

    @Override // defpackage.hxa
    public final void K2(Function0 function0) {
        this.d.K2(function0);
    }
}
