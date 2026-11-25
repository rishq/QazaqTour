package defpackage;

import com.google.gson.Gson;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class rfp extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public /* synthetic */ Object i;
    public final /* synthetic */ tuc j;
    public final /* synthetic */ long k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rfp(Continuation continuation, tuc tucVar, long j, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = tucVar;
        this.k = j;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.h) {
            case 0:
                rfp rfpVar = new rfp(continuation, this.j, this.k, (byte) 0);
                rfpVar.i = obj;
                return rfpVar;
            case 1:
                rfp rfpVar2 = new rfp(continuation, this.j, this.k, (byte) 1);
                rfpVar2.i = obj;
                return rfpVar2;
            case 2:
                rfp rfpVar3 = new rfp(continuation, this.j, this.k, (byte) 2);
                rfpVar3.i = obj;
                return rfpVar3;
            default:
                rfp rfpVar4 = new rfp(continuation, this.j, this.k, (byte) 3);
                rfpVar4.i = obj;
                return rfpVar4;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        to6 to6Var = (to6) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
        }
        return ((rfp) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object fctVar;
        String str;
        Object fctVar2;
        Object fctVar3;
        String str2;
        Object fctVar4;
        byte b = this.h;
        byte b2 = 1;
        long j = this.k;
        tuc tucVar = this.j;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                try {
                    ect ectVar = gct.c;
                    vqa vqaVar = (vqa) khg.x0(((dc8) tucVar.d).a, true, true, new n9(j, (byte) 23));
                    if (vqaVar == null || (str = vqaVar.e) == null) {
                        throw new IllegalStateException(("Park alerts page for " + j + " not found").toString());
                    }
                    a5p a5pVar = (a5p) ((Gson) tucVar.b).fromJson(str, a5p.class);
                    a5pVar.d(tucVar.I(j));
                    fctVar = a5pVar;
                    return new gct(fctVar);
                } catch (Throwable th) {
                    ect ectVar2 = gct.c;
                    fctVar = new fct(th);
                }
                break;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                try {
                    ect ectVar3 = gct.c;
                    fctVar2 = (List) khg.x0(((dc8) tucVar.d).a, true, false, new ub8(j, (byte) 3));
                    break;
                } catch (Throwable th2) {
                    ect ectVar4 = gct.c;
                    fctVar2 = new fct(th2);
                }
                return new gct(fctVar2);
            case 2:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                try {
                    ect ectVar5 = gct.c;
                    uqa uqaVarJ = ((dc8) tucVar.d).J(j);
                    if (uqaVarJ == null || (str2 = uqaVarJ.f) == null || (fctVar3 = (nfp) ((Gson) tucVar.b).fromJson(str2, nfp.class)) == null) {
                        throw new IllegalStateException(("Park page for " + j + " not found").toString());
                    }
                } catch (Throwable th3) {
                    ect ectVar6 = gct.c;
                    fctVar3 = new fct(th3);
                }
                return new gct(fctVar3);
            default:
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                try {
                    ect ectVar7 = gct.c;
                    fctVar4 = (List) khg.x0(((dc8) tucVar.d).a, true, false, new ub8(j, b2));
                    break;
                } catch (Throwable th4) {
                    ect ectVar8 = gct.c;
                    fctVar4 = new fct(th4);
                }
                return new gct(fctVar4);
        }
    }
}
