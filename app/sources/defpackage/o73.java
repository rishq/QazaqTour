package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class o73 implements Function2 {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ byte c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ b4e e;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ o73(y3e y3eVar, int i, int i2) {
        this.e = y3eVar;
        this.c = i;
        this.d = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.b) {
            case 0:
                ((Integer) obj2).getClass();
                int iI0 = p45.i0(this.c | 1);
                b0f.b(this.d, (Function0) this.e, (rk5) obj, iI0);
                break;
            default:
                ((Integer) obj2).getClass();
                x94.a((y3e) this.e, (rk5) obj, p45.i0(this.c | 1), this.d ? 1 : 0);
                break;
        }
        return Unit.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ o73(boolean z, Function0 function0, int i) {
        this.d = z;
        this.e = function0;
        this.c = i;
    }
}
