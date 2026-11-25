package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class isu extends lwx implements y3e {
    public final /* synthetic */ byte h;
    public boolean i;
    public /* synthetic */ add j;
    public /* synthetic */ Object k;
    public final /* synthetic */ osu l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ isu(byte b, osu osuVar, Continuation continuation) {
        super(3, continuation);
        this.h = b;
        this.l = osuVar;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.h;
        osu osuVar = this.l;
        add addVar = (add) obj;
        Continuation continuation = (Continuation) obj3;
        switch (b) {
            case 0:
                isu isuVar = new isu((byte) 0, osuVar, continuation);
                isuVar.j = addVar;
                isuVar.k = obj2;
                return isuVar.invokeSuspend(Unit.a);
            default:
                isu isuVar2 = new isu((byte) 1, osuVar, continuation);
                isuVar2.j = addVar;
                isuVar2.k = obj2;
                return isuVar2.invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        ycd nfdVar;
        byte b = this.h;
        osu osuVar = this.l;
        Continuation continuation = null;
        switch (b) {
            case 0:
                add addVar = this.j;
                Object obj2 = this.k;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    hsu hsuVar = (hsu) obj2;
                    zn3 zn3Var = osuVar.i;
                    List list = hsuVar.a;
                    zn3Var.getClass();
                    list.getClass();
                    ArrayList arrayList = new ArrayList();
                    for (Object obj3 : list) {
                        if (obj3 instanceof ilu) {
                            arrayList.add(obj3);
                        }
                    }
                    ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(((ilu) it.next()).a);
                    }
                    d1o d1oVar = new d1o(new xdd(new qm(!arrayList2.isEmpty() ? vxe.a(zn3Var.a, arrayList2, null, null, true, 14) : new gv6(y9a.b, (byte) 2), list, zn3Var, (byte) 1), new k1g((Object) osuVar, continuation, (byte) 27), (byte) 1), hsuVar, (byte) 28);
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (uq50.B(addVar, d1oVar, this) == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            default:
                add addVar2 = this.j;
                Object obj4 = this.k;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    boolean zBooleanValue = ((Boolean) obj4).booleanValue();
                    e6x e6xVar = osuVar.q;
                    e6x e6xVar2 = osuVar.p;
                    byte b2 = 3;
                    if (zBooleanValue) {
                        byte b3 = 0;
                        nfdVar = ued.c(j740.v(ut3.f0(new ced(osuVar.e.c(), new jsu(b3, osuVar, continuation), (byte) 2), e6xVar2, e6xVar, osuVar.r, new f85(5, continuation, b2))), new isu(b3, osuVar, continuation));
                    } else {
                        nfdVar = new nfd(e6xVar2, e6xVar, new e6m((int) b2, continuation, (byte) 17));
                    }
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (uq50.B(addVar2, nfdVar, this) == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (!z2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
        }
    }
}
