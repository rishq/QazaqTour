package defpackage;

import android.graphics.Canvas;
import android.graphics.Point;
import android.view.View;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class yi5 extends View.DragShadowBuilder {
    public final m39 a;
    public final long b;
    public final Function1 c;

    public yi5(m39 m39Var, long j, Function1 function1) {
        this.a = m39Var;
        this.b = j;
        this.c = function1;
    }

    @Override // android.view.View.DragShadowBuilder
    public final void onDrawShadow(Canvas canvas) {
        m74 m74Var = new m74();
        huh huhVar = huh.Ltr;
        Canvas canvas2 = e31.a;
        d31 d31Var = new d31();
        d31Var.a = canvas;
        l74 l74Var = m74Var.b;
        j39 j39Var = l74Var.a;
        huh huhVar2 = l74Var.b;
        k74 k74Var = l74Var.c;
        long j = l74Var.d;
        l74Var.a = this.a;
        l74Var.b = huhVar;
        l74Var.c = d31Var;
        l74Var.d = this.b;
        d31Var.q();
        this.c.invoke(m74Var);
        d31Var.i();
        l74Var.a = j39Var;
        l74Var.b = huhVar2;
        l74Var.c = k74Var;
        l74Var.d = j;
    }

    @Override // android.view.View.DragShadowBuilder
    public final void onProvideShadowMetrics(Point point, Point point2) {
        long j = this.b;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        m39 m39Var = this.a;
        point.set(m39Var.N(fIntBitsToFloat / m39Var.b()), m39Var.N(Float.intBitsToFloat((int) (j & 4294967295L)) / m39Var.b()));
        point2.set(point.x / 2, point.y / 2);
    }
}
