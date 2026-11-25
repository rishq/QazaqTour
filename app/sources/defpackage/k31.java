package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class k31 implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Function0 c;

    public /* synthetic */ k31(Function0 function0, byte b) {
        this.b = b;
        this.c = function0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object fctVar;
        byte b = this.b;
        Function0 function0 = this.c;
        switch (b) {
            case 0:
                function0.invoke();
                break;
            case 1:
                function0.invoke();
                break;
            case 2:
                function0.invoke();
                break;
            case 3:
                function0.invoke();
                break;
            case 4:
                function0.invoke();
                break;
            case 5:
                function0.invoke();
                break;
            case 6:
                function0.invoke();
                break;
            case 7:
                function0.invoke();
                break;
            default:
                try {
                    ect ectVar = gct.c;
                    function0.invoke();
                    fctVar = Unit.a;
                } catch (Throwable th) {
                    ect ectVar2 = gct.c;
                    fctVar = new fct(th);
                }
                zk30 zk30Var = zk30.b;
                Throwable thB = gct.b(fctVar);
                if (thB != null) {
                    zk30Var.e(thB);
                }
                break;
        }
    }
}
