package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class my9 implements y3e {
    public final /* synthetic */ byte b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ my9(Object obj, long j, Object obj2, byte b) {
        this.b = b;
        this.d = obj;
        this.c = j;
        this.e = obj2;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.b;
        long j = this.c;
        Object obj4 = this.e;
        Object obj5 = this.d;
        switch (b) {
            case 0:
                String str = (String) obj5;
                ioy ioyVar = (ioy) obj4;
                Function2 function2 = (Function2) obj;
                rk5 rk5Var = (rk5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                function2.getClass();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= ((wce) rk5Var).j(function2) ? 4 : 2;
                }
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 19) != 18)) {
                    if (str.length() == 0) {
                        wceVar.F0(1226001942);
                        wmy.b("{ \"key\": \"value\" }", null, 0L, 0L, null, null, 0L, 0L, 0, false, 0, 0, null, ioy.a(ioyVar, this.c, 0L, null, null, 0L, 0L, null, null, 16777214), wceVar, 6, 0, 65534);
                        wceVar.w(false);
                    } else {
                        wceVar.F0(1226222972);
                        wceVar.w(false);
                    }
                    function2.invoke(wceVar, Integer.valueOf(iIntValue & 14));
                } else {
                    wceVar.w0();
                }
                return Unit.a;
            case 1:
                j39 j39Var = (j39) obj5;
                ook ookVar = (ook) obj;
                znk znkVar = (znk) obj2;
                b96 b96Var = (b96) obj3;
                ookVar.getClass();
                znkVar.getClass();
                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(j39Var.x0(Float.intBitsToFloat((int) (j & 4294967295L))))) & 4294967295L) | (((long) Float.floatToRawIntBits(j39Var.x0(Float.intBitsToFloat((int) (j >> 32))))) << 32);
                long jA = ((zh6) obj4).a(jFloatToRawIntBits, (((long) Float.floatToRawIntBits(b96.g(b96Var.a))) & 4294967295L) | (((long) Float.floatToRawIntBits(b96.h(b96Var.a))) << 32));
                jdq jdqVarS = znkVar.S(b96.a(b96Var.a, 0, gmk.b(Float.intBitsToFloat((int) (jA >> 32)) * Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32))), 0, gmk.b(Float.intBitsToFloat((int) (jA & 4294967295L)) * Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L))), 5));
                return ook.w0(ookVar, jdqVarS.b, jdqVarS.c, new c53(jdqVarS, (byte) 10));
            case 2:
                i9f i9fVar = (i9f) obj5;
                Function1 function1 = (Function1) obj4;
                od1 od1Var = (od1) obj;
                rk5 rk5Var2 = (rk5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                od1Var.getClass();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= (iIntValue2 & 8) == 0 ? ((wce) rk5Var2).h(od1Var) : ((wce) rk5Var2).j(od1Var) ? 4 : 2;
                }
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                    j210 j210VarO0 = uq50.o0(1000, 200, null, 4);
                    Object objO0 = wceVar2.o0();
                    if (objO0 == qk5.a) {
                        objO0 = new bxe((byte) 14);
                        wceVar2.R0(objO0);
                    }
                    z0v.p(i9fVar.d, i9fVar.c, this.c, function1, od1Var.b(bpa.o(j210VarO0, (Function1) objO0).a(bpa.f(uq50.o0(1000, 200, null, 4), 2)), bpa.g(null, 3)), wceVar2, 0);
                } else {
                    wceVar2.w0();
                }
                return Unit.a;
            default:
                o7l o7lVar = (o7l) obj5;
                k2j k2jVar = (k2j) obj4;
                rk5 rk5Var3 = (rk5) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((od1) obj).getClass();
                wce wceVar3 = (wce) rk5Var3;
                if (wceVar3.t0(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    o7l o7lVarN = yg8.n(o7lVar, j, bb20.k);
                    mok mokVarC = rj3.c(jy9.c, false);
                    int iHashCode = Long.hashCode(wceVar3.T);
                    q2q q2qVarP = wceVar3.p();
                    o7l o7lVarF = e78.F(wceVar3, o7lVarN);
                    jk5.j0.getClass();
                    vuh vuhVar = ik5.b;
                    wceVar3.J0();
                    if (wceVar3.S) {
                        wceVar3.o(vuhVar);
                    } else {
                        wceVar3.U0();
                    }
                    h7z.f(wceVar3, mokVarC, ik5.g);
                    h7z.f(wceVar3, q2qVarP, ik5.f);
                    h7z.b(wceVar3, Integer.valueOf(iHashCode), ik5.j);
                    h7z.e(wceVar3, ik5.k);
                    h7z.f(wceVar3, o7lVarF, ik5.d);
                    l3j.j(k2jVar, wceVar3, 0);
                    wceVar3.w(true);
                } else {
                    wceVar3.w0();
                }
                return Unit.a;
        }
    }

    public /* synthetic */ my9(Object obj, Object obj2, long j, byte b) {
        this.b = b;
        this.d = obj;
        this.e = obj2;
        this.c = j;
    }
}
