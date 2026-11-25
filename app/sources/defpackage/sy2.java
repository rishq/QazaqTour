package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class sy2 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ float c;
    public final /* synthetic */ byte d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ sy2(a0t a0tVar, float f, o7l o7lVar, int i, int i2) {
        this.b = (byte) 2;
        this.e = a0tVar;
        this.c = f;
        this.f = o7lVar;
        this.d = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        byte b2 = this.d;
        float f = this.c;
        Object obj3 = this.f;
        Object obj4 = this.e;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                cd2.e(f, (owt) obj4, (o7l) obj3, (rk5) obj, p45.i0(b2 | 1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                thj.k(f, (Long) obj4, (x8g) obj3, (rk5) obj, p45.i0(b2 | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                int iI0 = p45.i0(1);
                ((a0t) obj4).L(this.c, (o7l) obj3, (rk5) obj, iI0, this.d);
                break;
        }
        return Unit.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ sy2(float f, Object obj, Object obj2, int i, byte b) {
        this.b = b;
        this.c = f;
        this.e = obj;
        this.f = obj2;
        this.d = i;
    }
}
