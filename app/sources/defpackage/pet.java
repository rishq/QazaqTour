package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class pet implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ g76 c;
    public final /* synthetic */ g76 d;

    public /* synthetic */ pet(g76 g76Var, g76 g76Var2, byte b) {
        this.b = b;
        this.c = g76Var;
        this.d = g76Var2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        g76 g76Var = this.d;
        g76 g76Var2 = this.c;
        switch (b) {
            case 0:
                f76 f76Var = (f76) obj;
                f76Var.getClass();
                i550 i550Var = f76Var.d;
                u76 u76Var = g76Var2.e;
                float f = y29.E;
                i550.r(i550Var, u76Var, f, 4);
                lng.y(f76Var.e, g76Var.f, y29.C, 4);
                i550.r(f76Var.f, f76Var.c.e, f, 4);
                lng.y(f76Var.g, g76Var2.f, 0.0f, 6);
                f76Var.b(new ig9("spread"));
                f76Var.i.setValue(f76Var, f76.j[1], new ig9("wrap"));
                break;
            case 1:
                f76 f76Var2 = (f76) obj;
                f76Var2.getClass();
                f76.a(f76Var2, g76Var2.e, g76Var2.d, g76Var.c, g76Var.f, y29.E, 16352);
                f76Var2.b(new ig9("spread"));
                f76Var2.i.setValue(f76Var2, f76.j[1], new ig9("wrap"));
                break;
            case 2:
                f76 f76Var3 = (f76) obj;
                f76Var3.getClass();
                f76.a(f76Var3, g76Var2.c, g76Var2.f, f76Var3.c.e, g76Var.f, 0.0f, 16336);
                f76Var3.b(new ig9("spread"));
                break;
            default:
                f76 f76Var4 = (f76) obj;
                f76Var4.getClass();
                lng lngVar = f76Var4.e;
                t76 t76Var = g76Var2.f;
                zfx.b.getClass();
                float f2 = y29.C;
                lng.y(lngVar, t76Var, f2, 4);
                i550.r(f76Var4.d, f76Var4.c.c, 0.0f, 6);
                i550.r(f76Var4.f, g76Var.c, f2, 4);
                f76Var4.b(new ig9("spread"));
                break;
        }
        return Unit.a;
    }
}
