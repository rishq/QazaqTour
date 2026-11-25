package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class xyc implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ o7l c;
    public final /* synthetic */ byte d;
    public final /* synthetic */ byte e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ xyc(apy apyVar, int i, riy riyVar, o7l o7lVar, int i2, int i3) {
        this.b = (byte) 2;
        this.f = apyVar;
        this.d = i;
        this.g = riyVar;
        this.c = o7lVar;
        this.e = i3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        byte b2 = this.d;
        Object obj3 = this.g;
        Object obj4 = this.f;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                khg.h((hzc) obj4, (Function0) obj3, this.c, (rk5) obj, p45.i0(b2 | 1), this.e);
                break;
            case 1:
                ((Integer) obj2).getClass();
                scj.q((pu00) obj4, (iu00) obj3, this.c, (rk5) obj, p45.i0(b2 | 1), this.e);
                break;
            default:
                ((Integer) obj2).getClass();
                int iI0 = p45.i0(385);
                mcj.b((apy) obj4, this.d, (riy) obj3, this.c, (rk5) obj, iI0, this.e);
                break;
        }
        return Unit.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ xyc(byte b, int i, int i2, o7l o7lVar, Object obj, Object obj2) {
        this.b = b;
        this.f = obj;
        this.g = obj2;
        this.c = o7lVar;
        this.d = i;
        this.e = i2;
    }
}
