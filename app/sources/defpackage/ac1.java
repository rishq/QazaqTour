package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ac1 extends unh implements y3e {
    public final /* synthetic */ byte h;
    public final /* synthetic */ Object i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ac1(Object obj, byte b) {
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
                jdq jdqVarS = ((znk) obj2).S(((b96) obj3).a);
                return ook.w0((ook) obj, jdqVarS.b, jdqVarS.c, new d81(jdqVarS, (ei6) obj4, (byte) 4));
            default:
                rk5 rk5Var = ((fiw) obj).a;
                rk5 rk5Var2 = (rk5) obj2;
                ((Number) obj3).intValue();
                int iHashCode = Long.hashCode(((wce) rk5Var2).N());
                o7l o7lVarF = e78.F(rk5Var2, (o7l) obj4);
                wce wceVar = (wce) rk5Var;
                wceVar.G0(509942095);
                jk5.j0.getClass();
                h7z.f(wceVar, o7lVarF, ik5.d);
                h7z.f(wceVar, Integer.valueOf(iHashCode), ik5.j);
                wceVar.D();
                return Unit.a;
        }
    }
}
