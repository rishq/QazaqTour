package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class xx2 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Function0 d;
    public final /* synthetic */ o7l e;
    public final /* synthetic */ int f;

    public /* synthetic */ xx2(int i, o7l o7lVar, Function0 function0, boolean z) {
        this.b = (byte) 4;
        this.c = z;
        this.e = o7lVar;
        this.d = function0;
        this.f = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        rk5 rk5Var = (rk5) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                j62.d(p45.i0(this.f | 1), rk5Var, this.e, this.d, this.c);
                break;
            case 1:
                hj30.n(p45.i0(this.f | 1), rk5Var, this.e, this.d, this.c);
                break;
            case 2:
                d8j.h(p45.i0(this.f | 1), rk5Var, this.e, this.d, this.c);
                break;
            case 3:
                d8j.a(p45.i0(this.f | 1), rk5Var, this.e, this.d, this.c);
                break;
            case 4:
                egj.J(p45.i0(this.f | 1), rk5Var, this.e, this.d, this.c);
                break;
            case 5:
                szi.p(p45.i0(this.f | 1), rk5Var, this.e, this.d, this.c);
                break;
            default:
                waj.E(p45.i0(this.f | 1), rk5Var, this.e, this.d, this.c);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ xx2(Function0 function0, boolean z, o7l o7lVar, int i, byte b) {
        this.b = b;
        this.d = function0;
        this.c = z;
        this.e = o7lVar;
        this.f = i;
    }

    public /* synthetic */ xx2(boolean z, Function0 function0, o7l o7lVar, int i, byte b) {
        this.b = b;
        this.c = z;
        this.d = function0;
        this.e = o7lVar;
        this.f = i;
    }
}
