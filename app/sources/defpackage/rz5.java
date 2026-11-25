package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class rz5 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Function0 d;
    public final /* synthetic */ Function0 e;
    public final /* synthetic */ int f;

    public /* synthetic */ rz5(int i, boolean z, Function0 function0, Function0 function1, int i2) {
        this.b = (byte) 0;
        this.f = i;
        this.c = z;
        this.d = function0;
        this.e = function1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.b) {
            case 0:
                ((Integer) obj2).getClass();
                int iI0 = p45.i0(1);
                hvo.b(this.f, this.c, this.d, this.e, (rk5) obj, iI0);
                break;
            case 1:
                ((Integer) obj2).intValue();
                mwr.t(p45.i0(this.f | 1), (rk5) obj, this.d, this.e, this.c);
                break;
            case 2:
                ((Integer) obj2).intValue();
                iaj.b(p45.i0(this.f | 1), (rk5) obj, this.d, this.e, this.c);
                break;
            case 3:
                ((Integer) obj2).intValue();
                rzi.p(p45.i0(this.f | 1), (rk5) obj, this.d, this.e, this.c);
                break;
            default:
                ((Integer) obj2).intValue();
                qej.e(p45.i0(this.f | 1), (rk5) obj, this.d, this.e, this.c);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ rz5(boolean z, Function0 function0, Function0 function1, int i, byte b) {
        this.b = b;
        this.c = z;
        this.d = function0;
        this.e = function1;
        this.f = i;
    }
}
