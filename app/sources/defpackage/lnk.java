package defpackage;

import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class lnk implements uin, x3e {
    public final /* synthetic */ qnk b;

    public /* synthetic */ lnk(qnk qnkVar) {
        this.b = qnkVar;
    }

    @Override // defpackage.x3e
    public Object apply(Object obj) {
        this.b.h.a().e(qnk.q, "Unable to retrieve users for sync", (Throwable) obj, Collections.EMPTY_MAP, Collections.EMPTY_SET);
        return whn.b;
    }

    @Override // defpackage.uin
    public void f(ihn ihnVar) {
        qnk qnkVar = this.b;
        qnkVar.h.a().a(qnk.q, "performSyncObservable", Collections.EMPTY_MAP, Collections.EMPTY_SET);
        qnkVar.v();
        nnk nnkVar = new nnk(qnkVar, (byte) 1);
        vnh vnhVar = new vnh(new sni(), new w13((Object) qnkVar, (Object) ihnVar, (byte) 3), new o63(qnkVar, ihnVar, (byte) 4));
        try {
            ihn ihnVar2 = new ihn(vnhVar);
            vnhVar.c(ihnVar2);
            try {
                nnkVar.f(ihnVar2);
            } catch (Throwable th) {
                hvo.K(th);
                ihnVar2.b(th);
            }
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th2) {
            hvo.K(th2);
            eo1.E(th2);
            NullPointerException nullPointerException = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
            nullPointerException.initCause(th2);
            throw nullPointerException;
        }
    }
}
