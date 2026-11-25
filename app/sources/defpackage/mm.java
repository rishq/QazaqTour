package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class mm extends lwx implements y3e {
    public final /* synthetic */ byte h;
    public /* synthetic */ boolean i;
    public /* synthetic */ List j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mm(int i, Continuation continuation, byte b) {
        super(i, continuation);
        this.h = b;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = 3;
        switch (this.h) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                mm mmVar = new mm(b, (Continuation) obj3, (byte) 0);
                mmVar.j = (List) obj;
                mmVar.i = zBooleanValue;
                return mmVar.invokeSuspend(Unit.a);
            case 1:
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                mm mmVar2 = new mm(b, (Continuation) obj3, (byte) 1);
                mmVar2.i = zBooleanValue2;
                mmVar2.j = (List) obj2;
                return mmVar2.invokeSuspend(Unit.a);
            case 2:
                boolean zBooleanValue3 = ((Boolean) obj2).booleanValue();
                mm mmVar3 = new mm(b, (Continuation) obj3, (byte) 2);
                mmVar3.j = (List) obj;
                mmVar3.i = zBooleanValue3;
                return mmVar3.invokeSuspend(Unit.a);
            case 3:
                boolean zBooleanValue4 = ((Boolean) obj2).booleanValue();
                mm mmVar4 = new mm(b, (Continuation) obj3, b);
                mmVar4.j = (List) obj;
                mmVar4.i = zBooleanValue4;
                return mmVar4.invokeSuspend(Unit.a);
            default:
                boolean zBooleanValue5 = ((Boolean) obj2).booleanValue();
                mm mmVar5 = new mm(b, (Continuation) obj3, (byte) 4);
                mmVar5.j = (List) obj;
                mmVar5.i = zBooleanValue5;
                return mmVar5.invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        List list;
        switch (this.h) {
            case 0:
                List list2 = this.j;
                boolean z = this.i;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return new Pair(list2, Boolean.valueOf(z));
            case 1:
                boolean z2 = this.i;
                List list3 = this.j;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return new m37(z2, list3);
            case 2:
                List list4 = this.j;
                boolean z3 = this.i;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (!z3 || (list = list4) == null || list.isEmpty()) {
                    return puq.e;
                }
                List list5 = list4;
                ArrayList arrayList = new ArrayList(jz4.q(10, list5));
                Iterator it = list5.iterator();
                while (it.hasNext()) {
                    arrayList.add(((cci) it.next()).a);
                }
                return new puq(isg.c0(arrayList), false, ouq.LAST_SAVED_ROUTE_LINE, null, 10);
            case 3:
                List list6 = this.j;
                boolean z4 = this.i;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return Boolean.valueOf(list6.isEmpty() && !z4);
            default:
                List list7 = this.j;
                boolean z5 = this.i;
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return new Pair(list7, Boolean.valueOf(z5));
        }
    }
}
