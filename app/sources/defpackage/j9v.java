package defpackage;

import ch.qos.logback.core.net.SyslogConstants;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class j9v {
    public static final j9v a = new j9v();
    public static final owt b;

    static {
        mx8 mx8Var = zfx.a;
        zfx.b.getClass();
        b = pwt.b(y29.l);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r15v2 */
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
    public final void a(cpy cpyVar, long j, o7l o7lVar, x8g x8gVar, rk5 rk5Var, int i, int i2) {
        int i3;
        wce wceVar;
        qa0 qa0Var;
        vuh vuhVar;
        wa1 wa1Var;
        wa1 wa1Var2;
        ?? r15;
        vlf vlfVar = vlf.u;
        cpyVar.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(1419413571);
        if ((i & 6) == 0) {
            i3 = (wceVar2.h(cpyVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= wceVar2.g(j) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= wceVar2.h(o7lVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= wceVar2.h(x8gVar) ? 2048 : 1024;
        }
        if ((i2 & 16) != 0) {
            i3 |= 24576;
        } else if ((i & 24576) == 0) {
            i3 |= wceVar2.h(null) ? 16384 : 8192;
        }
        if ((i2 & 32) != 0) {
            i3 |= 196608;
        } else if ((i & 196608) == 0) {
            i3 |= wceVar2.h(null) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((1572864 & i) == 0) {
            i3 |= wceVar2.h(this) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if (wceVar2.t0(i3 & 1, (599187 & i3) != 599186)) {
            o7l o7lVarN = yg8.n(phw.e(o7lVar, 1.0f), j, b);
            zfx.b.getClass();
            o7l o7lVarG0 = ut3.G0(o7lVarN, y29.E, y29.D);
            int i4 = i3 & 14;
            String strC = cpyVar.c(wceVar2, i4);
            wceVar2.F0(1797321773);
            wceVar2.w(false);
            o7l o7lVarB = u2j.B(o7lVarG0, new i9v(strC, null), wceVar2, 0);
            idu iduVarA = hdu.a(al6.b, jy9.l, wceVar2, 0);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF = e78.F(wceVar2, o7lVarB);
            jk5.j0.getClass();
            vuh vuhVar2 = ik5.b;
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar2);
            } else {
                wceVar2.U0();
            }
            wa1 wa1Var3 = ik5.g;
            h7z.f(wceVar2, iduVarA, wa1Var3);
            wa1 wa1Var4 = ik5.f;
            h7z.f(wceVar2, q2qVarP, wa1Var4);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var5 = ik5.j;
            h7z.b(wceVar2, numValueOf, wa1Var5);
            qa0 qa0Var2 = ik5.k;
            h7z.e(wceVar2, qa0Var2);
            wa1 wa1Var6 = ik5.d;
            h7z.f(wceVar2, o7lVarF, wa1Var6);
            l7l l7lVar = l7l.b;
            if (x8gVar == null) {
                wceVar2.F0(-1567829965);
                wceVar2.w(false);
                r15 = 0;
                qa0Var = qa0Var2;
                wa1Var2 = wa1Var6;
                wa1Var = wa1Var3;
                vuhVar = vuhVar2;
            } else {
                wceVar2.F0(-1567829964);
                qa0Var = qa0Var2;
                vuhVar = vuhVar2;
                wa1Var = wa1Var3;
                wa1Var2 = wa1Var6;
                r15 = 0;
                ofj.p.o(x8gVar, null, ut3.J0(l7lVar, 0.0f, 0.0f, y29.C, 0.0f, 11), m8g.Small, null, wceVar2, ((i3 >> 9) & SyslogConstants.LOG_ALERT) | 3072, 16);
                Unit unit = Unit.a;
                wceVar2.w(false);
            }
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar2, r15);
            int iHashCode2 = Long.hashCode(wceVar2.T);
            q2q q2qVarP2 = wceVar2.p();
            o7l o7lVarF2 = e78.F(wceVar2, l7lVar);
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, x05VarA, wa1Var);
            h7z.f(wceVar2, q2qVarP2, wa1Var4);
            u.A(iHashCode2, wceVar2, wa1Var5, wceVar2, qa0Var);
            h7z.f(wceVar2, o7lVarF2, wa1Var2);
            wceVar2.F0(-1237293475);
            wceVar2.w(r15);
            vlfVar.C(cpyVar, tiy.Size100, null, new tbi(r15, qbi.b, r15), null, null, 0, 0, null, wceVar2, i4 | 48, 0, 1012);
            wce wceVar3 = wceVar2;
            wceVar3.w(true);
            wceVar3.w(true);
            wceVar = wceVar3;
        } else {
            wceVar2.w0();
            wceVar = wceVar2;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new h9v(this, cpyVar, j, o7lVar, x8gVar, i, i2);
        }
    }

    public final void b(cpy cpyVar, o7l o7lVar, x8g x8gVar, rk5 rk5Var, int i) {
        cpy cpyVar2;
        x8g x8gVar2;
        j9v j9vVar;
        o7l o7lVar2;
        cpyVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1682226222);
        int i2 = (wceVar.h(cpyVar) ? 4 : 2) | i | 48 | (wceVar.h(x8gVar) ? 256 : 128) | 27648 | (wceVar.h(this) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM);
        if (wceVar.t0(i2 & 1, (74899 & i2) != 74898)) {
            mx8 mx8Var = zfx.a;
            long jD = ry8.d.d(wceVar);
            int i3 = i2 & 14;
            int i4 = i2 << 3;
            l7l l7lVar = l7l.b;
            cpyVar2 = cpyVar;
            a(cpyVar2, jD, l7lVar, x8gVar, wceVar, i3 | 384 | (i4 & 7168) | 221184 | (i4 & 3670016), 0);
            j9vVar = this;
            x8gVar2 = x8gVar;
            o7lVar2 = l7lVar;
        } else {
            cpyVar2 = cpyVar;
            x8gVar2 = x8gVar;
            j9vVar = this;
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new xjr(j9vVar, cpyVar2, o7lVar2, x8gVar2, i);
        }
    }
}
