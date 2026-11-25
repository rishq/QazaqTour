package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class dxk implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Function1 c;
    public final /* synthetic */ ejd d;

    public /* synthetic */ dxk(Function1 function1, ejd ejdVar, byte b) {
        this.b = b;
        this.c = function1;
        this.d = ejdVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        ejd ejdVar = this.d;
        Function1 function1 = this.c;
        switch (b) {
            case 0:
                function1.invoke(new pzv(new vxk((oyk) ((nqw) ejdVar.a).getValue())));
                function1.invoke(new a0w((oyk) ((nqw) ejdVar.a).getValue()));
                break;
            default:
                function1.invoke(new pzv(new uxk((oyk) ((nqw) ejdVar.a).getValue())));
                function1.invoke(zzv.a);
                break;
        }
        return Unit.a;
    }
}
