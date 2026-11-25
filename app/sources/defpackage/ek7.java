package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ek7 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ g76 c;

    public /* synthetic */ ek7(g76 g76Var, byte b) {
        this.b = b;
        this.c = g76Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        g76 g76Var = this.c;
        switch (b) {
            case 0:
                f76 f76Var = (f76) obj;
                f76Var.getClass();
                i550 i550Var = f76Var.d;
                g76 g76Var2 = f76Var.c;
                i550.r(i550Var, g76Var2.c, 0.0f, 6);
                lng.y(f76Var.e, g76Var2.d, 0.0f, 6);
                i550.r(f76Var.f, g76Var.c, 0.0f, 6);
                f76Var.b(new ig9("spread"));
                break;
            case 1:
                f76 f76Var2 = (f76) obj;
                f76Var2.getClass();
                i550.r(f76Var2.d, g76Var.e, y29.E, 4);
                lng.y(f76Var2.e, g76Var.d, 0.0f, 6);
                f76Var2.b(new ig9("spread"));
                f76Var2.i.setValue(f76Var2, f76.j[1], new ig9("wrap"));
                break;
            case 2:
                f76 f76Var3 = (f76) obj;
                f76Var3.getClass();
                lng.y(f76Var3.e, g76Var.f, -8.0f, 4);
                i550.r(f76Var3.f, g76Var.e, 0.0f, 6);
                break;
            default:
                f76 f76Var4 = (f76) obj;
                f76Var4.getClass();
                lng lngVar = f76Var4.e;
                t76 t76Var = g76Var.f;
                zfx.b.getClass();
                lng.y(lngVar, t76Var, y29.E, 4);
                i550 i550Var2 = f76Var4.d;
                g76 g76Var3 = f76Var4.c;
                i550.r(i550Var2, g76Var3.c, 0.0f, 6);
                i550.r(f76Var4.f, g76Var3.e, 0.0f, 6);
                f76Var4.b(new ig9("spread"));
                break;
        }
        return Unit.a;
    }
}
