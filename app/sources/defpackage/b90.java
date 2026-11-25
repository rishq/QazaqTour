package defpackage;

import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class b90 implements add {
    public final /* synthetic */ byte b;
    public final /* synthetic */ f90 c;

    public /* synthetic */ b90(f90 f90Var, byte b) {
        this.b = b;
        this.c = f90Var;
    }

    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) {
        Object value;
        Object value2;
        Object value3;
        Object value4;
        byte b = this.b;
        f90 f90Var = this.c;
        switch (b) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                e6x e6xVar = f90Var.g;
                do {
                    value = e6xVar.getValue();
                } while (!e6xVar.k(value, p90.a((p90) value, null, null, false, false, zBooleanValue, null, 47)));
                break;
            case 1:
                Pair pair = (Pair) obj;
                boolean zBooleanValue2 = ((Boolean) pair.b).booleanValue();
                boolean zBooleanValue3 = ((Boolean) pair.c).booleanValue();
                e6x e6xVar2 = f90Var.g;
                do {
                    value2 = e6xVar2.getValue();
                } while (!e6xVar2.k(value2, p90.a((p90) value2, null, null, zBooleanValue2 || !zBooleanValue3, zBooleanValue3 || !zBooleanValue2, false, null, 51)));
                break;
            case 2:
                List list = (List) obj;
                e6x e6xVar3 = f90Var.g;
                do {
                    value3 = e6xVar3.getValue();
                } while (!e6xVar3.k(value3, p90.a((p90) value3, null, isg.c0(list), false, false, false, null, 61)));
                break;
            default:
                r2m r2mVar = (r2m) obj;
                e6x e6xVar4 = f90Var.g;
                do {
                    value4 = e6xVar4.getValue();
                } while (!e6xVar4.k(value4, p90.a((p90) value4, null, null, false, false, false, r2mVar, 31)));
                break;
        }
        return Unit.a;
    }
}
