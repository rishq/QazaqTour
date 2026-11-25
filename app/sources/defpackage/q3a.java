package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class q3a implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Function1 c;
    public final /* synthetic */ dk2 d;
    public final /* synthetic */ o7l e;

    public /* synthetic */ q3a(dk2 dk2Var, Function1 function1, o7l o7lVar, int i) {
        this.b = (byte) 0;
        this.d = dk2Var;
        this.c = function1;
        this.e = o7lVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        Function1 function1 = this.c;
        o7l o7lVar = this.e;
        dk2 dk2Var = this.d;
        rk5 rk5Var = (rk5) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                e250.j(p45.i0(1), dk2Var, rk5Var, o7lVar, function1);
                break;
            case 1:
                cd2.l(p45.i0(1), dk2Var, rk5Var, o7lVar, function1);
                break;
            case 2:
                mri.c(p45.i0(1), dk2Var, rk5Var, o7lVar, function1);
                break;
            default:
                mri.c(p45.i0(1), dk2Var, rk5Var, o7lVar, function1);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ q3a(dk2 dk2Var, o7l o7lVar, Function1 function1, int i, byte b) {
        this.b = b;
        this.d = dk2Var;
        this.e = o7lVar;
        this.c = function1;
    }

    public /* synthetic */ q3a(Function1 function1, dk2 dk2Var, o7l o7lVar, int i) {
        this.b = (byte) 1;
        this.c = function1;
        this.d = dk2Var;
        this.e = o7lVar;
    }
}
