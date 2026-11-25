package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class moh implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Function0 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ o7l e;

    public /* synthetic */ moh(int i, o7l o7lVar, Function0 function0, boolean z) {
        this.b = (byte) 1;
        this.c = function0;
        this.d = z;
        this.e = o7lVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        rk5 rk5Var = (rk5) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                yqk.n(p45.i0(1), rk5Var, this.e, this.c, this.d);
                break;
            case 1:
                yqk.i(p45.i0(1), rk5Var, this.e, this.c, this.d);
                break;
            case 2:
                rzi.i(p45.i0(1), rk5Var, this.e, this.c, this.d);
                break;
            case 3:
                gfj.g(p45.i0(1), rk5Var, this.e, this.c, this.d);
                break;
            case 4:
                aij.n(p45.i0(1), rk5Var, this.e, this.c, this.d);
                break;
            default:
                pgj.v(p45.i0(1), rk5Var, this.e, this.c, this.d);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ moh(boolean z, Function0 function0, o7l o7lVar, int i, byte b) {
        this.b = b;
        this.d = z;
        this.c = function0;
        this.e = o7lVar;
    }
}
