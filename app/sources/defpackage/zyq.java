package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class zyq implements Function2 {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    public /* synthetic */ zyq(String str, boolean z, int i) {
        this.e = str;
        this.c = z;
        this.d = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.b) {
            case 0:
                ((Integer) obj2).getClass();
                int iI0 = p45.i0(this.d | 1);
                zfj.p(this.c, (Function2) this.e, (rk5) obj, iI0);
                break;
            default:
                ((Integer) obj2).intValue();
                int iI1 = p45.i0(this.d | 1);
                mbj.O((String) this.e, this.c, (rk5) obj, iI1);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ zyq(boolean z, Function2 function2, int i) {
        this.c = z;
        this.e = function2;
        this.d = i;
    }
}
