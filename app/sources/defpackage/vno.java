package defpackage;

import java.time.ZonedDateTime;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class vno extends lwx implements y3e {
    public final /* synthetic */ byte h;
    public boolean i;
    public /* synthetic */ add j;
    public /* synthetic */ Object k;
    public final /* synthetic */ ipo l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vno(byte b, ipo ipoVar, Continuation continuation) {
        super(3, continuation);
        this.h = b;
        this.l = ipoVar;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.h;
        ipo ipoVar = this.l;
        add addVar = (add) obj;
        Continuation continuation = (Continuation) obj3;
        switch (b) {
            case 0:
                vno vnoVar = new vno((byte) 0, ipoVar, continuation);
                vnoVar.j = addVar;
                vnoVar.k = obj2;
                return vnoVar.invokeSuspend(Unit.a);
            case 1:
                vno vnoVar2 = new vno((byte) 1, ipoVar, continuation);
                vnoVar2.j = addVar;
                vnoVar2.k = obj2;
                return vnoVar2.invokeSuspend(Unit.a);
            case 2:
                vno vnoVar3 = new vno((byte) 2, ipoVar, continuation);
                vnoVar3.j = addVar;
                vnoVar3.k = obj2;
                return vnoVar3.invokeSuspend(Unit.a);
            case 3:
                vno vnoVar4 = new vno((byte) 3, ipoVar, continuation);
                vnoVar4.j = addVar;
                vnoVar4.k = obj2;
                return vnoVar4.invokeSuspend(Unit.a);
            default:
                vno vnoVar5 = new vno((byte) 4, ipoVar, continuation);
                vnoVar5.j = addVar;
                vnoVar5.k = obj2;
                return vnoVar5.invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        ycd gv6Var;
        ycd gv6Var2;
        byte b = this.h;
        dz20 dz20Var = dz20.a;
        ipo ipoVar = this.l;
        Continuation continuation = null;
        switch (b) {
            case 0:
                add addVar = this.j;
                Object obj2 = this.k;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    d1o d1oVar = new d1o(oo3.r(((pcz) ipoVar.n).H), (tfg) obj2, (byte) 3);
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
            case 1:
                byte b2 = 4;
                add addVar2 = this.j;
                Object obj3 = this.k;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    ino inoVar = (ino) obj3;
                    fa00 fa00Var = inoVar.a;
                    ZonedDateTime zonedDateTime = inoVar.b;
                    qlo qloVar = inoVar.c;
                    ipo ipoVar2 = this.l;
                    tfj.b(ipoVar2.j.a(), "OverlayViewModel", "trailId=" + fa00Var + " selectedTime=" + zonedDateTime + " appliedOverlay=" + qloVar, null, 12);
                    if (qloVar == null || fa00Var == null) {
                        gv6Var = new gv6(dz20Var, (byte) 2);
                    } else {
                        gv6Var = ued.c(new cgu(new ov4((Continuation) null, ipoVar2, fa00Var, zonedDateTime, qloVar, qloVar == qlo.SnowDepthOverlay ? r78.OneDay : r78.SixtyMinutes)), new vno(b2, ipoVar2, continuation));
                    }
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (uq50.B(addVar2, gv6Var, this) == vo6Var2) {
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
            case 2:
                add addVar3 = this.j;
                Object obj4 = this.k;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (!z3) {
                    hzg.W(obj);
                    tz00 tz00Var = (tz00) obj4;
                    fa00 fa00Var2 = (fa00) tz00Var.b;
                    ycd gv6Var3 = (fa00Var2 == null || (((ygy) tz00Var.d) instanceof wgy)) ? new gv6(fno.a, (byte) 2) : new cgu(new zz0((Continuation) null, ipoVar, fa00Var2, (ZonedDateTime) tz00Var.c));
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (uq50.B(addVar3, gv6Var3, this) == vo6Var3) {
                        return vo6Var3;
                    }
                } else {
                    if (!z3) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 3:
                add addVar4 = this.j;
                Object obj5 = this.k;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                boolean z4 = this.i;
                if (!z4) {
                    hzg.W(obj);
                    ycd gv6Var4 = !((Boolean) obj5).booleanValue() ? new gv6(m6f.a, (byte) 2) : new nfd(ipoVar.i1, j740.v(new a90(oo3.r(((pcz) ipoVar.n).H), (byte) 17)), new d90(ipoVar, continuation, (byte) 15));
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (uq50.B(addVar4, gv6Var4, this) == vo6Var4) {
                        return vo6Var4;
                    }
                } else {
                    if (!z4) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            default:
                add addVar5 = this.j;
                Object obj6 = this.k;
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                boolean z5 = this.i;
                if (!z5) {
                    hzg.W(obj);
                    hno hnoVar = (hno) obj6;
                    cz20 cz20Var = cz20.a;
                    bz20 bz20Var = bz20.a;
                    List list = ipo.E1;
                    if (hnoVar != null) {
                        if (hnoVar instanceof gno) {
                            sfo sfoVar = (sfo) ((gno) hnoVar).a;
                            List list2 = ipo.E1;
                            gv6Var2 = new qm(new ycd[]{((fko) ipoVar.h).g, ued.c(j740.v(new d1o(ipoVar.m.b, ipoVar, (byte) 2)), new vno((byte) 0, ipoVar, continuation)), ipoVar.V, j740.v(new ycn(ipoVar.X, (byte) 8)), ipoVar.o.h, ipoVar.y1, ipoVar.Z}, ipoVar, sfoVar, (byte) 18);
                        } else if (hnoVar instanceof dno) {
                            gv6Var2 = new gv6(bz20Var, (byte) 2);
                        } else if (hnoVar instanceof eno) {
                            gv6Var2 = new gv6(cz20Var, (byte) 2);
                        } else if (hnoVar instanceof fno) {
                            gv6Var2 = new gv6(dz20Var, (byte) 2);
                        }
                        this.j = null;
                        this.k = null;
                        this.i = true;
                        if (uq50.B(addVar5, gv6Var2, this) == vo6Var5) {
                            return vo6Var5;
                        }
                    }
                    k530.a();
                    return null;
                }
                if (!z5) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                return Unit.a;
        }
    }
}
