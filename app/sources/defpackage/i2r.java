package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class i2r implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ float c;
    public final /* synthetic */ int d;
    public final /* synthetic */ byte e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ b4e i;
    public final /* synthetic */ Object j;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ i2r(Object obj, Object obj2, float f, Object obj3, b4e b4eVar, Object obj4, int i, int i2, byte b) {
        this.b = b;
        this.f = obj;
        this.g = obj2;
        this.c = f;
        this.h = obj3;
        this.i = b4eVar;
        this.j = obj4;
        this.d = i;
        this.e = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        int i = this.d;
        Object obj3 = this.j;
        b4e b4eVar = this.i;
        Object obj4 = this.h;
        Object obj5 = this.g;
        Object obj6 = this.f;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iI0 = p45.i0(i | 1);
                j2r.d((bpy) obj6, (cso) obj5, this.c, (o7l) obj4, (Function2) b4eVar, (gh5) obj3, (rk5) obj, iI0, this.e);
                break;
            default:
                ((Integer) obj2).getClass();
                int iI1 = p45.i0(i | 1);
                r9j.s((lpu) obj6, (kpu) obj5, this.c, (Function1) obj4, (Function1) b4eVar, (vmd) obj3, (rk5) obj, iI1, this.e);
                break;
        }
        return Unit.a;
    }
}
