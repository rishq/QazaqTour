package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class clg implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Function1 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ int e;

    public /* synthetic */ clg(int i, Function1 function1, boolean z) {
        this.b = (byte) 1;
        this.c = function1;
        this.d = z;
        this.e = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        rk5 rk5Var = (rk5) obj;
        ((Integer) obj2).intValue();
        switch (b) {
            case 0:
                c5q.j(p45.i0(this.e | 1), rk5Var, this.c, this.d);
                break;
            case 1:
                lwi.h(p45.i0(this.e | 1), rk5Var, this.c, this.d);
                break;
            default:
                x2j.s(p45.i0(this.e | 1), rk5Var, this.c, this.d);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ clg(boolean z, Function1 function1, int i, byte b) {
        this.b = b;
        this.d = z;
        this.c = function1;
        this.e = i;
    }
}
