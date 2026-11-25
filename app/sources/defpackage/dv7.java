package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class dv7 extends lwx implements Function1 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ jv7 j;
    public final /* synthetic */ List k;
    public final /* synthetic */ pau l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dv7(jv7 jv7Var, List list, pau pauVar, Continuation continuation, byte b) {
        super(1, continuation);
        this.h = b;
        this.j = jv7Var;
        this.k = list;
        this.l = pauVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Continuation continuation) {
        switch (this.h) {
            case 0:
                return new dv7(this.j, this.k, this.l, continuation, (byte) 0);
            default:
                return new dv7(this.j, this.k, this.l, continuation, (byte) 1);
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Continuation continuation = (Continuation) obj;
        switch (this.h) {
            case 0:
                break;
        }
        return ((dv7) create(continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        pau pauVar = this.l;
        List list = this.k;
        jv7 jv7Var = this.j;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (z) {
                    if (z) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                s1u s1uVar = jv7.l;
                List list2 = list;
                ArrayList arrayList = new ArrayList(jz4.q(10, list2));
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    arrayList.add(new v9u(vzd.m((cuq) it.next())));
                }
                z9u z9uVar = new z9u(a.c(new y9u(arrayList)), chj.Q(pauVar));
                bov bovVar = jv7Var.b;
                this.i = true;
                Object objL = bovVar.l(z9uVar, this);
                return objL == vo6Var ? vo6Var : objL;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (z2) {
                    if (z2) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                s1u s1uVar2 = jv7.l;
                List list3 = list;
                ArrayList arrayList2 = new ArrayList(jz4.q(10, list3));
                Iterator it2 = list3.iterator();
                while (it2.hasNext()) {
                    List list4 = ((r0u) it2.next()).d;
                    ArrayList arrayList3 = new ArrayList(jz4.q(10, list4));
                    Iterator it3 = list4.iterator();
                    while (it3.hasNext()) {
                        arrayList3.add(((cci) it3.next()).a);
                    }
                    ArrayList arrayList4 = new ArrayList(jz4.q(10, arrayList3));
                    Iterator it4 = arrayList3.iterator();
                    while (it4.hasNext()) {
                        arrayList4.add(new v9u(vzd.m((cuq) it4.next())));
                    }
                    arrayList2.add(new y9u(arrayList4));
                }
                ArrayList arrayList5 = new ArrayList();
                for (Object obj2 : arrayList2) {
                    if (!((y9u) obj2).a.isEmpty()) {
                        arrayList5.add(obj2);
                    }
                }
                z9u z9uVar2 = new z9u(arrayList5, chj.Q(pauVar));
                bov bovVar2 = jv7Var.b;
                this.i = true;
                Object objL2 = bovVar2.l(z9uVar2, this);
                return objL2 == vo6Var2 ? vo6Var2 : objL2;
        }
    }
}
