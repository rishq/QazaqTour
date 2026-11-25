package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class kxt implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ o7l c;
    public final /* synthetic */ Function1 d;
    public final /* synthetic */ Function0 e;

    public /* synthetic */ kxt(int i, o7l o7lVar, Function0 function0, Function1 function1) {
        this.b = (byte) 1;
        this.c = o7lVar;
        this.d = function1;
        this.e = function0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        rk5 rk5Var = (rk5) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                d8j.t(p45.i0(1), rk5Var, this.c, this.e, this.d);
                break;
            case 1:
                egj.P(p45.i0(1), rk5Var, this.c, this.e, this.d);
                break;
            default:
                uhj.r(p45.i0(385), rk5Var, this.c, this.e, this.d);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ kxt(Function1 function1, Function0 function0, o7l o7lVar, int i, byte b) {
        this.b = b;
        this.d = function1;
        this.e = function0;
        this.c = o7lVar;
    }
}
