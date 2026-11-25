package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class gk9 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ float c;
    public final /* synthetic */ short d;
    public final /* synthetic */ byte e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ gk9(Object obj, Object obj2, Object obj3, float f, int i, int i2, byte b) {
        this.b = b;
        this.f = obj;
        this.g = obj2;
        this.h = obj3;
        this.c = f;
        this.d = i;
        this.e = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        short s = this.d;
        Object obj3 = this.h;
        Object obj4 = this.g;
        Object obj5 = this.f;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                ((jy9) obj5).H((o7l) obj4, (wfx) obj3, this.c, (rk5) obj, p45.i0(s | 1), this.e);
                break;
            default:
                ((Integer) obj2).getClass();
                mcj.x((x8g) obj5, (String) obj4, (cpy) obj3, this.c, (rk5) obj, p45.i0(s | 1), this.e);
                break;
        }
        return Unit.a;
    }
}
