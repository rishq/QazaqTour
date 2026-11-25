package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class zq implements Function2 {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ int c;
    public final /* synthetic */ byte d;
    public final /* synthetic */ Object e;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ zq(int i, int i2, int i3, o7l o7lVar) {
        this.c = i;
        this.e = o7lVar;
        this.d = i3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.b) {
            case 0:
                ((Integer) obj2).getClass();
                int iI0 = p45.i0(this.d | 1);
                v5g.m(this.c, (Function0) this.e, (rk5) obj, iI0);
                break;
            default:
                o7l o7lVar = (o7l) this.e;
                ((Integer) obj2).getClass();
                int iI1 = p45.i0(1);
                mri.v(this.c, iI1, this.d, (rk5) obj, o7lVar);
                break;
        }
        return Unit.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ zq(int i, int i2, Function0 function0) {
        this.c = i;
        this.e = function0;
        this.d = i2;
    }
}
