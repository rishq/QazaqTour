package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class bc8 extends lwx implements Function1 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ dc8 j;
    public final /* synthetic */ ArrayList k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bc8(dc8 dc8Var, ArrayList arrayList, Continuation continuation, byte b) {
        super(1, continuation);
        this.h = b;
        this.j = dc8Var;
        this.k = arrayList;
    }

    @Override // defpackage.x23
    public final Continuation create(Continuation continuation) {
        byte b = this.h;
        ArrayList arrayList = this.k;
        dc8 dc8Var = this.j;
        switch (b) {
            case 0:
                return new bc8(dc8Var, arrayList, continuation, (byte) 0);
            case 1:
                return new bc8(dc8Var, arrayList, continuation, (byte) 1);
            default:
                return new bc8(dc8Var, arrayList, continuation, (byte) 2);
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Continuation continuation = (Continuation) obj;
        switch (this.h) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((bc8) create(continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        ArrayList arrayList = this.k;
        dc8 dc8Var = this.j;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    this.i = true;
                    dc8Var.getClass();
                    if (dc8.E(dc8Var, arrayList, this) == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    this.i = true;
                    ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        phd.g(((hqa) it.next()).c, arrayList2);
                    }
                    List listM0 = CollectionsKt.M0(CollectionsKt.P0(arrayList2));
                    bvt bvtVar = dc8Var.a;
                    listM0.getClass();
                    StringBuilder sb = new StringBuilder();
                    sb.append("DELETE FROM table_navigator_climb WHERE canonical_map_id IN (");
                    p45.l(listM0.size(), sb);
                    sb.append(")");
                    khg.x0(bvtVar, false, true, new u58(sb.toString(), listM0, (byte) 2));
                    khg.x0(bvtVar, false, true, new rb8(dc8Var, arrayList, (byte) 6));
                    if (Unit.a == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (!z2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            default:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (!z3) {
                    hzg.W(obj);
                    this.i = true;
                    if (dc8.S(dc8Var, arrayList, this) == vo6Var3) {
                        return vo6Var3;
                    }
                } else {
                    if (!z3) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
        }
    }
}
