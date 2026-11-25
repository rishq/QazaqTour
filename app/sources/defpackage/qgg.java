package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class qgg extends lwx implements Function2 {
    public /* synthetic */ Object h;
    public final /* synthetic */ rgg i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qgg(rgg rggVar, Continuation continuation) {
        super(2, continuation);
        this.i = rggVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        qgg qggVar = new qgg(this.i, continuation);
        qggVar.h = obj;
        return qggVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((qgg) create((Map) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object value;
        zi ziVar;
        fj fjVar;
        Object next;
        Map map = (Map) this.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        e6x e6xVar = this.i.k;
        tfg tfgVar = ((zi) e6xVar.getValue()).b;
        ArrayList arrayList = new ArrayList();
        Iterator it = map.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            long jM35unboximpl = ((b40.c) entry.getKey()).m35unboximpl();
            pm9 pm9Var = (pm9) entry.getValue();
            Iterator it2 = tfgVar.b.iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (((b40) next).getLocalId() != jM35unboximpl);
            b40 b40Var = (b40) next;
            Pair pair = b40Var != null ? new Pair(new Long(b40Var.getRemoteId()), pm9Var) : null;
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        Map mapL = sjk.l(arrayList);
        do {
            value = e6xVar.getValue();
            ziVar = (zi) value;
            fjVar = ziVar.c;
        } while (!e6xVar.k(value, zi.a(ziVar, null, null, fjVar != null ? z0v.O(fjVar, ziVar.d, mapL) : null, null, mapL, null, 43)));
        return Unit.a;
    }
}
