package defpackage;

import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class shn extends z4 {
    public final /* synthetic */ byte c;
    public final Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ shn(njn njnVar, Object obj, byte b) {
        super(njnVar);
        this.c = b;
        this.d = obj;
    }

    @Override // defpackage.qgn
    public final void D(mzn mznVar) {
        byte b = this.c;
        njn njnVar = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                njnVar.b(new rhn(obj, mznVar));
                break;
            case 1:
                rc2 rc2Var = new rc2(mznVar, (oin) obj);
                mznVar.c((e74) rc2Var.e);
                njnVar.b(rc2Var);
                break;
            case 2:
                njnVar.b(new kjn(mznVar, (f84) obj));
                break;
            default:
                try {
                    njnVar.b(new umk(mznVar, (Collection) ((e5e) obj).call(), (byte) 8));
                } catch (Throwable th) {
                    hvo.K(th);
                    v9a.error(th, mznVar);
                    return;
                }
                break;
        }
    }
}
