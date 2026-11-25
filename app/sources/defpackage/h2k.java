package defpackage;

import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class h2k implements Function1 {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ Function0 c;
    public final /* synthetic */ Function0 d;
    public final /* synthetic */ uhl e;

    public /* synthetic */ h2k(uhl uhlVar, Function0 function0, Function0 function1) {
        this.e = uhlVar;
        this.c = function0;
        this.d = function1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        uhl uhlVar = this.e;
        Function0 function0 = this.d;
        Function0 function1 = this.c;
        switch (b) {
            case 0:
                Boolean bool = (Boolean) obj;
                boolean zBooleanValue = bool.booleanValue();
                uhlVar.setValue(bool);
                if (zBooleanValue) {
                    function1.invoke();
                } else {
                    function0.invoke();
                }
                break;
            default:
                ((guh) obj).getClass();
                View view = (View) function1.invoke();
                if (view != null && q6c.s(view)) {
                    function0.invoke();
                    uhlVar.setValue(Boolean.TRUE);
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ h2k(Function0 function0, Function0 function1, uhl uhlVar) {
        this.c = function0;
        this.d = function1;
        this.e = uhlVar;
    }
}
