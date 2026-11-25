package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class o330 implements Function1 {
    public final /* synthetic */ boolean b;
    public final /* synthetic */ g76 c;
    public final /* synthetic */ g76 d;

    public o330(boolean z, g76 g76Var, g76 g76Var2) {
        this.b = z;
        this.c = g76Var;
        this.d = g76Var2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        f76 f76Var = (f76) obj;
        f76Var.getClass();
        lng lngVar = f76Var.e;
        g76 g76Var = f76Var.c;
        t76 t76Var = (this.b ? this.c : this.d).f;
        zfx.b.getClass();
        lng.y(lngVar, t76Var, y29.E, 4);
        i550.r(f76Var.d, g76Var.c, 0.0f, 6);
        i550.r(f76Var.f, g76Var.e, 0.0f, 6);
        f76Var.b(new ig9("spread"));
        return Unit.a;
    }
}
