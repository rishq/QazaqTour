package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class dhy implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ vws c;
    public final /* synthetic */ Function1 d;

    public /* synthetic */ dhy(vws vwsVar, Function1 function1, byte b) {
        this.b = b;
        this.c = vwsVar;
        this.d = function1;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        hmo hmoVar = hmo.a;
        gmo gmoVar = gmo.a;
        Function1 function1 = this.d;
        vws vwsVar = this.c;
        switch (b) {
            case 0:
                rws rwsVar = vwsVar.d;
                if (rwsVar instanceof nws) {
                    function1.invoke(new hlo(gmoVar));
                } else if (rwsVar instanceof ows) {
                    function1.invoke(new hlo(hmoVar));
                } else if (!(rwsVar instanceof qws)) {
                    k530.a();
                    return null;
                }
                return Unit.a;
            default:
                rws rwsVar2 = vwsVar.d;
                if (rwsVar2 instanceof nws) {
                    function1.invoke(gmoVar);
                } else if (rwsVar2 instanceof ows) {
                    function1.invoke(hmoVar);
                } else if (!(rwsVar2 instanceof qws)) {
                    k530.a();
                    return null;
                }
                return Unit.a;
        }
    }
}
