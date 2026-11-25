package defpackage;

import com.alltrails.shared.tooltips.domain.Tooltip;
import kotlin.Unit;
import kotlin.collections.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class zfm implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Function1 c;
    public final /* synthetic */ dpm d;
    public final /* synthetic */ Function1 e;

    public /* synthetic */ zfm(Function1 function1, dpm dpmVar, Function1 function2, byte b) {
        this.b = b;
        this.c = function1;
        this.d = dpmVar;
        this.e = function2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        wyt wytVar = wyt.b;
        hn5 hn5Var = hn5.b;
        Function1 function1 = this.e;
        dpm dpmVar = this.d;
        Function1 function2 = this.c;
        switch (b) {
            case 0:
                function2.invoke(hn5Var);
                function2.invoke(wytVar);
                f7w f7wVar = f7w.Expanded;
                f7wVar.getClass();
                dpmVar.a.b(f7wVar);
                function1.invoke(a.c(Tooltip.Navigator.KeepScreenOn.INSTANCE));
                break;
            default:
                function2.invoke(hn5Var);
                function2.invoke(wytVar);
                f7w f7wVar2 = f7w.Expanded;
                f7wVar2.getClass();
                dpmVar.a.b(f7wVar2);
                function1.invoke(a.c(Tooltip.Navigator.KeepScreenOn.INSTANCE));
                break;
        }
        return Unit.a;
    }
}
