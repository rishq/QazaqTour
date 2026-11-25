package defpackage;

import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class uhn extends ddw implements m5e {
    public final /* synthetic */ byte b;
    public final njn c;
    public final Object d;

    public uhn(qgn qgnVar) {
        this.b = (byte) 1;
        this.c = qgnVar;
        this.d = new e5e((byte) 0);
    }

    @Override // defpackage.m5e
    public final qgn b() {
        byte b = this.b;
        Object obj = this.d;
        njn njnVar = this.c;
        switch (b) {
            case 0:
                return new shn(njnVar, obj, (byte) 0);
            default:
                return new shn((qgn) njnVar, (e5e) obj, (byte) 3);
        }
    }

    @Override // defpackage.ddw
    public final void k(hfw hfwVar) {
        byte b = this.b;
        njn njnVar = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                njnVar.b(new thn(hfwVar, obj));
                break;
            default:
                try {
                    ((qgn) njnVar).b(new qe5(hfwVar, (Collection) ((e5e) obj).call(), (byte) 3));
                } catch (Throwable th) {
                    hvo.K(th);
                    v9a.error(th, hfwVar);
                    return;
                }
                break;
        }
    }

    public uhn(qgn qgnVar, Object obj) {
        this.b = (byte) 0;
        this.c = qgnVar;
        this.d = obj;
    }
}
