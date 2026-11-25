package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class mse extends lwx implements y3e {
    public final /* synthetic */ byte h;
    public /* synthetic */ Set i;
    public /* synthetic */ Set j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mse(int i, Continuation continuation, byte b) {
        super(i, continuation);
        this.h = b;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i = 3;
        Set set = (Set) obj;
        Set set2 = (Set) obj2;
        Continuation continuation = (Continuation) obj3;
        switch (this.h) {
            case 0:
                mse mseVar = new mse(i, continuation, (byte) 0);
                mseVar.i = set;
                mseVar.j = set2;
                return mseVar.invokeSuspend(Unit.a);
            default:
                mse mseVar2 = new mse(i, continuation, (byte) 1);
                mseVar2.i = set;
                mseVar2.j = set2;
                return mseVar2.invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        switch (this.h) {
            case 0:
                Set set = this.i;
                Set set2 = this.j;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : set2) {
                    if (obj2 instanceof i9p) {
                        arrayList.add(obj2);
                    }
                }
                int iA = rjk.a(jz4.q(10, arrayList));
                if (iA < 16) {
                    iA = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
                for (Object obj3 : arrayList) {
                    i9p i9pVar = (i9p) obj3;
                    q6p q6pVar = null;
                    if (i9pVar == null) {
                        i9pVar = null;
                    }
                    if (i9pVar != null) {
                        q6pVar = new q6p(i9pVar.a);
                    }
                    linkedHashMap.put(q6pVar, obj3);
                }
                Set set3 = set;
                int iA2 = rjk.a(jz4.q(10, set3));
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(iA2 >= 16 ? iA2 : 16);
                for (Object obj4 : set3) {
                    q6p q6pVar2 = (q6p) obj4;
                    long j = q6pVar2.a;
                    k9p k9pVar = (i9p) linkedHashMap.get(q6pVar2);
                    if (k9pVar == null) {
                        k9pVar = j9p.a;
                    }
                    linkedHashMap2.put(obj4, k9pVar);
                }
                return linkedHashMap2;
            default:
                Set set4 = this.i;
                Set set5 = this.j;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return new Pair(set4, set5);
        }
    }
}
