package defpackage;

import com.alltrails.alltrails.community.service.feed.models.a;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class v25 extends lwx implements Function2 {
    public /* synthetic */ Object h;

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        v25 v25Var = new v25(2, continuation);
        v25Var.h = obj;
        return v25Var;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((v25) create((dmc) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        dmc dmcVar = (dmc) this.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        Object domain = fmc.toDomain(dmcVar);
        hzg.W(domain);
        a aVar = (a) CollectionsKt.firstOrNull(((cmc) domain).getSections());
        if (aVar == null) {
            k530.f("Comment summary query url must return one section");
            return null;
        }
        if (!(aVar instanceof a.b)) {
            k530.f("Comment summary query feed section must be a feed post item");
            return null;
        }
        ae3 commentSummary = ((a.b) aVar).getFeedItemData().getCommentSummary();
        if (commentSummary != null) {
            Object objM18toDomaind1pmJ48 = commentSummary.m18toDomaind1pmJ48();
            hzg.W(objM18toDomaind1pmJ48);
            e35 e35Var = (e35) objM18toDomaind1pmJ48;
            if (e35Var != null) {
                return e35Var;
            }
        }
        k530.f("Comment summary must be present");
        return null;
    }
}
