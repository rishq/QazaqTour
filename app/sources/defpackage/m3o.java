package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class m3o implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ n3o c;

    public /* synthetic */ m3o(n3o n3oVar, byte b) {
        this.b = b;
        this.c = n3oVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        n3o n3oVar = this.c;
        switch (b) {
            case 0:
                synchronized (n3o.g) {
                    n3o.f.remove(((oqp) n3oVar.e.getValue()).b.r());
                }
                return Unit.a;
            default:
                da8 da8Var = n3oVar.d;
                oqp oqpVar = (oqp) da8Var.invoke();
                if (e.c(oqpVar) != -1) {
                    return pk5.E(oqpVar.b.r(), true);
                }
                i1f.v("OkioStorage requires absolute paths, but did not get an absolute path from producePath = ", da8Var, ", instead got ", oqpVar);
                return null;
        }
    }
}
