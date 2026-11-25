package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class wth implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Function1 c;
    public final /* synthetic */ int d;

    public /* synthetic */ wth(Function1 function1, int i, byte b) {
        this.b = b;
        this.c = function1;
        this.d = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        int i = this.d;
        Function1 function1 = this.c;
        switch (b) {
            case 0:
                function1.invoke(Integer.valueOf(i));
                return Boolean.TRUE;
            case 1:
                function1.invoke(Integer.valueOf(i));
                return Unit.a;
            case 2:
                if (function1 != null) {
                    function1.invoke(Integer.valueOf(i));
                }
                return Unit.a;
            case 3:
                function1.invoke(Integer.valueOf(i));
                return Unit.a;
            case 4:
                function1.invoke(Integer.valueOf(i));
                return Unit.a;
            case 5:
                function1.invoke(Integer.valueOf(i));
                return Unit.a;
            case 6:
                function1.invoke(Integer.valueOf(i - 1));
                return Unit.a;
            default:
                function1.invoke(Integer.valueOf(i + 1));
                return Unit.a;
        }
    }
}
