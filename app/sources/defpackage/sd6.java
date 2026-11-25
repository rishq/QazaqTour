package defpackage;

import com.qazaqtour.qazaqtour.ui.content.ListId;
import com.qazaqtour.cmty.collab.lists.ui.ListLeaveArguments;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class sd6 extends lwx implements Function2 {
    public ListId h;
    public tt6 i;
    public boolean j;
    public final /* synthetic */ re6 k;
    public final /* synthetic */ fu6 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sd6(re6 re6Var, fu6 fu6Var, Continuation continuation) {
        super(2, continuation);
        this.k = re6Var;
        this.l = fu6Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new sd6(this.k, this.l, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((sd6) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0041  */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        ListId listId;
        tt6 tt6Var;
        ListId listId2;
        tt6 tt6Var2;
        ListLeaveArguments listLeaveArguments;
        ListLeaveArguments listLeaveArgumentsA;
        h220 h220Var;
        fy10 fy10Var;
        re6 re6Var = this.k;
        qzi qziVar = re6Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.j;
        Long l = null;
        if (!z) {
            hzg.W(obj);
            if (qziVar == null) {
                listId = null;
            } else if (qziVar instanceof kzi) {
                kzi kziVar = (kzi) qziVar;
                listId = new ListId(kziVar.g, kziVar.f);
            } else if (qziVar instanceof hzi) {
                listId = new ListId(1000L, 0L);
            } else {
                listId = null;
            }
            if (listId == null) {
                return Unit.a;
            }
            tt6Var = qziVar instanceof hzi ? st6.b : rt6.b;
            if (qziVar instanceof kzi) {
                e1s e1sVar = re6Var.s.d;
                this.h = listId;
                this.i = tt6Var;
                this.j = true;
                Object objO = cn3.O(e1sVar, this);
                if (objO == vo6Var) {
                    return vo6Var;
                }
                listId2 = listId;
                obj = objO;
                tt6Var2 = tt6Var;
            } else {
                listLeaveArguments = ListLeaveArguments.DeleteList.b;
            }
            hpr hprVar = re6Var.W;
            re6Var.j.getClass();
            listId.getClass();
            tt6Var.getClass();
            fu6 fu6Var = this.l;
            fu6Var.getClass();
            hprVar.g(new t6o(listId, tt6Var, fu6Var, listLeaveArguments));
            return Unit.a;
        }
        if (!z) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        tt6Var2 = this.i;
        listId2 = this.h;
        hzg.W(obj);
        f220 f220Var = obj instanceof f220 ? (f220) obj : null;
        if (f220Var != null && (h220Var = f220Var.a) != null && (fy10Var = h220Var.a) != null) {
            l = new Long(fy10Var.getOwnerId());
        }
        if (l == null) {
            tfj.h(re6Var.K.a(), "ContentListFragmentViewModel", "Owner ID unavailable when it should be", null, null, null, 28);
            listLeaveArgumentsA = ListLeaveArguments.DeleteList.b;
        } else {
            listLeaveArgumentsA = re6Var.z.a(l.longValue());
        }
        tt6Var = tt6Var2;
        listLeaveArguments = listLeaveArgumentsA;
        listId = listId2;
        hpr hprVar2 = re6Var.W;
        re6Var.j.getClass();
        listId.getClass();
        tt6Var.getClass();
        fu6 fu6Var2 = this.l;
        fu6Var2.getClass();
        hprVar2.g(new t6o(listId, tt6Var, fu6Var2, listLeaveArguments));
        return Unit.a;
    }
}
