package defpackage;

import com.qazaqtour.infra.db.database.user.UserDatabase;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class d4j extends lwx implements Function2 {
    public /* synthetic */ Object h;
    public final /* synthetic */ rt60 i;
    public final /* synthetic */ rt60 j;
    public final /* synthetic */ Set k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d4j(rt60 rt60Var, Continuation continuation, rt60 rt60Var2, Set set) {
        super(2, continuation);
        this.i = rt60Var;
        this.j = rt60Var2;
        this.k = set;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        d4j d4jVar = new d4j(this.i, continuation, this.j, this.k);
        d4jVar.h = obj;
        return d4jVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((d4j) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object fctVar;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        try {
            ect ectVar = gct.c;
            xe3 xe3VarA = ((UserDatabase) this.j.b).A();
            Set set = this.k;
            ArrayList arrayList = new ArrayList(jz4.q(10, set));
            Iterator it = set.iterator();
            while (it.hasNext()) {
                arrayList.add(new ye3(((h0t) it.next()).a));
            }
            xe3VarA.getClass();
            khg.x0(xe3VarA.a, false, true, new ve3(xe3VarA, arrayList, (byte) 0));
            fctVar = Unit.a;
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            fctVar = new fct(th);
        }
        Throwable thB = gct.b(fctVar);
        if (thB != null) {
            tfj.k(((ofy) this.i.d).a(), "LocalDbUserBlocklistManager", "Problem running local DB blocklist call", thB, null, null, 24);
        }
        if (fctVar instanceof fct) {
            return null;
        }
        return fctVar;
    }
}
