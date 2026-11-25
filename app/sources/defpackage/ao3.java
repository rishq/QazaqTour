package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ao3 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ s2l c;
    public final /* synthetic */ Function0 d;
    public final /* synthetic */ o7l e;

    public /* synthetic */ ao3(s2l s2lVar, Function0 function0, o7l o7lVar, int i, byte b) {
        this.b = b;
        this.c = s2lVar;
        this.d = function0;
        this.e = o7lVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        o7l o7lVar = this.e;
        Function0 function0 = this.d;
        s2l s2lVar = this.c;
        rk5 rk5Var = (rk5) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                s2lVar.m(p45.i0(385), rk5Var, o7lVar, function0);
                break;
            default:
                s2lVar.x(p45.i0(385), rk5Var, o7lVar, function0);
                break;
        }
        return Unit.a;
    }
}
