package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class tyb implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ long c;
    public final /* synthetic */ pyb d;
    public final /* synthetic */ uyb e;

    public /* synthetic */ tyb(long j, pyb pybVar, uyb uybVar, int i, byte b) {
        this.b = b;
        this.c = j;
        this.d = pybVar;
        this.e = uybVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.b) {
            case 0:
                ((Integer) obj2).getClass();
                int iI0 = p45.i0(513);
                iym.c(this.c, this.d, this.e, (rk5) obj, iI0);
                break;
            default:
                ((Integer) obj2).getClass();
                int iI1 = p45.i0(513);
                iym.d(this.c, this.d, this.e, (rk5) obj, iI1);
                break;
        }
        return Unit.a;
    }
}
