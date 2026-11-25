package defpackage;

import com.mapbox.geojson.Point;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class n9m extends lwx implements y3e {
    public final /* synthetic */ byte h;
    public /* synthetic */ List i;
    public /* synthetic */ Integer j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n9m(int i, Continuation continuation, byte b) {
        super(i, continuation);
        this.h = b;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i = 3;
        List list = (List) obj;
        Integer num = (Integer) obj2;
        Continuation continuation = (Continuation) obj3;
        switch (this.h) {
            case 0:
                n9m n9mVar = new n9m(i, continuation, (byte) 0);
                n9mVar.i = list;
                n9mVar.j = num;
                return n9mVar.invokeSuspend(Unit.a);
            default:
                n9m n9mVar2 = new n9m(i, continuation, (byte) 1);
                n9mVar2.i = list;
                n9mVar2.j = num;
                return n9mVar2.invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        switch (this.h) {
            case 0:
                List list = this.i;
                Integer num = this.j;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (num != null) {
                    Object objW = CollectionsKt.W(num.intValue(), list);
                    Object objW2 = CollectionsKt.W(num.intValue() + 1, list);
                    if (objW != null && objW2 != null) {
                        vie vieVar = (vie) objW2;
                        vie vieVar2 = (vie) objW;
                        Point pointFromLngLat = Point.fromLngLat(vieVar2.c, vieVar2.b);
                        pointFromLngLat.getClass();
                        Point pointFromLngLat2 = Point.fromLngLat(vieVar.c, vieVar.b);
                        pointFromLngLat2.getClass();
                        return new eam(pointFromLngLat, pointFromLngLat2);
                    }
                }
                return null;
            default:
                List list2 = this.i;
                Integer num2 = this.j;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return new fqx(Math.max(num2 != null ? num2.intValue() : 0, list2.size()), list2);
        }
    }
}
