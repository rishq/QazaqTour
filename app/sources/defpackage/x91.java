package defpackage;

import android.view.Choreographer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class x91 extends lwx implements Function2 {
    public final /* synthetic */ byte h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x91(byte b) {
        super(2, null);
        this.h = b;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.h) {
            case 0:
                return new x91(2, continuation, (byte) 0);
            case 1:
                return new x91(2, continuation, (byte) 1);
            case 2:
                return new x91(2, continuation, (byte) 2);
            case 3:
                return new x91(2, continuation, (byte) 3);
            case 4:
                return new x91(2, continuation, (byte) 4);
            case 5:
                return new x91(2, continuation, (byte) 5);
            case 6:
                return new x91(2, continuation, (byte) 6);
            case 7:
                return new x91(2, continuation, (byte) 7);
            default:
                return new x91(2, continuation, (byte) 8);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((x91) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((x91) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((x91) create((ycd) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                return ((x91) create((Unit) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 4:
                return ((x91) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 5:
                return ((x91) create((xyu) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 6:
                return ((x91) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 7:
                return ((x91) create((Unit) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((x91) create((fs8) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        switch (this.h) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return Choreographer.getInstance();
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return Unit.a;
            case 2:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return Unit.a;
            case 3:
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return Unit.a;
            case 4:
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                Collection<ch10> collectionValues = til.b.values();
                ArrayList arrayList = new ArrayList(jz4.q(10, collectionValues));
                for (ch10 ch10Var : collectionValues) {
                    ch10Var.getClass();
                    arrayList.add(new zt9(ch10Var));
                }
                Iterator it = til.d.iterator();
                while (it.hasNext()) {
                    ((ril) it.next()).a(arrayList);
                }
                return Unit.a;
            case 5:
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return Unit.a;
            case 6:
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return Unit.a;
            case 7:
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return Unit.a;
            default:
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x91(int i, Continuation continuation, byte b) {
        super(i, continuation);
        this.h = b;
    }
}
