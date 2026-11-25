package defpackage;

import com.alltrails.infra.db.database.content.DatabaseContent;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class abx extends lwx implements Function2 {
    public /* synthetic */ Object h;
    public final /* synthetic */ bbx i;
    public final /* synthetic */ z1e j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public abx(bbx bbxVar, z1e z1eVar, Continuation continuation) {
        super(2, continuation);
        this.i = bbxVar;
        this.j = z1eVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        abx abxVar = new abx(this.i, this.j, continuation);
        abxVar.h = obj;
        return abxVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((abx) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object fctVar;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        bbx bbxVar = this.i;
        long jA = ((duy) bbxVar.d).a();
        z1e z1eVar = this.j;
        try {
            ect ectVar = gct.c;
            DatabaseContent databaseContent = bbxVar.b;
            li liVar = new li((Object) bbxVar, (Object) z1eVar, jA, (byte) 4);
            databaseContent.getClass();
            databaseContent.w(new w8r(liVar, (byte) 25));
            fctVar = Unit.a;
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            fctVar = new fct(th);
        }
        Throwable thB = gct.b(fctVar);
        if (thB != null) {
            return new xax(thB);
        }
        long jN = wu9.n(jA, bbx.g);
        int i = xty.b;
        return new yax(jN);
    }
}
