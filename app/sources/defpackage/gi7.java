package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class gi7 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ short c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ gi7(r1w r1wVar, Function1 function1, w5x w5xVar, int i) {
        this.b = (byte) 4;
        this.d = r1wVar;
        this.f = function1;
        this.e = w5xVar;
        this.c = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        short s = this.c;
        Object obj3 = this.f;
        Object obj4 = this.e;
        Object obj5 = this.d;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                cm60.t((b2p) obj5, (zh7) obj4, (Function1) obj3, (rk5) obj, p45.i0(s | 1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                nat.s((wm9) obj5, (Function0) obj4, (Function0) obj3, (rk5) obj, p45.i0(s | 1));
                break;
            case 2:
                ((Integer) obj2).getClass();
                zfj.e((z4r) obj5, (Function0) obj4, (o7l) obj3, (rk5) obj, p45.i0(s | 1));
                break;
            case 3:
                ((Integer) obj2).getClass();
                iaj.n((vtk) obj5, (fgj) obj4, (Function1) obj3, (rk5) obj, p45.i0(s | 1));
                break;
            case 4:
                ((Integer) obj2).getClass();
                zwk.a((r1w) obj5, (Function1) obj3, (w5x) obj4, (rk5) obj, p45.i0(s | 1));
                break;
            case 5:
                ((Integer) obj2).getClass();
                baj.F((w1t) obj5, (rjo) obj4, (zko) obj3, (rk5) obj, p45.i0(s | 1));
                break;
            case 6:
                ((Integer) obj2).getClass();
                cd2.q((l1r) obj5, (o7l) obj4, (gh5) obj3, (rk5) obj, p45.i0(s | 1));
                break;
            case 7:
                ((Integer) obj2).getClass();
                d3j.n((u1w) obj5, (w5x) obj4, (Function1) obj3, (rk5) obj, p45.i0(s | 1));
                break;
            case 8:
                ((Integer) obj2).getClass();
                fti.A((ae9) obj5, (Function0) obj4, (Function0) obj3, (rk5) obj, p45.i0(s | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                ghj.A((Function0) obj5, (Function0) obj4, (Function0) obj3, (rk5) obj, p45.i0(s | 1));
                break;
        }
        return Unit.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ gi7(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.b = b;
        this.d = obj;
        this.e = obj2;
        this.f = obj3;
        this.c = i;
    }
}
