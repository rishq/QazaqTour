package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class tjy extends du8 implements fm5, ejy {
    public zxm r;
    public Function1 s;
    public Function1 t;
    public Function1 u;
    public y1x v;
    public final k49 w = pqw.b(new h0x(this, (byte) 8));
    public zis x = zis.e;

    public tjy(zxm zxmVar, Function1 function1, Function1 function2, Function1 function3) {
        this.r = zxmVar;
        this.s = function1;
        this.t = function2;
        this.u = function3;
    }

    @Override // defpackage.ejy
    public final djy C() {
        return (djy) this.w.getValue();
    }

    @Override // defpackage.n7l
    public final void U0() {
        zxm zxmVar = this.r;
        zxmVar.d = b1z.Attached;
        zxmVar.c = this;
    }

    @Override // defpackage.ejy
    public final long V(guh guhVar) {
        return Z(guhVar).e();
    }

    @Override // defpackage.n7l
    public final void V0() {
        zxm zxmVar = this.r;
        zxmVar.d = b1z.Detached;
        zxmVar.c = null;
    }

    @Override // defpackage.ejy
    public final zis Z(guh guhVar) {
        if (!this.o) {
            return this.x;
        }
        zis zisVar = (zis) this.u.invoke(guhVar);
        if (zisVar == null) {
            return this.x;
        }
        this.x = zisVar;
        return zisVar;
    }
}
