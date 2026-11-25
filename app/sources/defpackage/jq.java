package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class jq implements y3e {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ks c;

    public /* synthetic */ jq(ks ksVar, byte b) {
        this.b = b;
        this.c = ksVar;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.b;
        ks ksVar = this.c;
        switch (b) {
            case 0:
                rk5 rk5Var = (rk5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((f7w) obj).getClass();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                    s2l.d.o(ksVar, null, wceVar, 384);
                } else {
                    wceVar.w0();
                }
                return Unit.a;
            case 1:
                rk5 rk5Var2 = (rk5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((f7w) obj).getClass();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    s2l.d.o(ksVar, null, wceVar2, 384);
                } else {
                    wceVar2.w0();
                }
                return Unit.a;
            case 2:
                rk5 rk5Var3 = (rk5) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((f7w) obj).getClass();
                wce wceVar3 = (wce) rk5Var3;
                if (wceVar3.t0(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    s2l.d.o(ksVar, null, wceVar3, 384);
                } else {
                    wceVar3.w0();
                }
                return Unit.a;
            case 3:
                rk5 rk5Var4 = (rk5) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                ((f7w) obj).getClass();
                wce wceVar4 = (wce) rk5Var4;
                if (wceVar4.t0(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                    s2l.d.o(ksVar, null, wceVar4, 384);
                } else {
                    wceVar4.w0();
                }
                return Unit.a;
            case 4:
                rk5 rk5Var5 = (rk5) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                ((f7w) obj).getClass();
                wce wceVar5 = (wce) rk5Var5;
                if (wceVar5.t0(iIntValue5 & 1, (iIntValue5 & 17) != 16)) {
                    s2l.d.o(ksVar, null, wceVar5, 384);
                } else {
                    wceVar5.w0();
                }
                return Unit.a;
            case 5:
                ook ookVar = (ook) obj;
                znk znkVar = (znk) obj2;
                ookVar.getClass();
                znkVar.getClass();
                jdq jdqVarS = znkVar.S(((b96) obj3).a);
                int iD = ksVar.j() > 0 ? ixr.d(gmk.b(ksVar.l()), 0, jdqVarS.c) : jdqVarS.c;
                return ook.w0(ookVar, jdqVarS.b, iD, new ir(jdqVarS, iD, (byte) 0));
            default:
                ook ookVar2 = (ook) obj;
                znk znkVar2 = (znk) obj2;
                ookVar2.getClass();
                znkVar2.getClass();
                jdq jdqVarS2 = znkVar2.S(((b96) obj3).a);
                int iMax = Math.max(ksVar.j(), (int) Math.ceil(ksVar.l()));
                int i = jdqVarS2.c;
                if (iMax > i) {
                    iMax = i;
                }
                return ook.w0(ookVar2, jdqVarS2.b, iMax, new ir(jdqVarS2, iMax, (byte) 5));
        }
    }
}
