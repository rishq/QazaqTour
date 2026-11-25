package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class hz6 extends unh implements y3e {
    public final /* synthetic */ byte h;
    public final /* synthetic */ Object i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hz6(Object obj, byte b) {
        super(3);
        this.h = b;
        this.i = obj;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.h;
        Object obj4 = this.i;
        switch (b) {
            case 0:
                ((Number) obj3).intValue();
                wce wceVar = (wce) ((rk5) obj2);
                wceVar.F0(955869654);
                u2d u2dVar = (u2d) obj4;
                wceVar.w(false);
                return u2dVar;
            case 1:
                rk5 rk5Var = ((fiw) obj).a;
                rk5 rk5Var2 = (rk5) obj2;
                ((Number) obj3).intValue();
                int iHashCode = Integer.hashCode(al6.q0(rk5Var2));
                o7l o7lVarF = (o7l) obj4;
                if (o7lVarF != l7l.b) {
                    wce wceVar2 = (wce) rk5Var2;
                    o7lVarF = e78.F(wceVar2, new im5(wceVar2.p()).d(o7lVarF));
                }
                wce wceVar3 = (wce) rk5Var;
                wceVar3.G0(509942095);
                jk5.j0.getClass();
                h7z.f(wceVar3, o7lVarF, ik5.d);
                h7z.f(wceVar3, Integer.valueOf(iHashCode), ik5.j);
                wceVar3.w(false);
                return Unit.a;
            default:
                ((Number) obj3).intValue();
                ((o7l) obj).getClass();
                wce wceVar4 = (wce) ((rk5) obj2);
                wceVar4.G0(-1522903081);
                m7w m7wVarR = (m7w) obj4;
                wceVar4.G0(131081225);
                if (m7wVarR == null) {
                    m7wVarR = zfj.R(p7w.e, wceVar4);
                }
                wceVar4.w(false);
                j39 j39Var = (j39) wceVar4.n(lm5.h);
                w7w w7wVar = m7wVarR.a;
                float f = w7wVar.c;
                float fX0 = j39Var.x0(w7wVar.f);
                Float fValueOf = Float.valueOf(fX0);
                Float fValueOf2 = Float.valueOf(f);
                wceVar4.G0(511388516);
                boolean zH = wceVar4.h(fValueOf) | wceVar4.h(fValueOf2);
                Object objO0 = wceVar4.o0();
                pk5 pk5Var = qk5.a;
                if (zH || objO0 == pk5Var) {
                    objO0 = new o7w(fX0, f);
                    wceVar4.R0(objO0);
                }
                wceVar4.w(false);
                o7w o7wVar = (o7w) objO0;
                isg.m(o7wVar, m7wVarR, new mtv((Object) m7wVarR, (Object) o7wVar, (Continuation) null, (byte) 5), wceVar4);
                wceVar4.G0(511388516);
                boolean zH2 = wceVar4.h(o7wVar) | wceVar4.h(m7wVarR);
                Object objO1 = wceVar4.o0();
                if (zH2 || objO1 == pk5Var) {
                    objO1 = new v7w(o7wVar, m7wVarR.b);
                    wceVar4.R0(objO1);
                }
                wceVar4.w(false);
                v7w v7wVar = (v7w) objO1;
                wceVar4.w(false);
                return v7wVar;
        }
    }
}
