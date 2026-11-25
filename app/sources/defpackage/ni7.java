package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ni7 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Function1 c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ ni7(Function1 function1, boolean z) {
        this.b = (byte) 1;
        this.c = function1;
        this.d = z;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        Function1 function1 = this.c;
        boolean z = this.d;
        switch (b) {
            case 0:
                u330 u330Var = (u330) obj;
                u330Var.getClass();
                if (z) {
                    function1.invoke(u330Var);
                }
                break;
            case 1:
                ((Boolean) obj).booleanValue();
                function1.invoke(Boolean.valueOf(!z));
                break;
            default:
                ((j72) obj).getClass();
                if (z) {
                    function1.invoke(chq.a);
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ ni7(byte b, Function1 function1, boolean z) {
        this.b = b;
        this.d = z;
        this.c = function1;
    }
}
