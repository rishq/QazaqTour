package defpackage;

import androidx.compose.foundation.b;
import ch.qos.logback.core.net.SyslogConstants;
import com.alltrails.alltrails.R;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class ew00 {
    public static final float a;

    static {
        mx8 mx8Var = zfx.a;
        zfx.b.getClass();
        a = y29.G;
    }

    /* JADX WARN: Multi-variable type inference failed */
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
    public static final void a(bpy bpyVar, bpy bpyVar2, boolean z, Function0 function0, o7l o7lVar, cpy cpyVar, gh5 gh5Var, rk5 rk5Var, int i) {
        gh5 gh5Var2;
        o7l o7lVar2;
        wce wceVar;
        l7l l7lVar;
        boolean z2;
        float f;
        o7l o7lVarH0;
        int i2;
        l7l l7lVar2;
        boolean z3;
        wce wceVar2;
        wce wceVar3;
        vlf vlfVar = vlf.u;
        function0.getClass();
        wce wceVar4 = (wce) rk5Var;
        wceVar4.H0(807182828);
        int i3 = i | (wceVar4.h(bpyVar) ? 4 : 2) | (wceVar4.h(bpyVar2) ? 32 : 16) | (wceVar4.i(z) ? 256 : 128) | (wceVar4.j(function0) ? 2048 : 1024) | 24576 | (wceVar4.h(cpyVar) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM);
        if (wceVar4.t0(i3 & 1, (599187 & i3) != 599186)) {
            owt owtVarB = pwt.b(z ? y29.n : y29.m);
            l7l l7lVar3 = l7l.b;
            o7l o7lVarX = isg.X(phw.e(l7lVar3, 1.0f), 2.0f, owtVarB, false, 24);
            mx8 mx8Var = zfx.a;
            o7l o7lVarM = uq50.m(yg8.n(o7lVarX, py8.d.d(wceVar4), owtVarB), 1.0f, gz8.d.d(wceVar4), owtVarB);
            if (z) {
                wceVar4.F0(-737350884);
                wceVar4.w(false);
                zfx.b.getClass();
                o7lVarH0 = ut3.H0(l7lVar3, 0.0f, y29.H, 1);
                f = 0.0f;
                l7lVar = l7lVar3;
                z2 = true;
                i2 = 0;
            } else {
                wceVar4.F0(-737242105);
                Object objO0 = wceVar4.o0();
                Object objD = objO0;
                if (objO0 == qk5.a) {
                    objD = u.d(wceVar4);
                }
                l7lVar = l7lVar3;
                z2 = true;
                f = 0.0f;
                o7l o7lVarB = b.b(l7lVar, (lgl) objD, null, false, uq50.d0(wceVar4, R.string.trip_assistant_step_card_expand_click_label), new put(0), function0, 4);
                zfx.b.getClass();
                o7lVarH0 = ut3.H0(o7lVarB, 0.0f, y29.E, 1);
                i2 = 0;
                wceVar4.w(false);
            }
            o7l o7lVarD = o7lVarM.d(o7lVarH0);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar4, i2);
            int iHashCode = Long.hashCode(wceVar4.T);
            q2q q2qVarP = wceVar4.p();
            o7l o7lVarF = e78.F(wceVar4, o7lVarD);
            jk5.j0.getClass();
            Function0 function1 = ik5.b;
            wceVar4.J0();
            if (wceVar4.S) {
                wceVar4.o(function1);
            } else {
                wceVar4.U0();
            }
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar4, x05VarA, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar4, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar4, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar4, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar4, o7lVarF, wa1Var4);
            float f2 = a;
            if (z) {
                wceVar4.F0(317340811);
                l7lVar2 = l7lVar;
                vlfVar.y(bpyVar, ut3.H0(l7lVar, f2, f, 2), null, l29.d, riy.Size300, null, null, 0, 0, null, wceVar4, (i3 & 14) | 24624, 0, 996);
                wceVar4.w(i2);
                wceVar3 = wceVar4;
            } else {
                l7l l7lVar4 = l7lVar;
                boolean z4 = i2;
                wceVar4.F0(317637729);
                o7l o7lVarH1 = ut3.H0(phw.e(l7lVar4, 1.0f), f2, f, 2);
                idu iduVarA = hdu.a(new j42(y29.E, z2, new b31((byte) 25)), jy9.m, wceVar4, 48);
                int iHashCode2 = Long.hashCode(wceVar4.T);
                q2q q2qVarP2 = wceVar4.p();
                o7l o7lVarF2 = e78.F(wceVar4, o7lVarH1);
                wceVar4.J0();
                if (wceVar4.S) {
                    wceVar4.o(function1);
                } else {
                    wceVar4.U0();
                }
                h7z.f(wceVar4, iduVarA, wa1Var);
                h7z.f(wceVar4, q2qVarP2, wa1Var2);
                u.A(iHashCode2, wceVar4, wa1Var3, wceVar4, qa0Var);
                h7z.f(wceVar4, o7lVarF2, wa1Var4);
                viy viyVar = viy.Size100;
                ufx ufxVar = o29.d;
                l7lVar2 = l7lVar4;
                vlfVar.J(bpyVar2, null, null, ufxVar, viyVar, 0, 0, null, null, null, wceVar4, ((i3 >> 3) & 14) | 24576, 998);
                if (cpyVar == null) {
                    wceVar4.F0(1709008664);
                    wceVar4.w(z4);
                    z3 = z4 ? 1 : 0;
                    wceVar2 = wceVar4;
                } else {
                    wceVar4.F0(1709008665);
                    uiy uiyVar = uiy.Size100;
                    o7l uvhVar = new uvh(1.0f, z2);
                    uhy uhyVar = new uhy(6);
                    z3 = z4 ? 1 : 0;
                    vlfVar.I(cpyVar, uvhVar, uhyVar, ufxVar, uiyVar, 2, 1, null, null, null, wceVar4, 1794048, 0, 896);
                    wce wceVar5 = wceVar4;
                    Unit unit = Unit.a;
                    wceVar5.w(z3);
                    wceVar2 = wceVar5;
                }
                wceVar2.w(z2);
                wceVar2.w(z3);
                wceVar3 = wceVar2;
            }
            gh5Var2 = gh5Var;
            j740.b(y05.a, z, null, null, null, null, szr.K(1008190814, wceVar3, new l9(gh5Var2, (byte) 11)), wceVar3, 1572870 | ((i3 >> 3) & SyslogConstants.LOG_ALERT), 30);
            wceVar3.w(z2);
            o7lVar2 = l7lVar2;
            wceVar = wceVar3;
        } else {
            gh5Var2 = gh5Var;
            wceVar4.w0();
            o7lVar2 = o7lVar;
            wceVar = wceVar4;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new hg2((Object) bpyVar, (Object) bpyVar2, z, function0, (Object) o7lVar2, (Object) cpyVar, (Object) gh5Var2, i, (byte) 12);
        }
    }
}
