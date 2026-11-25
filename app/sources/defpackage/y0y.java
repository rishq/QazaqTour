package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class y0y implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ y0y(int i, cls clsVar) {
        this.b = (byte) 8;
        this.c = i;
        this.d = clsVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        Object obj3 = this.d;
        int i = this.c;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                x9j.d((a1y) obj3, (rk5) obj, p45.i0(i | 1));
                return Unit.a;
            case 1:
                ((Integer) obj2).getClass();
                x9j.s((d1y) obj3, (rk5) obj, p45.i0(i | 1));
                return Unit.a;
            case 2:
                ((Integer) obj2).getClass();
                x9j.k((c1y) obj3, (rk5) obj, p45.i0(i | 1));
                return Unit.a;
            case 3:
                ((Integer) obj2).getClass();
                d8j.y((e9v) obj3, (rk5) obj, p45.i0(i | 1));
                return Unit.a;
            case 4:
                ((Integer) obj2).intValue();
                joz.c((koz) obj3, (rk5) obj, p45.i0(i | 1));
                return Unit.a;
            case 5:
                ((Integer) obj2).getClass();
                mri.a((lj00) obj3, (rk5) obj, p45.i0(i | 1));
                return Unit.a;
            case 6:
                ((Integer) obj2).getClass();
                u2j.y((rn) obj3, (rk5) obj, p45.i0(i | 1));
                return Unit.a;
            case 7:
                ((Integer) obj2).intValue();
                t2j.b((lz20) obj3, (rk5) obj, p45.i0(i | 1));
                return Unit.a;
            default:
                return Boolean.valueOf((i - ((Integer) obj).intValue()) % (((cls) obj3).b + 1) == 0);
        }
    }

    public /* synthetic */ y0y(e9v e9vVar, int i) {
        this.b = (byte) 3;
        this.d = e9vVar;
        this.c = i;
    }

    public /* synthetic */ y0y(Object obj, int i, byte b) {
        this.b = b;
        this.d = obj;
        this.c = i;
    }
}
