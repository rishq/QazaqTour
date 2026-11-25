package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class og2 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Function1 d;
    public final /* synthetic */ o7l e;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ og2(int i, int i2, o7l o7lVar, Function1 function1) {
        this.b = (byte) 3;
        this.e = o7lVar;
        this.d = function1;
        this.c = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        rk5 rk5Var = (rk5) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                mwr.b(this.c, this.d, this.e, rk5Var, p45.i0(1));
                break;
            case 1:
                uf30.t(this.c, this.d, this.e, rk5Var, p45.i0(385));
                break;
            case 2:
                c5q.m(this.c, this.d, this.e, rk5Var, p45.i0(1));
                break;
            default:
                int iI0 = p45.i0(1);
                boolean z = this.c;
                mri.e(iI0, z ? 1 : 0, rk5Var, this.e, this.d);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ og2(boolean z, Function1 function1, o7l o7lVar, int i, byte b) {
        this.b = b;
        this.c = z;
        this.d = function1;
        this.e = o7lVar;
    }
}
