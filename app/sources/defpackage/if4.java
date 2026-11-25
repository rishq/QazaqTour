package defpackage;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import ch.qos.logback.core.net.SyslogConstants;
import com.alltrails.alltrails.R;
import io.netty.handler.codec.http.HttpConstants;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class if4 implements y3e {
    public final /* synthetic */ byte b;

    public /* synthetic */ if4(byte b) {
        this.b = b;
    }

    private final Object a(Object obj, Object obj2, Object obj3) {
        rk5 rk5Var = (rk5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((ek3) obj).getClass();
        wce wceVar = (wce) rk5Var;
        if (wceVar.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
            o7l o7lVarC = phw.c(l7l.b, 1.0f);
            zfx.b.getClass();
            x05 x05VarA = v05.a(new j42(y29.D, true, new b31((byte) 25)), jy9.o, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarC);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            vlf.u.J(new apy("Plan your visit"), null, null, null, null, 0, 0, null, null, null, wceVar, 0, 1022);
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            aa4.c(ax8.C, "Fee required", wceVar, 48);
            aa4.c(hx8.o, "Dogs not allowed", wceVar, 48);
            aa4.c(gx8.r, "Rivers", wceVar, 48);
            e78.d(wceVar, new uvh(1.0f, true));
            jy9 jy9Var = jy9.r;
            apy apyVar = new apy("Show more");
            Object objO0 = wceVar.o0();
            if (objO0 == qk5.a) {
                objO0 = new te4((byte) 22);
                wceVar.R0(objO0);
            }
            jy9Var.y(apyVar, null, (Function0) objO0, null, null, false, false, null, null, 0, 0, wceVar, 432, 4088);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        return Unit.a;
    }

    private final Object b(Object obj, Object obj2, Object obj3) {
        rk5 rk5Var = (rk5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ss4 ss4Var = ss4.f;
        ((y05) obj).getClass();
        wce wceVar = (wce) rk5Var;
        if (wceVar.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
            x05 x05VarA = v05.a(new j42(16.0f, true, new b31((byte) 25)), jy9.o, wceVar, 6);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            l7l l7lVar = l7l.b;
            o7l o7lVarF = e78.F(wceVar, l7lVar);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            x94.d(wceVar, 0);
            x94.g(wceVar, 0);
            x94.e(wceVar, 0);
            x94.i(wceVar, 0);
            y94.a.d(wceVar, 6);
            cvt.m(wceVar, 0);
            bx9 bx9Var = t94.a;
            pa4 pa4Var = aa4.a;
            na4 na4Var = na4.Md;
            ss4Var.g(pa4Var, phw.r(l7lVar, 200.0f), na4Var, null, null, null, u8o.c, wceVar, 12583350, SyslogConstants.LOG_CLOCK);
            mx8 mx8Var = zfx.a;
            ss4Var.f(new pa4(ay8.d), new n030((byte) 10), null, na4.Sm, oa4.Ghost, wceVar, 27648);
            ss4Var.g(pa4Var, phw.r(l7lVar, 260.0f), na4Var, oa4.Outline, null, null, u8o.g, wceVar, 12586422, SyslogConstants.LOG_ALERT);
            ss4Var.g(new ra4("https://images.invalid.local/eyJidWNrZXQiOiJhc3NldHMuYWxsdHJhaWxzLmNvbSIsImtleSI6InVwbG9hZHMvcGhvdG8vaW1hZ2UvMTE5NTU2NjQzL2MyN2ZlNDE0ODdkYzRhNGZjMWE2NmRlZjI0ODcwYTZkLmpwZyIsImVkaXRzIjp7InRvRm9ybWF0Ijoid2VicCIsInJlc2l6ZSI6eyJ3aWR0aCI6IjIwNDgiLCJoZWlnaHQiOiIyMDQ4IiwiZml0IjoiaW5zaWRlIn0sInJvdGF0ZSI6bnVsbCwianBlZyI6eyJ0cmVsbGlzUXVhbnRpc2F0aW9uIjp0cnVlLCJvdmVyc2hvb3REZXJpbmdpbmciOnRydWUsIm9wdGltaXNlU2NhbnMiOnRydWUsInF1YW50aXNhdGlvblRhYmxlIjozfX19", sa4.TopAndBottom), phw.r(l7lVar, 220.0f), null, null, new e94(2.0f, 3.0f), null, u8o.h, wceVar, 12582960, 108);
            ss4Var.g(pa4Var, phw.g(phw.r(l7lVar, 240.0f), 300.0f), null, null, null, null, u8o.i, wceVar, 12582966, 124);
            wceVar.F0(-639292404);
            for (na4 na4Var2 : na4.getEntries()) {
                ss4Var.g(aa4.a, null, na4Var2, null, null, null, szr.K(-1064044395, wceVar, new uu1(na4Var2, (byte) 9)), wceVar, 12582918, 122);
            }
            wceVar.w(false);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        return Unit.a;
    }

    private final Object c(Object obj, Object obj2, Object obj3) {
        rk5 rk5Var = (rk5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((ek3) obj).getClass();
        wce wceVar = (wce) rk5Var;
        if (wceVar.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
            zfx.b.getClass();
            x05 x05VarA = v05.a(new j42(y29.C, true, new b31((byte) 25)), jy9.o, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            l7l l7lVar = l7l.b;
            o7l o7lVarF = e78.F(wceVar, l7lVar);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar, x05VarA, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar, o7lVarF, wa1Var4);
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarE);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            x94.a(null, wceVar, 0, 1);
            vlf vlfVar = vlf.j;
            mx8 mx8Var = mx8.a;
            fx8 fx8Var = fx8.i;
            o7l o7lVarF0 = ut3.F0(fk3.a.a(l7lVar, jy9.e), y29.E);
            Object objO0 = wceVar.o0();
            if (objO0 == qk5.a) {
                objO0 = new te4((byte) 23);
                wceVar.R0(objO0);
            }
            vlfVar.G(fx8Var, "Save", null, o7lVarF0, false, null, null, null, (Function0) objO0, wceVar, 100663728, 240);
            wceVar.w(true);
            vlf.u.J(new apy("City, Lake, and Valley View Loop"), null, null, null, null, 0, 0, null, null, null, wceVar, 0, 1022);
            aa4.b("Ernest E Debs Regional Park", wceVar, 6);
            aa4.b("★ 4.6 · Moderate · 2.9 mi · Est. 1.5–2 hr", wceVar, 6);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        return Unit.a;
    }

    private final Object e(Object obj, Object obj2, Object obj3) {
        rk5 rk5Var = (rk5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((od1) obj).getClass();
        wce wceVar = (wce) rk5Var;
        if (wceVar.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
            nat.d(wceVar, 0);
        } else {
            wceVar.w0();
        }
        return Unit.a;
    }

    private final Object f(Object obj, Object obj2, Object obj3) {
        rk5 rk5Var = (rk5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((exh) obj).getClass();
        wce wceVar = (wce) rk5Var;
        if (wceVar.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
            nat.x(wceVar, 0);
        } else {
            wceVar.w0();
        }
        return Unit.a;
    }

    private final Object g(Object obj, Object obj2, Object obj3) {
        rk5 rk5Var = (rk5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((exh) obj).getClass();
        wce wceVar = (wce) rk5Var;
        if (wceVar.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
            nat.c(wceVar, 0);
        } else {
            wceVar.w0();
        }
        return Unit.a;
    }

    private final Object h(Object obj, Object obj2, Object obj3) {
        rk5 rk5Var = (rk5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((jdu) obj).getClass();
        wce wceVar = (wce) rk5Var;
        if (!wceVar.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
            wceVar.w0();
        }
        return Unit.a;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.b;
        pk5 pk5Var = qk5.a;
        l7l l7lVar = l7l.b;
        switch (b) {
            case 0:
                o7l o7lVar = (o7l) obj;
                ((Integer) obj3).getClass();
                o7lVar.getClass();
                wce wceVar = (wce) ((rk5) obj2);
                wceVar.F0(719387841);
                mx8 mx8Var = zfx.a;
                o7l o7lVarN = yg8.n(o7lVar, cy8.d.d(wceVar), bb20.k);
                wceVar.w(false);
                return o7lVarN;
            case 1:
                ook ookVar = (ook) obj;
                znk znkVar = (znk) obj2;
                b96 b96Var = (b96) obj3;
                ookVar.getClass();
                znkVar.getClass();
                boolean zC = b96.c(b96Var.a);
                long j = b96Var.a;
                int iB = zC ? gmk.b(b96.g(j) * 0.7f) : b96.g(j);
                long j2 = b96Var.a;
                jdq jdqVarS = znkVar.S(b96.a(j2, 0, 0, Math.min(b96.i(j2), iB), iB, 3));
                return ook.w0(ookVar, jdqVarS.b, jdqVarS.c, new c53(jdqVarS, (byte) 2));
            case 2:
                rk5 rk5Var = (rk5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((qw8) obj).getClass();
                wce wceVar2 = (wce) rk5Var;
                if (!wceVar2.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                    wceVar2.w0();
                }
                return Unit.a;
            case 3:
                rk5 rk5Var2 = (rk5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((exh) obj).getClass();
                wce wceVar3 = (wce) rk5Var2;
                if (wceVar3.t0(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    vlf.u.y(new apy("Identity Service Options"), null, null, null, riy.Size300, null, null, 0, 0, null, wceVar3, 24576, 0, 1006);
                } else {
                    wceVar3.w0();
                }
                return Unit.a;
            case 4:
                rk5 rk5Var3 = (rk5) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                wce wceVar4 = (wce) rk5Var3;
                if (!wceVar4.t0(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    wceVar4.w0();
                }
                return Unit.a;
            case 5:
                rk5 rk5Var4 = (rk5) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                wce wceVar5 = (wce) rk5Var4;
                if (!wceVar5.t0(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                    wceVar5.w0();
                }
                return Unit.a;
            case 6:
                rk5 rk5Var5 = (rk5) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                ((exh) obj).getClass();
                wce wceVar6 = (wce) rk5Var5;
                if (wceVar6.t0(iIntValue5 & 1, (iIntValue5 & 17) != 16)) {
                    zfx.b.getClass();
                    e78.d(wceVar6, phw.g(l7lVar, y29.G));
                } else {
                    wceVar6.w0();
                }
                return Unit.a;
            case 7:
                rk5 rk5Var6 = (rk5) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                ((exh) obj).getClass();
                wce wceVar7 = (wce) rk5Var6;
                if (wceVar7.t0(iIntValue6 & 1, (iIntValue6 & 17) != 16)) {
                    v5g.x(wceVar7, 0);
                } else {
                    wceVar7.w0();
                }
                return Unit.a;
            case 8:
                jdu jduVar = (jdu) obj;
                rk5 rk5Var7 = (rk5) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                jduVar.getClass();
                if ((iIntValue7 & 6) == 0) {
                    iIntValue7 |= ((wce) rk5Var7).h(jduVar) ? 4 : 2;
                }
                wce wceVar8 = (wce) rk5Var7;
                if (wceVar8.t0(iIntValue7 & 1, (iIntValue7 & 19) != 18)) {
                    ofj ofjVar = ofj.p;
                    zfx.a.getClass();
                    mx8 mx8Var2 = mx8.a;
                    bx8 bx8Var = bx8.s;
                    m29 m29Var = m29.d;
                    ofjVar.a(bx8Var, a9g.b, null, null, null, m29Var, wceVar8, 432, 24);
                    vlf.u.I(new bpy(R.string.base_user_reminder_snackbar_text), ut3.H0(jduVar.a(1.0f, l7lVar, true), 16.0f, 0.0f, 2), new uhy(3), m29Var, null, 0, 0, null, null, null, wceVar8, 0, 0, 1008);
                } else {
                    wceVar8.w0();
                }
                return Unit.a;
            case 9:
                rk5 rk5Var8 = (rk5) obj2;
                int iIntValue8 = ((Integer) obj3).intValue();
                ((ek3) obj).getClass();
                wce wceVar9 = (wce) rk5Var8;
                if (wceVar9.t0(iIntValue8 & 1, (iIntValue8 & 17) != 16)) {
                    x05 x05VarA = v05.a(new j42(12.0f, true, new b31((byte) 25)), jy9.o, wceVar9, 6);
                    int iHashCode = Long.hashCode(wceVar9.T);
                    q2q q2qVarP = wceVar9.p();
                    o7l o7lVarF = e78.F(wceVar9, l7lVar);
                    jk5.j0.getClass();
                    vuh vuhVar = ik5.b;
                    wceVar9.J0();
                    if (wceVar9.S) {
                        wceVar9.o(vuhVar);
                    } else {
                        wceVar9.U0();
                    }
                    wa1 wa1Var = ik5.g;
                    h7z.f(wceVar9, x05VarA, wa1Var);
                    wa1 wa1Var2 = ik5.f;
                    h7z.f(wceVar9, q2qVarP, wa1Var2);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    wa1 wa1Var3 = ik5.j;
                    h7z.b(wceVar9, numValueOf, wa1Var3);
                    qa0 qa0Var = ik5.k;
                    h7z.e(wceVar9, qa0Var);
                    wa1 wa1Var4 = ik5.d;
                    h7z.f(wceVar9, o7lVarF, wa1Var4);
                    vlf.u.J(new apy("Guides to Yosemite"), null, null, null, null, 0, 0, null, null, null, wceVar9, 0, 1022);
                    o7l o7lVarQ = szr.Q(l7lVar, szr.L(wceVar9), true, false);
                    idu iduVarA = hdu.a(new j42(12.0f, true, new b31((byte) 25)), jy9.l, wceVar9, 6);
                    int iHashCode2 = Long.hashCode(wceVar9.T);
                    q2q q2qVarP2 = wceVar9.p();
                    o7l o7lVarF2 = e78.F(wceVar9, o7lVarQ);
                    wceVar9.J0();
                    if (wceVar9.S) {
                        wceVar9.o(vuhVar);
                    } else {
                        wceVar9.U0();
                    }
                    h7z.f(wceVar9, iduVarA, wa1Var);
                    h7z.f(wceVar9, q2qVarP2, wa1Var2);
                    u.A(iHashCode2, wceVar9, wa1Var3, wceVar9, qa0Var);
                    h7z.f(wceVar9, o7lVarF2, wa1Var4);
                    wceVar9.F0(-15242378);
                    Iterator it = x94.a.iterator();
                    while (it.hasNext()) {
                        x94.b((lcf) it.next(), wceVar9, 0);
                    }
                    jwo.r(wceVar9, false, true, true);
                } else {
                    wceVar9.w0();
                }
                return Unit.a;
            case 10:
                rk5 rk5Var9 = (rk5) obj2;
                int iIntValue9 = ((Integer) obj3).intValue();
                ((ek3) obj).getClass();
                wce wceVar10 = (wce) rk5Var9;
                if (wceVar10.t0(iIntValue9 & 1, (iIntValue9 & 17) != 16)) {
                    final zk60 zk60Var = new zk60((Context) wceVar10.n(AndroidCompositionLocals_androidKt.b), HttpConstants.CR);
                    zfx.b.getClass();
                    x05 x05VarA2 = v05.a(new j42(y29.C, true, new b31((byte) 25)), jy9.o, wceVar10, 0);
                    int iHashCode3 = Long.hashCode(wceVar10.T);
                    q2q q2qVarP3 = wceVar10.p();
                    l7l l7lVar2 = l7l.b;
                    o7l o7lVarF3 = e78.F(wceVar10, l7lVar2);
                    jk5.j0.getClass();
                    vuh vuhVar2 = ik5.b;
                    wceVar10.J0();
                    if (wceVar10.S) {
                        wceVar10.o(vuhVar2);
                    } else {
                        wceVar10.U0();
                    }
                    wa1 wa1Var5 = ik5.g;
                    h7z.f(wceVar10, x05VarA2, wa1Var5);
                    wa1 wa1Var6 = ik5.f;
                    h7z.f(wceVar10, q2qVarP3, wa1Var6);
                    Integer numValueOf2 = Integer.valueOf(iHashCode3);
                    wa1 wa1Var7 = ik5.j;
                    h7z.b(wceVar10, numValueOf2, wa1Var7);
                    qa0 qa0Var2 = ik5.k;
                    h7z.e(wceVar10, qa0Var2);
                    wa1 wa1Var8 = ik5.d;
                    h7z.f(wceVar10, o7lVarF3, wa1Var8);
                    o7l o7lVarE = phw.e(l7lVar2, 1.0f);
                    ka3 ka3Var = jy9.c;
                    mok mokVarC = rj3.c(ka3Var, false);
                    int iHashCode4 = Long.hashCode(wceVar10.T);
                    q2q q2qVarP4 = wceVar10.p();
                    o7l o7lVarF4 = e78.F(wceVar10, o7lVarE);
                    wceVar10.J0();
                    if (wceVar10.S) {
                        wceVar10.o(vuhVar2);
                    } else {
                        wceVar10.U0();
                    }
                    h7z.f(wceVar10, mokVarC, wa1Var5);
                    h7z.f(wceVar10, q2qVarP4, wa1Var6);
                    u.A(iHashCode4, wceVar10, wa1Var7, wceVar10, qa0Var2);
                    h7z.f(wceVar10, o7lVarF4, wa1Var8);
                    x94.a(null, wceVar10, 0, 1);
                    vlf vlfVar = vlf.j;
                    mx8 mx8Var3 = mx8.a;
                    bx8 bx8Var2 = bx8.s;
                    fk3 fk3Var = fk3.a;
                    o7l o7lVarA = fk3Var.a(l7lVar2, ka3Var);
                    float f = y29.E;
                    o7l o7lVarF0 = ut3.F0(o7lVarA, f);
                    boolean zJ = wceVar10.j(zk60Var);
                    Object objO0 = wceVar10.o0();
                    if (zJ || objO0 == pk5Var) {
                        final byte b2 = 1;
                        objO0 = new Function0() { // from class: lh5
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                byte b3 = b2;
                                zk60 zk60Var2 = zk60Var;
                                switch (b3) {
                                    case 0:
                                        zk60Var2.E("Download button clicked");
                                        break;
                                    case 1:
                                        zk60Var2.E("Completed button clicked");
                                        break;
                                    default:
                                        zk60Var2.E("Save button clicked");
                                        break;
                                }
                                return Unit.a;
                            }
                        };
                        wceVar10.R0(objO0);
                    }
                    vlfVar.G(bx8Var2, "Completed", null, o7lVarF0, false, null, null, null, (Function0) objO0, wceVar10, 432, 240);
                    fx8 fx8Var = fx8.i;
                    o7l o7lVarF1 = ut3.F0(fk3Var.a(l7lVar2, jy9.e), f);
                    boolean zJ2 = wceVar10.j(zk60Var);
                    Object objO1 = wceVar10.o0();
                    if (zJ2 || objO1 == pk5Var) {
                        final byte b3 = 2;
                        objO1 = new Function0() { // from class: lh5
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                byte b4 = b3;
                                zk60 zk60Var2 = zk60Var;
                                switch (b4) {
                                    case 0:
                                        zk60Var2.E("Download button clicked");
                                        break;
                                    case 1:
                                        zk60Var2.E("Completed button clicked");
                                        break;
                                    default:
                                        zk60Var2.E("Save button clicked");
                                        break;
                                }
                                return Unit.a;
                            }
                        };
                        wceVar10.R0(objO1);
                    }
                    vlfVar.G(fx8Var, "Save", null, o7lVarF1, false, null, null, null, (Function0) objO1, wceVar10, 432, 240);
                    wceVar10.w(true);
                    ja3 ja3Var = jy9.m;
                    h42 h42Var = al6.b;
                    idu iduVarA2 = hdu.a(h42Var, ja3Var, wceVar10, 48);
                    int iHashCode5 = Long.hashCode(wceVar10.T);
                    q2q q2qVarP5 = wceVar10.p();
                    o7l o7lVarF5 = e78.F(wceVar10, l7lVar2);
                    wceVar10.J0();
                    if (wceVar10.S) {
                        wceVar10.o(vuhVar2);
                    } else {
                        wceVar10.U0();
                    }
                    h7z.f(wceVar10, iduVarA2, wa1Var5);
                    h7z.f(wceVar10, q2qVarP5, wa1Var6);
                    u.A(iHashCode5, wceVar10, wa1Var7, wceVar10, qa0Var2);
                    h7z.f(wceVar10, o7lVarF5, wa1Var8);
                    vlf.u.J(new apy("Mount Storm King"), new uvh(1.0f, true), null, null, null, 0, 0, null, null, null, wceVar10, 0, 1020);
                    dx8 dx8Var = dx8.q;
                    boolean zJ3 = wceVar10.j(zk60Var);
                    Object objO2 = wceVar10.o0();
                    if (zJ3 || objO2 == pk5Var) {
                        final byte b4 = 0;
                        objO2 = new Function0() { // from class: lh5
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                byte b5 = b4;
                                zk60 zk60Var2 = zk60Var;
                                switch (b5) {
                                    case 0:
                                        zk60Var2.E("Download button clicked");
                                        break;
                                    case 1:
                                        zk60Var2.E("Completed button clicked");
                                        break;
                                    default:
                                        zk60Var2.E("Save button clicked");
                                        break;
                                }
                                return Unit.a;
                            }
                        };
                        wceVar10.R0(objO2);
                    }
                    vlfVar.x(dx8Var, "Download", null, null, false, null, null, null, (Function0) objO2, wceVar10, 432, 248);
                    wceVar10.w(true);
                    x94.j("Port Angeles, Washington", wceVar10, 6);
                    idu iduVarA3 = hdu.a(h42Var, ja3Var, wceVar10, 48);
                    int iHashCode6 = Long.hashCode(wceVar10.T);
                    q2q q2qVarP6 = wceVar10.p();
                    o7l o7lVarF6 = e78.F(wceVar10, l7lVar2);
                    wceVar10.J0();
                    if (wceVar10.S) {
                        wceVar10.o(vuhVar2);
                    } else {
                        wceVar10.U0();
                    }
                    h7z.f(wceVar10, iduVarA3, wa1Var5);
                    h7z.f(wceVar10, q2qVarP6, wa1Var6);
                    u.A(iHashCode6, wceVar10, wa1Var7, wceVar10, qa0Var2);
                    h7z.f(wceVar10, o7lVarF6, wa1Var8);
                    wgj.q(4.8d, l7lVar2, null, 0, null, wceVar10, 54, 28);
                    x94.j(" · ", wceVar10, 6);
                    ofj ofjVar2 = ofj.p;
                    sf9 sf9Var = sf9.Hard;
                    ofjVar2.o(sf9Var.getIconSource(), null, null, m8g.ExtraSmall, sf9Var.getIconTint(), wceVar10, 3120, 4);
                    x94.j(" Hard · 4.1 mi · Est. 3h 25m", wceVar10, 6);
                    wceVar10.w(true);
                    wceVar10.w(true);
                } else {
                    wceVar10.w0();
                }
                return Unit.a;
            case 11:
                rk5 rk5Var10 = (rk5) obj2;
                int iIntValue10 = ((Integer) obj3).intValue();
                ((ek3) obj).getClass();
                wce wceVar11 = (wce) rk5Var10;
                if (!wceVar11.t0(iIntValue10 & 1, (iIntValue10 & 17) != 16)) {
                    wceVar11.w0();
                }
                return Unit.a;
            case 12:
                ek3 ek3Var = (ek3) obj;
                rk5 rk5Var11 = (rk5) obj2;
                int iIntValue11 = ((Integer) obj3).intValue();
                ek3Var.getClass();
                if ((iIntValue11 & 6) == 0) {
                    iIntValue11 |= ((wce) rk5Var11).h(ek3Var) ? 4 : 2;
                }
                wce wceVar12 = (wce) rk5Var11;
                if (wceVar12.t0(iIntValue11 & 1, (iIntValue11 & 19) != 18)) {
                    o7l o7lVarA2 = ek3Var.a(l7lVar, jy9.i);
                    x05 x05VarA3 = v05.a(al6.d, jy9.o, wceVar12, 0);
                    int iHashCode7 = Long.hashCode(wceVar12.T);
                    q2q q2qVarP7 = wceVar12.p();
                    o7l o7lVarF7 = e78.F(wceVar12, o7lVarA2);
                    jk5.j0.getClass();
                    vuh vuhVar3 = ik5.b;
                    wceVar12.J0();
                    if (wceVar12.S) {
                        wceVar12.o(vuhVar3);
                    } else {
                        wceVar12.U0();
                    }
                    wa1 wa1Var9 = ik5.g;
                    h7z.f(wceVar12, x05VarA3, wa1Var9);
                    wa1 wa1Var10 = ik5.f;
                    h7z.f(wceVar12, q2qVarP7, wa1Var10);
                    Integer numValueOf3 = Integer.valueOf(iHashCode7);
                    wa1 wa1Var11 = ik5.j;
                    h7z.b(wceVar12, numValueOf3, wa1Var11);
                    qa0 qa0Var3 = ik5.k;
                    h7z.e(wceVar12, qa0Var3);
                    wa1 wa1Var12 = ik5.d;
                    h7z.f(wceVar12, o7lVarF7, wa1Var12);
                    vlf vlfVar2 = vlf.u;
                    apy apyVar = new apy("Half Dome");
                    riy riyVar = riy.Size200;
                    mx8 mx8Var4 = zfx.a;
                    f29 f29Var = f29.d;
                    vlfVar2.y(apyVar, null, null, f29Var, riyVar, null, null, 0, 0, null, wceVar12, 24576, 0, 998);
                    idu iduVarA4 = hdu.a(al6.b, jy9.m, wceVar12, 48);
                    int iHashCode8 = Long.hashCode(wceVar12.T);
                    q2q q2qVarP8 = wceVar12.p();
                    o7l o7lVarF8 = e78.F(wceVar12, l7lVar);
                    wceVar12.J0();
                    if (wceVar12.S) {
                        wceVar12.o(vuhVar3);
                    } else {
                        wceVar12.U0();
                    }
                    h7z.f(wceVar12, iduVarA4, wa1Var9);
                    h7z.f(wceVar12, q2qVarP8, wa1Var10);
                    u.A(iHashCode8, wceVar12, wa1Var11, wceVar12, qa0Var3);
                    h7z.f(wceVar12, o7lVarF8, wa1Var12);
                    vlfVar2.I(new apy("Show photos "), null, null, f29Var, uiy.Size100, 0, 0, null, null, null, wceVar12, 24576, 0, 998);
                    ofj ofjVar3 = ofj.p;
                    mx8 mx8Var5 = mx8.a;
                    ofjVar3.o(bx8.k, null, null, m8g.ExtraSmall, f29Var, wceVar12, 3120, 4);
                    wceVar12.w(true);
                    wceVar12.w(true);
                } else {
                    wceVar12.w0();
                }
                return Unit.a;
            case 13:
                rk5 rk5Var12 = (rk5) obj2;
                int iIntValue12 = ((Integer) obj3).intValue();
                ((ek3) obj).getClass();
                wce wceVar13 = (wce) rk5Var12;
                if (wceVar13.t0(iIntValue12 & 1, (iIntValue12 & 17) != 16)) {
                    zfx.b.getClass();
                    x05 x05VarA4 = v05.a(new j42(y29.E, true, new b31((byte) 25)), jy9.o, wceVar13, 0);
                    int iHashCode9 = Long.hashCode(wceVar13.T);
                    q2q q2qVarP9 = wceVar13.p();
                    o7l o7lVarF9 = e78.F(wceVar13, l7lVar);
                    jk5.j0.getClass();
                    vuh vuhVar4 = ik5.b;
                    wceVar13.J0();
                    if (wceVar13.S) {
                        wceVar13.o(vuhVar4);
                    } else {
                        wceVar13.U0();
                    }
                    wa1 wa1Var13 = ik5.g;
                    h7z.f(wceVar13, x05VarA4, wa1Var13);
                    wa1 wa1Var14 = ik5.f;
                    h7z.f(wceVar13, q2qVarP9, wa1Var14);
                    Integer numValueOf4 = Integer.valueOf(iHashCode9);
                    wa1 wa1Var15 = ik5.j;
                    h7z.b(wceVar13, numValueOf4, wa1Var15);
                    qa0 qa0Var4 = ik5.k;
                    h7z.e(wceVar13, qa0Var4);
                    wa1 wa1Var16 = ik5.d;
                    h7z.f(wceVar13, o7lVarF9, wa1Var16);
                    o7l o7lVarN2 = yg8.n(phw.n(l7lVar, y29.v), my8.d.d(wceVar13), pwt.a);
                    mok mokVarC2 = rj3.c(jy9.g, false);
                    int iHashCode10 = Long.hashCode(wceVar13.T);
                    q2q q2qVarP10 = wceVar13.p();
                    o7l o7lVarF10 = e78.F(wceVar13, o7lVarN2);
                    wceVar13.J0();
                    if (wceVar13.S) {
                        wceVar13.o(vuhVar4);
                    } else {
                        wceVar13.U0();
                    }
                    h7z.f(wceVar13, mokVarC2, wa1Var13);
                    h7z.f(wceVar13, q2qVarP10, wa1Var14);
                    u.A(iHashCode10, wceVar13, wa1Var15, wceVar13, qa0Var4);
                    h7z.f(wceVar13, o7lVarF10, wa1Var16);
                    ofj ofjVar4 = ofj.p;
                    mx8 mx8Var6 = mx8.a;
                    ofjVar4.o(gx8.H, null, null, null, iz8.d, wceVar13, 48, 12);
                    wceVar13.w(true);
                    vlf vlfVar3 = vlf.u;
                    vlfVar3.y(new apy("Primary headline"), null, null, null, riy.Size300, null, null, 0, 0, null, wceVar13, 24576, 0, 1006);
                    vlfVar3.I(new apy("Supporting copy lorem ipsum nulla non metus auctor fringilla"), null, null, o29.d, null, 0, 0, null, null, null, wceVar13, 0, 0, 1014);
                    jy9 jy9Var = jy9.r;
                    apy apyVar2 = new apy("Call to action");
                    Object objO3 = wceVar13.o0();
                    if (objO3 == pk5Var) {
                        objO3 = new te4((byte) 19);
                        wceVar13.R0(objO3);
                    }
                    jy9Var.t(apyVar2, null, (Function0) objO3, null, null, false, false, null, null, 0, 0, wceVar13, 432, 0, 4088);
                    wceVar13.w(true);
                } else {
                    wceVar13.w0();
                }
                return Unit.a;
            case 14:
                rk5 rk5Var13 = (rk5) obj2;
                int iIntValue13 = ((Integer) obj3).intValue();
                ((ek3) obj).getClass();
                wce wceVar14 = (wce) rk5Var13;
                if (!wceVar14.t0(iIntValue13 & 1, (iIntValue13 & 17) != 16)) {
                    wceVar14.w0();
                }
                return Unit.a;
            case 15:
                rk5 rk5Var14 = (rk5) obj2;
                int iIntValue14 = ((Integer) obj3).intValue();
                ((ek3) obj).getClass();
                wce wceVar15 = (wce) rk5Var14;
                if (wceVar15.t0(iIntValue14 & 1, (iIntValue14 & 17) != 16)) {
                    zfx.b.getClass();
                    x05 x05VarA5 = v05.a(new j42(y29.C, true, new b31((byte) 25)), jy9.o, wceVar15, 0);
                    int iHashCode11 = Long.hashCode(wceVar15.T);
                    q2q q2qVarP11 = wceVar15.p();
                    o7l o7lVarF11 = e78.F(wceVar15, l7lVar);
                    jk5.j0.getClass();
                    vuh vuhVar5 = ik5.b;
                    wceVar15.J0();
                    if (wceVar15.S) {
                        wceVar15.o(vuhVar5);
                    } else {
                        wceVar15.U0();
                    }
                    h7z.f(wceVar15, x05VarA5, ik5.g);
                    h7z.f(wceVar15, q2qVarP11, ik5.f);
                    h7z.b(wceVar15, Integer.valueOf(iHashCode11), ik5.j);
                    h7z.e(wceVar15, ik5.k);
                    h7z.f(wceVar15, o7lVarF11, ik5.d);
                    aa4.a("https://www.invalid.localxxxxxxxxxxxxxxxtrails/10259625/profile_photo?size=larger_wide", f94.c, null, wceVar15, 54);
                    vlf.u.J(new apy("Top Picks in Mount Rainier"), null, null, null, null, 0, 0, null, null, null, wceVar15, 0, 1022);
                    wceVar15.w(true);
                } else {
                    wceVar15.w0();
                }
                return Unit.a;
            case 16:
                rk5 rk5Var15 = (rk5) obj2;
                int iIntValue15 = ((Integer) obj3).intValue();
                ((ek3) obj).getClass();
                wce wceVar16 = (wce) rk5Var15;
                if (wceVar16.t0(iIntValue15 & 1, (iIntValue15 & 17) != 16)) {
                    aa4.a("https://images.invalid.local/eyJidWNrZXQiOiJhc3NldHMuYWxsdHJhaWxzLmNvbSIsImtleSI6InVwbG9hZHMvcGhvdG8vaW1hZ2UvMTE5NTU2NjQzL2MyN2ZlNDE0ODdkYzRhNGZjMWE2NmRlZjI0ODcwYTZkLmpwZyIsImVkaXRzIjp7InRvRm9ybWF0Ijoid2VicCIsInJlc2l6ZSI6eyJ3aWR0aCI6IjIwNDgiLCJoZWlnaHQiOiIyMDQ4IiwiZml0IjoiaW5zaWRlIn0sInJvdGF0ZSI6bnVsbCwianBlZyI6eyJ0cmVsbGlzUXVhbnRpc2F0aW9uIjp0cnVlLCJvdmVyc2hvb3REZXJpbmdpbmciOnRydWUsIm9wdGltaXNlU2NhbnMiOnRydWUsInF1YW50aXNhdGlvblRhYmxlIjozfX19", g94.c, null, wceVar16, 54);
                } else {
                    wceVar16.w0();
                }
                return Unit.a;
            case 17:
                rk5 rk5Var16 = (rk5) obj2;
                int iIntValue16 = ((Integer) obj3).intValue();
                ((ek3) obj).getClass();
                wce wceVar17 = (wce) rk5Var16;
                if (wceVar17.t0(iIntValue16 & 1, (iIntValue16 & 17) != 16)) {
                    zfx.b.getClass();
                    x05 x05VarA6 = v05.a(new j42(y29.C, true, new b31((byte) 25)), jy9.o, wceVar17, 0);
                    int iHashCode12 = Long.hashCode(wceVar17.T);
                    q2q q2qVarP12 = wceVar17.p();
                    o7l o7lVarF12 = e78.F(wceVar17, l7lVar);
                    jk5.j0.getClass();
                    vuh vuhVar6 = ik5.b;
                    wceVar17.J0();
                    if (wceVar17.S) {
                        wceVar17.o(vuhVar6);
                    } else {
                        wceVar17.U0();
                    }
                    wa1 wa1Var17 = ik5.g;
                    h7z.f(wceVar17, x05VarA6, wa1Var17);
                    wa1 wa1Var18 = ik5.f;
                    h7z.f(wceVar17, q2qVarP12, wa1Var18);
                    Integer numValueOf5 = Integer.valueOf(iHashCode12);
                    wa1 wa1Var19 = ik5.j;
                    h7z.b(wceVar17, numValueOf5, wa1Var19);
                    qa0 qa0Var5 = ik5.k;
                    h7z.e(wceVar17, qa0Var5);
                    wa1 wa1Var20 = ik5.d;
                    h7z.f(wceVar17, o7lVarF12, wa1Var20);
                    o7l o7lVarN3 = jq6.n(1.7777778f, phw.e(l7lVar, 1.0f), false);
                    mok mokVarC3 = rj3.c(jy9.c, false);
                    int iHashCode13 = Long.hashCode(wceVar17.T);
                    q2q q2qVarP13 = wceVar17.p();
                    o7l o7lVarF13 = e78.F(wceVar17, o7lVarN3);
                    wceVar17.J0();
                    if (wceVar17.S) {
                        wceVar17.o(vuhVar6);
                    } else {
                        wceVar17.U0();
                    }
                    h7z.f(wceVar17, mokVarC3, wa1Var17);
                    h7z.f(wceVar17, q2qVarP13, wa1Var18);
                    u.A(iHashCode13, wceVar17, wa1Var19, wceVar17, qa0Var5);
                    h7z.f(wceVar17, o7lVarF13, wa1Var20);
                    zvz.e(6, wceVar17, null, "https://www.invalid.localxxxxxxxxxxxxxxxtrails/10259625/profile_photo?size=larger_wide");
                    wceVar17.w(true);
                    vlf.u.y(new apy("America’s Tribal and Indigenous heritage"), null, null, null, null, null, null, 0, 0, null, wceVar17, 0, 0, 1022);
                    aa4.b("8 trails from Trust for Public Land", wceVar17, 6);
                    jy9 jy9Var2 = jy9.r;
                    apy apyVar3 = new apy("Trust for Public Land");
                    Object objO4 = wceVar17.o0();
                    if (objO4 == pk5Var) {
                        objO4 = new te4((byte) 21);
                        wceVar17.R0(objO4);
                    }
                    jy9Var2.y(apyVar3, null, (Function0) objO4, null, null, false, false, null, null, 0, 0, wceVar17, 432, 4088);
                    wceVar17.w(true);
                } else {
                    wceVar17.w0();
                }
                return Unit.a;
            case 18:
                ek3 ek3Var2 = (ek3) obj;
                rk5 rk5Var17 = (rk5) obj2;
                int iIntValue17 = ((Integer) obj3).intValue();
                ek3Var2.getClass();
                if ((iIntValue17 & 6) == 0) {
                    iIntValue17 |= ((wce) rk5Var17).h(ek3Var2) ? 4 : 2;
                }
                wce wceVar18 = (wce) rk5Var17;
                if (wceVar18.t0(iIntValue17 & 1, (iIntValue17 & 19) != 18)) {
                    ka3 ka3Var2 = jy9.c;
                    o7l o7lVarA3 = ek3Var2.a(l7lVar, ka3Var2);
                    mok mokVarC4 = rj3.c(ka3Var2, false);
                    int iHashCode14 = Long.hashCode(wceVar18.T);
                    q2q q2qVarP14 = wceVar18.p();
                    o7l o7lVarF14 = e78.F(wceVar18, o7lVarA3);
                    jk5.j0.getClass();
                    vuh vuhVar7 = ik5.b;
                    wceVar18.J0();
                    if (wceVar18.S) {
                        wceVar18.o(vuhVar7);
                    } else {
                        wceVar18.U0();
                    }
                    wa1 wa1Var21 = ik5.g;
                    h7z.f(wceVar18, mokVarC4, wa1Var21);
                    wa1 wa1Var22 = ik5.f;
                    h7z.f(wceVar18, q2qVarP14, wa1Var22);
                    Integer numValueOf6 = Integer.valueOf(iHashCode14);
                    wa1 wa1Var23 = ik5.j;
                    h7z.b(wceVar18, numValueOf6, wa1Var23);
                    qa0 qa0Var6 = ik5.k;
                    h7z.e(wceVar18, qa0Var6);
                    wa1 wa1Var24 = ik5.d;
                    h7z.f(wceVar18, o7lVarF14, wa1Var24);
                    y94 y94Var = y94.a;
                    y94Var.c("Preview", wceVar18, 54);
                    wceVar18.w(true);
                    o7l o7lVarA4 = ek3Var2.a(l7lVar, jy9.e);
                    mok mokVarC5 = rj3.c(ka3Var2, false);
                    int iHashCode15 = Long.hashCode(wceVar18.T);
                    q2q q2qVarP15 = wceVar18.p();
                    o7l o7lVarF15 = e78.F(wceVar18, o7lVarA4);
                    wceVar18.J0();
                    if (wceVar18.S) {
                        wceVar18.o(vuhVar7);
                    } else {
                        wceVar18.U0();
                    }
                    h7z.f(wceVar18, mokVarC5, wa1Var21);
                    h7z.f(wceVar18, q2qVarP15, wa1Var22);
                    u.A(iHashCode15, wceVar18, wa1Var23, wceVar18, qa0Var6);
                    h7z.f(wceVar18, o7lVarF15, wa1Var24);
                    y94Var.c("Peak", wceVar18, 54);
                    wceVar18.w(true);
                    o7l o7lVarA5 = ek3Var2.a(l7lVar, jy9.i);
                    mok mokVarC6 = rj3.c(ka3Var2, false);
                    int iHashCode16 = Long.hashCode(wceVar18.T);
                    q2q q2qVarP16 = wceVar18.p();
                    o7l o7lVarF16 = e78.F(wceVar18, o7lVarA5);
                    wceVar18.J0();
                    if (wceVar18.S) {
                        wceVar18.o(vuhVar7);
                    } else {
                        wceVar18.U0();
                    }
                    h7z.f(wceVar18, mokVarC6, wa1Var21);
                    h7z.f(wceVar18, q2qVarP16, wa1Var22);
                    u.A(iHashCode16, wceVar18, wa1Var23, wceVar18, qa0Var6);
                    h7z.f(wceVar18, o7lVarF16, wa1Var24);
                    jy9 jy9Var3 = jy9.r;
                    apy apyVar4 = new apy("Play");
                    Object objO5 = wceVar18.o0();
                    if (objO5 == pk5Var) {
                        objO5 = new te4((byte) 20);
                        wceVar18.R0(objO5);
                    }
                    Function0 function0 = (Function0) objO5;
                    mx8 mx8Var7 = mx8.a;
                    jy9Var3.A(apyVar4, null, function0, null, null, false, null, ex8.q, 0, 0, wceVar18, 432, 3832);
                    wceVar18.w(true);
                } else {
                    wceVar18.w0();
                }
                return Unit.a;
            case 19:
                return a(obj, obj2, obj3);
            case 20:
                return b(obj, obj2, obj3);
            case 21:
                return c(obj, obj2, obj3);
            case 22:
                ek3 ek3Var3 = (ek3) obj;
                rk5 rk5Var18 = (rk5) obj2;
                int iIntValue18 = ((Integer) obj3).intValue();
                ek3Var3.getClass();
                if ((iIntValue18 & 6) == 0) {
                    iIntValue18 |= ((wce) rk5Var18).h(ek3Var3) ? 4 : 2;
                }
                wce wceVar19 = (wce) rk5Var18;
                if (wceVar19.t0(iIntValue18 & 1, (iIntValue18 & 19) != 18)) {
                    vlf vlfVar4 = vlf.j;
                    mx8 mx8Var8 = mx8.a;
                    fx8 fx8Var2 = fx8.i;
                    o7l o7lVarA6 = ek3Var3.a(l7lVar, jy9.e);
                    zfx.b.getClass();
                    o7l o7lVarF17 = ut3.F0(o7lVarA6, y29.E);
                    Object objO6 = wceVar19.o0();
                    if (objO6 == pk5Var) {
                        objO6 = new te4((byte) 24);
                        wceVar19.R0(objO6);
                    }
                    vlfVar4.G(fx8Var2, "Save", null, o7lVarF17, false, null, null, null, (Function0) objO6, wceVar19, 100663728, 240);
                } else {
                    wceVar19.w0();
                }
                return Unit.a;
            case 23:
                rk5 rk5Var19 = (rk5) obj2;
                int iIntValue19 = ((Integer) obj3).intValue();
                ((exh) obj).getClass();
                wce wceVar20 = (wce) rk5Var19;
                if (wceVar20.t0(iIntValue19 & 1, (iIntValue19 & 17) != 16)) {
                    oy2.g(wceVar20, 0);
                } else {
                    wceVar20.w0();
                }
                return Unit.a;
            case 24:
                return e(obj, obj2, obj3);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return f(obj, obj2, obj3);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return g(obj, obj2, obj3);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return h(obj, obj2, obj3);
            default:
                rk5 rk5Var20 = (rk5) obj2;
                int iIntValue20 = ((Integer) obj3).intValue();
                ((exh) obj).getClass();
                wce wceVar21 = (wce) rk5Var20;
                if (wceVar21.t0(iIntValue20 & 1, (iIntValue20 & 17) != 16)) {
                    vlf vlfVar5 = vlf.u;
                    vlfVar5.y(new bpy(R.string.report_conditions_title), null, null, null, riy.Size300, null, null, 0, 0, Boolean.TRUE, wceVar21, 805330944, 0, 494);
                    e78.d(wceVar21, phw.n(l7lVar, y29.A));
                    bpy bpyVar = new bpy(R.string.report_conditions_subtitle);
                    tiy tiyVar = tiy.Size200;
                    mx8 mx8Var9 = zfx.a;
                    vlfVar5.C(bpyVar, tiyVar, null, null, null, o29.d, 0, 0, null, wceVar21, 48, 0, 988);
                } else {
                    wceVar21.w0();
                }
                return Unit.a;
        }
    }
}
