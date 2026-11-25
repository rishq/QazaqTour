package defpackage;

import android.graphics.Point;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class zj30 extends unh implements Function1 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ gk30 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zj30(gk30 gk30Var, byte b) {
        super(1);
        this.h = b;
        this.i = gk30Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.h;
        gk30 gk30Var = this.i;
        switch (b) {
            case 0:
                Point point = (Point) obj;
                point.getClass();
                gk30Var.g(point);
                break;
            case 1:
                Point point2 = (Point) obj;
                point2.getClass();
                gk30Var.g(point2);
                break;
            default:
                Point point3 = (Point) obj;
                point3.getClass();
                gk30Var.g(point3);
                break;
        }
        return Unit.a;
    }
}
