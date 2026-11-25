package defpackage;

import com.alltrails.alltrails.ui.homepage.hybrid.compose.ExploreFragment;
import com.alltrails.alltrails.ui.navigator.a;
import com.alltrails.alltrails.ui.trail.flyovers.ui.b;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class gb1 extends lwx implements Function1 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ Object i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gb1(Object obj, Continuation continuation, byte b) {
        super(1, continuation);
        this.h = b;
        this.i = obj;
    }

    @Override // defpackage.x23
    public final Continuation create(Continuation continuation) {
        byte b = this.h;
        Object obj = this.i;
        switch (b) {
            case 0:
                return new gb1((hb1) obj, continuation, (byte) 0);
            case 1:
                return new gb1((re6) obj, continuation, (byte) 1);
            case 2:
                return new gb1((m2a) obj, continuation, (byte) 2);
            case 3:
                return new gb1((ExploreFragment) obj, continuation, (byte) 3);
            case 4:
                return new gb1((b) obj, continuation, (byte) 4);
            case 5:
                return new gb1((imi) obj, continuation, (byte) 5);
            case 6:
                return new gb1((a) obj, continuation, (byte) 6);
            case 7:
                return new gb1((Function0) obj, continuation, (byte) 7);
            case 8:
                return new gb1((com.alltrails.alltrails.ui.parks.b) obj, continuation, (byte) 8);
            default:
                return new gb1((jhp) obj, continuation, (byte) 9);
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Continuation continuation = (Continuation) obj;
        switch (this.h) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;
            case 6:
                break;
            case 7:
                break;
            case 8:
                break;
        }
        return ((gb1) create(continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object value;
        aaa aaaVar;
        Object value2;
        Object value3;
        byte b = this.h;
        Object obj2 = this.i;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((hb1) obj2).d();
                return Unit.a;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                re6 re6Var = (re6) obj2;
                re6Var.W.g(new k5o((u8h) re6Var.j.f));
                return Unit.a;
            case 2:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                m2a m2aVar = (m2a) obj2;
                e6x e6xVar = m2aVar.i;
                do {
                    value = e6xVar.getValue();
                    aaaVar = aaa.b;
                    aaaVar.getClass();
                } while (!e6xVar.k(value, aaaVar));
                e6x e6xVar2 = m2aVar.j;
                do {
                    value2 = e6xVar2.getValue();
                } while (!e6xVar2.k(value2, jaa.b));
                e6x e6xVar3 = m2aVar.k;
                do {
                    value3 = e6xVar3.getValue();
                } while (!e6xVar3.k(value3, jaa.b));
                m2aVar.l = null;
                m2aVar.m = null;
                return Unit.a;
            case 3:
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ofy ofyVar = (ofy) ((un8) ((ExploreFragment) obj2).U().t).c;
                ofyVar.c(ykb.FromAppLaunchTimeToInteractive);
                ofyVar.c(ykb.FromHomepageLaunchTimeToInteractive);
                return Unit.a;
            case 4:
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                int i = b.y;
                ((b) obj2).M6();
                return Unit.a;
            case 5:
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((imu) ((imi) obj2).f).a();
                return Unit.a;
            case 6:
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                dgh[] dghVarArr = a.q2;
                ((a) obj2).L6(ptm.a);
                return Unit.a;
            case 7:
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return ((Function0) obj2).invoke();
            case 8:
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                com.alltrails.alltrails.ui.parks.b bVar = (com.alltrails.alltrails.ui.parks.b) obj2;
                String strD6 = bVar.D6();
                Object value4 = bVar.c.d.b.getValue();
                nhp nhpVar = value4 instanceof nhp ? (nhp) value4 : null;
                g2l g2lVar = nhpVar != null ? nhpVar.i : null;
                if (strD6 != null && g2lVar != null) {
                    String str = g2lVar.d;
                    String str2 = str == null ? strD6 : str;
                    uih uihVar = g2lVar.c.a;
                    ln1.f0(a930.G(bVar), null, null, new wxo(bVar, (Continuation) null, bVar, str2, g2lVar, uihVar != null ? uihVar.c() : null), 3);
                }
                return Unit.a;
            default:
                vo6 vo6Var10 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return (jhp) obj2;
        }
    }
}
