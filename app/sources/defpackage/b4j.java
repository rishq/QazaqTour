package defpackage;

import com.qazaqtour.infra.db.database.user.UserDatabase;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class b4j extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public /* synthetic */ Object i;
    public final /* synthetic */ rt60 j;
    public final /* synthetic */ rt60 k;
    public final /* synthetic */ long l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b4j(rt60 rt60Var, Continuation continuation, rt60 rt60Var2, long j, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = rt60Var;
        this.k = rt60Var2;
        this.l = j;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.h) {
            case 0:
                b4j b4jVar = new b4j(this.j, continuation, this.k, this.l, (byte) 0);
                b4jVar.i = obj;
                return b4jVar;
            default:
                b4j b4jVar2 = new b4j(this.j, continuation, this.k, this.l, (byte) 1);
                b4jVar2.i = obj;
                return b4jVar2;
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
        return ((b4j) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object fctVar;
        Object fctVar2;
        byte b = this.h;
        rt60 rt60Var = this.j;
        long j = this.l;
        rt60 rt60Var2 = this.k;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                try {
                    ect ectVar = gct.c;
                    xe3 xe3VarA = ((UserDatabase) rt60Var2.b).A();
                    ye3 ye3Var = new ye3(j, false);
                    xe3VarA.getClass();
                    fctVar = new Long(((Number) khg.x0(xe3VarA.a, false, true, new o1(xe3VarA, ye3Var, (byte) 22))).longValue());
                    break;
                } catch (Throwable th) {
                    ect ectVar2 = gct.c;
                    fctVar = new fct(th);
                }
                Throwable thB = gct.b(fctVar);
                if (thB != null) {
                    tfj.k(((ofy) rt60Var.d).a(), "LocalDbUserBlocklistManager", "Problem running local DB blocklist call", thB, null, null, 24);
                }
                if (fctVar instanceof fct) {
                    return null;
                }
                return fctVar;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                try {
                    ect ectVar3 = gct.c;
                    fctVar2 = new Integer(((Number) khg.x0(((UserDatabase) rt60Var2.b).A().a, false, true, new n9(j, (byte) 3))).intValue());
                    break;
                } catch (Throwable th2) {
                    ect ectVar4 = gct.c;
                    fctVar2 = new fct(th2);
                }
                Throwable thB2 = gct.b(fctVar2);
                if (thB2 != null) {
                    tfj.k(((ofy) rt60Var.d).a(), "LocalDbUserBlocklistManager", "Problem running local DB blocklist call", thB2, null, null, 24);
                }
                if (fctVar2 instanceof fct) {
                    return null;
                }
                return fctVar2;
        }
    }
}
