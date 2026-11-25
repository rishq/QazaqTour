package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class h0m implements Function2 {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    public /* synthetic */ h0m(int i, uiy uiyVar, int i2) {
        this.c = i;
        this.e = uiyVar;
        this.d = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        int i = this.d;
        int i2 = this.c;
        Object obj3 = this.e;
        switch (b) {
            case 0:
                ((Integer) obj2).intValue();
                zti.m(i2, (uiy) obj3, (rk5) obj, p45.i0(i | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                ((vlf) obj3).u(i2, i, (rk5) obj, p45.i0(385));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ h0m(vlf vlfVar, int i, int i2, int i3) {
        this.e = vlfVar;
        this.c = i;
        this.d = i2;
    }
}
