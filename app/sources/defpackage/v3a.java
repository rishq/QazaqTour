package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class v3a implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;

    public /* synthetic */ v3a(boolean z, boolean z2, Function0 function0, int i) {
        this.b = (byte) 1;
        this.c = z;
        this.d = z2;
        this.e = function0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.b) {
            case 0:
                Function0 function0 = (Function0) this.e;
                ((Integer) obj2).getClass();
                e250.d(p45.i0(1), (rk5) obj, function0, this.c, this.d);
                break;
            case 1:
                Function0 function1 = (Function0) this.e;
                ((Integer) obj2).getClass();
                j62.l(p45.i0(1), (rk5) obj, function1, this.c, this.d);
                break;
            default:
                ((Integer) obj2).getClass();
                int iI0 = p45.i0(1);
                mcj.p((pur) this.e, this.c, this.d, (rk5) obj, iI0);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ v3a(byte b, int i, Object obj, boolean z, boolean z2) {
        this.b = b;
        this.e = obj;
        this.c = z;
        this.d = z2;
    }
}
