package defpackage;

import android.content.Context;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class fa {
    public final Context a;
    public final q9w b;
    public final tb60 c;
    public final hm2 d;
    public final en2 e;
    public final rf2 f;

    public fa(Context context, q9w q9wVar, tb60 tb60Var, hm2 hm2Var, en2 en2Var, rf2 rf2Var) {
        q9wVar.getClass();
        rf2Var.getClass();
        this.a = context;
        this.b = q9wVar;
        this.c = tb60Var;
        this.d = hm2Var;
        this.e = en2Var;
        this.f = rf2Var;
    }

    public final void a() {
        hvo hvoVarH = this.c.H();
        if (!(hvoVarH instanceof y9)) {
            Continuation continuation = null;
            if (hvoVarH instanceof w9) {
                pi9 pi9Var = pi9.a;
                gn1.U(yn8.b, new ea(this, continuation, (byte) 0));
            } else if (!(hvoVarH instanceof x9)) {
                k530.a();
                return;
            } else {
                pi9 pi9Var2 = pi9.a;
                gn1.U(yn8.b, new l0(this, continuation, (byte) 2));
            }
        }
        ((of2) this.b).b(this.a, ml2.INSTANCE);
    }
}
