package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class b320 extends lwx implements Function2 {
    public long h;
    public boolean i;
    public /* synthetic */ Object j;
    public final /* synthetic */ p320 k;
    public final /* synthetic */ long l;
    public final /* synthetic */ long m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b320(p320 p320Var, long j, long j2, Continuation continuation) {
        super(2, continuation);
        this.k = p320Var;
        this.l = j;
        this.m = j2;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        b320 b320Var = new b320(this.k, this.l, this.m, continuation);
        b320Var.j = obj;
        return b320Var;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((b320) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object fctVar;
        long j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.i;
        try {
            if (!z) {
                hzg.W(obj);
                p320 p320Var = this.k;
                long j2 = this.l;
                long j3 = this.m;
                ect ectVar = gct.c;
                jpi jpiVar = p320Var.a;
                r020.b.Trail.getClass();
                vf3 vf3Var = new vf3(new toi(jpiVar, j2, (byte) 7), (byte) 2);
                this.j = null;
                this.h = j3;
                this.i = true;
                obj = p45.o(vf3Var, k6l.FIRST, this);
                if (obj == vo6Var) {
                    return vo6Var;
                }
                j = j3;
            } else {
                if (!z) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j = this.h;
                hzg.W(obj);
            }
            List list = (List) obj;
            list.getClass();
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list) {
                h220 h220Var = (h220) obj2;
                if (h220Var.a.getRemoteId() != 1003 && h220Var.a.getRemoteId() != 1001) {
                    arrayList.add(obj2);
                }
            }
            ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(i220.d((h220) it.next(), j));
            }
            ect ectVar2 = gct.c;
            fctVar = arrayList2;
        } catch (Throwable th) {
            ect ectVar3 = gct.c;
            fctVar = new fct(th);
        }
        return new gct(fctVar);
    }
}
