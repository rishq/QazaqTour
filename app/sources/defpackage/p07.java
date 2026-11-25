package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class p07 implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Function1 c;
    public final /* synthetic */ Function0 d;

    public /* synthetic */ p07(Function0 function0, Function1 function1, byte b) {
        this.b = b;
        this.d = function0;
        this.c = function1;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        Function0 function0 = this.d;
        Function1 function1 = this.c;
        switch (b) {
            case 0:
                function1.invoke(hzt.a);
                function0.invoke();
                break;
            case 1:
                function1.invoke(p3m.b);
                function0.invoke();
                break;
            case 2:
                function0.invoke();
                function1.invoke(pwq.a);
                break;
            case 3:
                function0.invoke();
                function1.invoke(qwq.a);
                break;
            case 4:
                function1.invoke(czt.a);
                function0.invoke();
                break;
            case 5:
                function1.invoke(ezt.a);
                function0.invoke();
                break;
            case 6:
                function1.invoke(function0.invoke());
                break;
            case 7:
                function1.invoke(wet.a);
                function0.invoke();
                break;
            case 8:
                function0.invoke();
                function1.invoke(ekt.a);
                break;
            case 9:
                function0.invoke();
                function1.invoke(new oot(sot.CLEAR_SEARCH, tot.EMPTY_RESULTS));
                break;
            case 10:
                function0.invoke();
                function1.invoke(new oot(sot.CLEAR_FILTERS, tot.EMPTY_RESULTS));
                break;
            case 11:
                function1.invoke(elo.a);
                function0.invoke();
                break;
            case 12:
                function1.invoke(chq.a);
                function0.invoke();
                break;
            case 13:
                function1.invoke(nzt.a);
                function0.invoke();
                break;
            default:
                function1.invoke(wlo.a);
                function0.invoke();
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ p07(Function1 function1, Function0 function0, byte b) {
        this.b = b;
        this.c = function1;
        this.d = function0;
    }
}
