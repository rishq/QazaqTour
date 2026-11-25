package defpackage;

import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class pin extends ddw {
    public final /* synthetic */ byte b;
    public final Object c;

    public /* synthetic */ pin(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    @Override // defpackage.ddw
    public final void k(hfw hfwVar) {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ((qgn) obj).b(new umk(hfwVar));
                break;
            case 1:
                try {
                    ((ddw) ((lgw) ((x63) obj).call())).j(hfwVar);
                } catch (Throwable th) {
                    hvo.K(th);
                    v9a.error(th, hfwVar);
                    return;
                }
                break;
            case 2:
                try {
                    Object obj2 = ((j5e) obj).b;
                    cn1.d0(obj2, "Callable returned null throwable. Null values are generally not allowed in 2.x operators and sources.");
                    th = (Throwable) obj2;
                } catch (Throwable th2) {
                    th = th2;
                    hvo.K(th);
                }
                v9a.error(th, hfwVar);
                break;
            default:
                ngw ngwVar = new ngw(hfwVar);
                hfwVar.c(ngwVar);
                jj9.replace(ngwVar, ((qvu) obj).d(ngwVar, 1L, TimeUnit.SECONDS));
                break;
        }
    }
}
