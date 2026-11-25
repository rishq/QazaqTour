package defpackage;

import com.qazaqtour.qazaqtour.ui.parks.b;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class cmp extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public /* synthetic */ Object i;
    public final /* synthetic */ b j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cmp(byte b, b bVar, Continuation continuation) {
        super(2, continuation);
        this.h = b;
        this.j = bVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        b bVar = this.j;
        switch (b) {
            case 0:
                cmp cmpVar = new cmp((byte) 0, bVar, continuation);
                cmpVar.i = obj;
                return cmpVar;
            default:
                cmp cmpVar2 = new cmp((byte) 1, bVar, continuation);
                cmpVar2.i = obj;
                return cmpVar2;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((cmp) create((d4y) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((cmp) create((List) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        b bVar = this.j;
        Object obj2 = this.i;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                bVar.c.I4(new agm((Object) bVar, obj2, (byte) 21));
                return Unit.a;
            default:
                List list = (List) obj2;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                zdk zdkVar = bVar.F;
                HashSet hashSet = (HashSet) zdkVar.e;
                list.getClass();
                ArrayList<ujp> arrayList = new ArrayList();
                for (Object obj3 : list) {
                    if (!hashSet.contains((ujp) obj3)) {
                        arrayList.add(obj3);
                    }
                }
                for (ujp ujpVar : arrayList) {
                    hz0 hz0Var = ((xcj) zdkVar.c).a;
                    xlp xlpVar = (xlp) zdkVar.b;
                    String strValueOf = String.valueOf(((Number) xlpVar.invoke()).longValue());
                    if (ujpVar != null) {
                        if (ujpVar instanceof pjp) {
                            hz0Var.b(new h8p(strValueOf));
                        } else if (ujpVar instanceof qjp) {
                            hz0Var.b(new i8p(strValueOf));
                        } else if (ujpVar instanceof rjp) {
                            hz0Var.b(new x7p(strValueOf));
                        } else if (ujpVar instanceof sjp) {
                            hz0Var.b(new c8p(strValueOf));
                        } else if (ujpVar instanceof tjp) {
                            ((vi) zdkVar.d).c(new ft00(ot00.ParkPage, (Long) xlpVar.invoke(), 4));
                        }
                    }
                    k530.a();
                    return null;
                }
                hashSet.clear();
                hashSet.addAll(list);
                return Unit.a;
        }
    }
}
