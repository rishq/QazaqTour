package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class de5 extends xd5 {
    public final /* synthetic */ byte b;
    public final Object c;

    public /* synthetic */ de5(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    @Override // defpackage.xd5
    public final void j(oe5 oe5Var) {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                try {
                    Iterator it = ((ArrayList) obj).iterator();
                    cn1.d0(it, "The iterator returned is null");
                    ce5 ce5Var = new ce5(oe5Var, it);
                    oe5Var.c(ce5Var.d);
                    ce5Var.b();
                } catch (Throwable th) {
                    hvo.K(th);
                    v9a.error(th, oe5Var);
                    return;
                }
                break;
            case 1:
                ee5 ee5Var = new ee5(oe5Var, (byte) 0);
                oe5Var.c(ee5Var);
                try {
                    ((pe5) obj).d(ee5Var);
                } catch (Throwable th2) {
                    hvo.K(th2);
                    ee5Var.onError(th2);
                    return;
                }
                break;
            case 2:
                cj9 e74Var = new e74(cn1.d, (byte) 2);
                oe5Var.c(e74Var);
                try {
                    ((wb) obj).run();
                    if (!e74Var.isDisposed()) {
                        oe5Var.a();
                    }
                    break;
                } catch (Throwable th3) {
                    hvo.K(th3);
                    if (e74Var.isDisposed()) {
                        eo1.E(th3);
                        return;
                    } else {
                        oe5Var.onError(th3);
                        return;
                    }
                }
                break;
            default:
                ((ddw) obj).j(new s0f((Object) oe5Var, (byte) 19));
                break;
        }
    }
}
