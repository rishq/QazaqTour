package defpackage;

import com.mapbox.geojson.Point;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class j9m implements add {
    public final /* synthetic */ byte b;
    public final /* synthetic */ z9m c;

    public /* synthetic */ j9m(z9m z9mVar, byte b) {
        this.b = b;
        this.c = z9mVar;
    }

    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) {
        Object value;
        Object value2;
        Object value3;
        iam iamVar;
        Point pointR;
        Object value4;
        byte b = this.b;
        z9m z9mVar = this.c;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                e6x e6xVar = z9mVar.l;
                do {
                    value = e6xVar.getValue();
                } while (!e6xVar.k(value, num));
                break;
            case 1:
                eez eezVar = (eez) obj;
                e6x e6xVar2 = z9mVar.j;
                do {
                    value2 = e6xVar2.getValue();
                } while (!e6xVar2.k(value2, eezVar));
                break;
            case 2:
                vie vieVar = (vie) obj;
                e6x e6xVar3 = z9mVar.f;
                do {
                    value3 = e6xVar3.getValue();
                    iamVar = (iam) value3;
                } while (!e6xVar3.k(value3, iam.a(iamVar, null, null, isg.c0((vieVar == null || (pointR = tsi.R(vieVar)) == null) ? y9a.b : CollectionsKt.t0(iamVar.c, pointR)), null, 11)));
                break;
            default:
                mx10 mx10Var = (mx10) obj;
                e6x e6xVar4 = z9mVar.k;
                do {
                    value4 = e6xVar4.getValue();
                } while (!e6xVar4.k(value4, mx10Var));
                break;
        }
        return Unit.a;
    }
}
