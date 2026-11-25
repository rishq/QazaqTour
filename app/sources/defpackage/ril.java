package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ril {
    public final /* synthetic */ acr a;
    public final /* synthetic */ String b;

    public /* synthetic */ ril(acr acrVar, String str) {
        this.a = acrVar;
        this.b = str;
    }

    public final void a(Object obj) {
        Object lg20Var;
        Object jg20Var;
        xh10 xh10Var = (xh10) obj;
        xh10Var.getClass();
        String str = this.b;
        str.getClass();
        if ((xh10Var instanceof sh10) || (xh10Var instanceof th10) || (xh10Var instanceof rh10)) {
            lg20Var = new lg20(str);
        } else {
            if (xh10Var instanceof wh10) {
                qil qilVar = ((wh10) xh10Var).a;
                jg20Var = new kg20(str, qilVar.a, qilVar.b);
            } else if (xh10Var instanceof vh10) {
                lg20Var = new mg20(str);
            } else {
                if (!(xh10Var instanceof uh10)) {
                    k530.a();
                    return;
                }
                Exception exc = ((uh10) xh10Var).a;
                if (exc instanceof CancellationException) {
                    lg20Var = new ig20(str);
                } else {
                    jg20Var = new jg20(str, exc);
                }
            }
            lg20Var = jg20Var;
        }
        this.a.mo44trySendJP2dKIU(lg20Var);
    }
}
