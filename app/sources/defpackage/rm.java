package defpackage;

import android.content.res.Resources;
import io.netty.handler.codec.http.HttpConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lrm;", "Lbl20;", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class rm extends bl20 {
    public final Resources c;
    public final e6x d;
    public final g1s e;

    public rm(cl00 cl00Var, Resources resources, ofy ofyVar) throws Exception {
        cl00Var.getClass();
        resources.getClass();
        ofyVar.getClass();
        this.c = resources;
        e6x e6xVarO = al6.O(sm.a);
        this.d = e6xVarO;
        this.e = oo3.s(e6xVarO);
        byte b = 0;
        lm lmVar = new lm((byte) 0);
        ofyVar.f(lmVar);
        try {
            laz lazVar = new laz(ofyVar, lmVar);
            ruw ruwVar = new ruw("init", lazVar.c);
            lvw lvwVar = new lvw(ofyVar, lmVar, ruwVar);
            ofyVar.o().n(lmVar, ruwVar, new hvw("init"));
            try {
                Continuation continuation = null;
                byte b2 = 2;
                uq50.O(new ced(j740.v(new nfd(new qm(new vpn(new jnu(cl00Var.g, HttpConstants.CR), (byte) 21), this, lvwVar, b), cl00Var.i, new mm(3, continuation, b))), new fl(this, continuation, b2), b2), a930.G(this));
                Unit unit = Unit.a;
                ofyVar.o().y(lmVar, ruwVar, new hvw("init"));
                ofyVar.c(lmVar);
            } catch (Throwable th) {
                lazVar.a.o().y(lazVar.b, lvwVar.c, new hvw("init"));
                throw th;
            }
        } catch (Exception e) {
            ofyVar.e(lmVar);
            throw e;
        }
    }
}
