package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class drn implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Function1 c;
    public final /* synthetic */ vun d;

    public /* synthetic */ drn(vun vunVar, Function1 function1, byte b) {
        this.b = b;
        this.d = vunVar;
        this.c = function1;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        vun vunVar = this.d;
        Function1 function1 = this.c;
        switch (b) {
            case 0:
                String str = vunVar.b;
                if (str != null) {
                    function1.invoke(str);
                }
                break;
            case 1:
                function1.invoke(vunVar.a);
                break;
            case 2:
                String str2 = vunVar.b;
                if (str2 != null) {
                    function1.invoke(str2);
                }
                break;
            default:
                function1.invoke(vunVar.a);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ drn(Function1 function1, vun vunVar, byte b) {
        this.b = b;
        this.c = function1;
        this.d = vunVar;
    }
}
