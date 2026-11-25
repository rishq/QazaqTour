package defpackage;

import android.graphics.Point;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class ak30 extends unh implements Function2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ gk30 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ak30(gk30 gk30Var, byte b) {
        super(2);
        this.h = b;
        this.i = gk30Var;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.h;
        gk30 gk30Var = this.i;
        switch (b) {
            case 0:
                Point point = (Point) obj;
                Point point2 = (Point) obj2;
                point.getClass();
                point2.getClass();
                gk30Var.f(new ji30(point, point2));
                break;
            case 1:
                Point point3 = (Point) obj;
                Point point4 = (Point) obj2;
                point3.getClass();
                point4.getClass();
                gk30Var.f(new ji30(point3, point4));
                break;
            default:
                Point point5 = (Point) obj;
                Point point6 = (Point) obj2;
                point5.getClass();
                point6.getClass();
                gk30Var.f(new ji30(point5, point6));
                break;
        }
        return Unit.a;
    }
}
