package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a4w implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ tfg c;
    public final /* synthetic */ Function1 d;
    public final /* synthetic */ o7l e;
    public final /* synthetic */ int f;

    public /* synthetic */ a4w(tfg tfgVar, o7l o7lVar, Function1 function1, int i) {
        this.b = (byte) 0;
        this.c = tfgVar;
        this.e = o7lVar;
        this.d = function1;
        this.f = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        int i = this.f;
        o7l o7lVar = this.e;
        Function1 function1 = this.d;
        tfg tfgVar = this.c;
        rk5 rk5Var = (rk5) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                s9j.g(p45.i0(i | 1), rk5Var, tfgVar, o7lVar, function1);
                break;
            case 1:
                mri.w(p45.i0(i | 1), rk5Var, tfgVar, o7lVar, function1);
                break;
            default:
                mri.x(p45.i0(i | 1), rk5Var, tfgVar, o7lVar, function1);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ a4w(tfg tfgVar, Function1 function1, o7l o7lVar, int i, byte b) {
        this.b = b;
        this.c = tfgVar;
        this.d = function1;
        this.e = o7lVar;
        this.f = i;
    }
}
