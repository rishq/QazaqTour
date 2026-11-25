package defpackage;

import java.util.ArrayList;
import java.util.logging.Logger;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class pd5 implements lhj {
    public final xp30 b;
    public final xh c;
    public final md5 d;
    public kco e;
    public final ld5 f;

    public pd5(xp30 xp30Var) {
        xp30Var.getClass();
        this.b = xp30Var;
        Logger logger = c1v.f;
        this.c = new xh((byte) 5);
        this.d = new md5();
        this.f = new ld5((byte) 0);
    }

    @Override // defpackage.lhj
    public final void e(kco kcoVar) {
        this.e = kcoVar;
    }

    @Override // defpackage.mat
    public final void f(fco fcoVar) {
        fcoVar.invoke(this.f);
    }

    @Override // defpackage.lhj
    public final void h(Function1 function1) {
        this.b.getClass();
        ((ArrayList) this.c.c).add(new xbo((afj) ((fco) function1).invoke(new od5((byte) 0))));
    }
}
