package defpackage;

import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class m2d implements add {
    public final /* synthetic */ byte b;
    public final /* synthetic */ s2d c;

    public /* synthetic */ m2d(s2d s2dVar, byte b) {
        this.b = b;
        this.c = s2dVar;
    }

    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) {
        Object value;
        boolean zBooleanValue;
        byte b = this.b;
        s2d s2dVar = this.c;
        switch (b) {
            case 0:
                ((Boolean) obj).getClass();
                s2dVar.x.m(null, Boolean.TRUE);
                break;
            default:
                Pair pair = (Pair) obj;
                boolean zBooleanValue2 = ((Boolean) pair.b).booleanValue();
                boolean zBooleanValue3 = ((Boolean) pair.c).booleanValue();
                e6x e6xVar = s2dVar.w;
                do {
                    value = e6xVar.getValue();
                    zBooleanValue = ((Boolean) value).booleanValue();
                    if (!zBooleanValue2) {
                        zBooleanValue = false;
                    } else if (zBooleanValue3) {
                        zBooleanValue = true;
                    }
                } while (!e6xVar.k(value, Boolean.valueOf(zBooleanValue)));
                break;
        }
        return Unit.a;
    }
}
