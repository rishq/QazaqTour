package defpackage;

import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.shared.tooltips.domain.Tooltip;
import io.netty.handler.codec.http.HttpConstants;
import kotlin.Unit;
import kotlin.collections.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class gi3 implements y3e {
    public final /* synthetic */ byte b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ gi3(ncr ncrVar, Function0 function0, boolean z) {
        this.b = (byte) 2;
        this.d = ncrVar;
        this.e = function0;
        this.c = z;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.b;
        byte b2 = HttpConstants.CR;
        pk5 pk5Var = qk5.a;
        boolean z = this.c;
        Object obj4 = this.e;
        Object obj5 = this.d;
        switch (b) {
            case 0:
                th3 th3Var = (th3) obj5;
                gh5 gh5Var = (gh5) obj4;
                rk5 rk5Var = (rk5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((y05) obj).getClass();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                    tb20.c(z, th3Var, gh5Var, wceVar, 0);
                } else {
                    wceVar.w0();
                }
                return Unit.a;
            case 1:
                Function1 function1 = (Function1) obj5;
                Function0 function0 = (Function0) obj4;
                s6w s6wVar = (s6w) obj;
                rk5 rk5Var2 = (rk5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                s6wVar.getClass();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= (iIntValue2 & 8) == 0 ? ((wce) rk5Var2).h(s6wVar) : ((wce) rk5Var2).j(s6wVar) ? 4 : 2;
                }
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                    u84.q(s6wVar, function1, this.c, function0, wceVar2, iIntValue2 & 14);
                } else {
                    wceVar2.w0();
                }
                return Unit.a;
            case 2:
                ncr ncrVar = (ncr) obj5;
                Function0 function2 = (Function0) obj4;
                rk5 rk5Var3 = (rk5) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((jdu) obj).getClass();
                wce wceVar3 = (wce) rk5Var3;
                if (wceVar3.t0(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    o7l o7lVarC = l7l.b;
                    if (!z) {
                        o7lVarC = c4z.c(o7lVarC, a.c(Tooltip.ForYou.ProfileMoved.INSTANCE), new f4z(), "for_you_header", false, 8);
                    }
                    szi.j(ncrVar, function2, o7lVarC, null, wceVar3, 0);
                } else {
                    wceVar3.w0();
                }
                return Unit.a;
            case 3:
                lf7 lf7Var = (lf7) obj5;
                zyu zyuVar = (zyu) obj4;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                rk5 rk5Var4 = (rk5) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                if ((iIntValue4 & 6) == 0) {
                    iIntValue4 |= ((wce) rk5Var4).i(zBooleanValue) ? 4 : 2;
                }
                wce wceVar4 = (wce) rk5Var4;
                if (wceVar4.t0(iIntValue4 & 1, (iIntValue4 & 19) != 18)) {
                    qej.D(z, lf7Var, yg8.Q(ut3.G0(l7l.b, y29.G, y29.H), !zBooleanValue, new x5u(zyuVar, (byte) 2), wceVar4, 0), wceVar4, 0);
                } else {
                    wceVar4.w0();
                }
                return Unit.a;
            case 4:
                fly flyVar = (fly) obj5;
                uhl uhlVar = flyVar.f;
                lgl lglVar = (lgl) obj4;
                ((Integer) obj3).getClass();
                wce wceVar5 = (wce) ((rk5) obj2);
                wceVar5.F0(-2137546592);
                boolean z2 = ((lbo) ((nqw) uhlVar).getValue()) == lbo.Vertical || !(wceVar5.n(lm5.n) == huh.Rtl);
                boolean zH = wceVar5.h(flyVar);
                Object objO0 = wceVar5.o0();
                if (zH || objO0 == pk5Var) {
                    objO0 = new lqw(flyVar, HttpConstants.CR);
                    wceVar5.R0(objO0);
                }
                uhl uhlVarN0 = al6.N0((Function1) objO0, wceVar5);
                Object objO1 = wceVar5.o0();
                if (objO1 == pk5Var) {
                    nq8 nq8Var = new nq8(new vz(uhlVarN0, (byte) 28));
                    wceVar5.R0(nq8Var);
                    objO1 = nq8Var;
                }
                ozu ozuVar = (ozu) objO1;
                boolean zH2 = wceVar5.h(ozuVar) | wceVar5.h(flyVar);
                Object objO2 = wceVar5.o0();
                if (zH2 || objO2 == pk5Var) {
                    objO2 = new ely(ozuVar, flyVar);
                    wceVar5.R0(objO2);
                }
                o7l o7lVarA = hzu.a(l7l.b, (ely) objO2, (lbo) ((nqw) uhlVar).getValue(), z && flyVar.b.g() != 0.0f, z2, null, lglVar, SyslogConstants.LOG_LOCAL4);
                wceVar5.w(false);
                return o7lVarA;
            default:
                Function1 function3 = (Function1) obj5;
                uhl uhlVar2 = (uhl) obj4;
                rk5 rk5Var5 = (rk5) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                ((y05) obj).getClass();
                wce wceVar6 = (wce) rk5Var5;
                if (wceVar6.t0(iIntValue5 & 1, (iIntValue5 & 17) != 16)) {
                    bpy bpyVar = nat.s;
                    boolean zH3 = wceVar6.h(function3);
                    Object objO3 = wceVar6.o0();
                    if (zH3 || objO3 == pk5Var) {
                        objO3 = new bq5(function3, uhlVar2, (byte) 12);
                        wceVar6.R0(objO3);
                    }
                    nat.z(bpyVar, z, (Function0) objO3, wceVar6, 6);
                    bpy bpyVar2 = nat.t;
                    boolean z3 = !z;
                    boolean zH4 = wceVar6.h(function3);
                    Object objO4 = wceVar6.o0();
                    if (zH4 || objO4 == pk5Var) {
                        objO4 = new bq5(function3, uhlVar2, b2);
                        wceVar6.R0(objO4);
                    }
                    nat.z(bpyVar2, z3, (Function0) objO4, wceVar6, 6);
                } else {
                    wceVar6.w0();
                }
                return Unit.a;
        }
    }

    public /* synthetic */ gi3(Object obj, boolean z, Object obj2, byte b) {
        this.b = b;
        this.d = obj;
        this.c = z;
        this.e = obj2;
    }

    public /* synthetic */ gi3(boolean z, lf7 lf7Var, zyu zyuVar) {
        this.b = (byte) 3;
        this.c = z;
        this.d = lf7Var;
        this.e = zyuVar;
    }

    public /* synthetic */ gi3(boolean z, Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = z;
        this.d = obj;
        this.e = obj2;
    }
}
