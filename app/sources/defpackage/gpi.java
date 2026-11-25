package defpackage;

import java.util.ArrayList;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class gpi extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ jpi j;
    public final /* synthetic */ ArrayList k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gpi(jpi jpiVar, ArrayList arrayList, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = jpiVar;
        this.k = arrayList;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        ArrayList arrayList = this.k;
        jpi jpiVar = this.j;
        switch (b) {
            case 0:
                return new gpi(jpiVar, arrayList, continuation, (byte) 0);
            default:
                return new gpi(jpiVar, arrayList, continuation, (byte) 1);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        to6 to6Var = (to6) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
        }
        return ((gpi) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        ArrayList arrayList = this.k;
        jpi jpiVar = this.j;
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
                ti00 ti00Var = jpiVar.u;
                zh00 zh00Var = new zh00(arrayList, oxe.ListWorker, 4);
                this.i = true;
                Object objD = ti00Var.d(zh00Var, this);
                return objD == vo6Var ? vo6Var : objD;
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
                ti00 ti00Var2 = jpiVar.u;
                zh00 zh00Var2 = new zh00(arrayList, oxe.ListWorker, 4);
                this.i = true;
                Object objD2 = ti00Var2.d(zh00Var2, this);
                return objD2 == vo6Var2 ? vo6Var2 : objD2;
        }
    }
}
