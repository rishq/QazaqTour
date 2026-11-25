package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class mgp implements Function2 {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ Function0 c;
    public final /* synthetic */ o7l d;
    public final /* synthetic */ gh5 e;
    public final /* synthetic */ int f;

    public /* synthetic */ mgp(o7l o7lVar, Function0 function0, gh5 gh5Var, int i) {
        this.d = o7lVar;
        this.c = function0;
        this.e = gh5Var;
        this.f = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        int i = this.f;
        gh5 gh5Var = this.e;
        o7l o7lVar = this.d;
        Function0 function0 = this.c;
        rk5 rk5Var = (rk5) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                wgj.b(p45.i0(i | 1), gh5Var, rk5Var, o7lVar, function0);
                break;
            default:
                j2r.b(p45.i0(i | 1), gh5Var, rk5Var, o7lVar, function0);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ mgp(Function0 function0, o7l o7lVar, gh5 gh5Var, int i) {
        this.c = function0;
        this.d = o7lVar;
        this.e = gh5Var;
        this.f = i;
    }
}
