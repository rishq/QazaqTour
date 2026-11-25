package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class k2v implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ uhl c;
    public final /* synthetic */ String d;
    public final /* synthetic */ Function1 e;

    public /* synthetic */ k2v(uhl uhlVar, String str, Function1 function1, byte b) {
        this.b = b;
        this.c = uhlVar;
        this.d = str;
        this.e = function1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        Function1 function1 = this.e;
        String str = this.d;
        uhl uhlVar = this.c;
        vly vlyVar = (vly) obj;
        switch (b) {
            case 0:
                vlyVar.getClass();
                uhlVar.setValue(vlyVar);
                vf1 vf1Var = vlyVar.a;
                if (!Intrinsics.f(vf1Var.c, str)) {
                    function1.invoke(vf1Var.c);
                }
                break;
            case 1:
                vlyVar.getClass();
                uhlVar.setValue(vlyVar);
                vf1 vf1Var2 = vlyVar.a;
                if (!Intrinsics.f(vf1Var2.c, str)) {
                    function1.invoke(vf1Var2.c);
                }
                break;
            default:
                vlyVar.getClass();
                uhlVar.setValue(vlyVar);
                vf1 vf1Var3 = vlyVar.a;
                if (!Intrinsics.f(vf1Var3.c, str)) {
                    function1.invoke(vf1Var3.c);
                }
                break;
        }
        return Unit.a;
    }
}
