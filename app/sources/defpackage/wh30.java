package defpackage;

import android.graphics.Point;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class wh30 extends unh implements Function1 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ ti30 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wh30(ti30 ti30Var, byte b) {
        super(1);
        this.h = b;
        this.i = ti30Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.h;
        ti30 ti30Var = this.i;
        switch (b) {
            case 0:
                Point point = (Point) obj;
                point.getClass();
                ti30Var.g(point);
                break;
            default:
                ji30 ji30Var = (ji30) obj;
                ji30Var.getClass();
                ti30Var.f(ji30Var);
                break;
        }
        return Unit.a;
    }
}
