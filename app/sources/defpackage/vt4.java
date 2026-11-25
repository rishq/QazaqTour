package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class vt4 implements y3e {
    public final /* synthetic */ byte b;
    public final /* synthetic */ float c;
    public final /* synthetic */ Object d;

    public /* synthetic */ vt4(x1a x1aVar, float f) {
        this.b = (byte) 1;
        this.d = x1aVar;
        this.c = f;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.b;
        Object obj4 = this.d;
        float f = this.c;
        switch (b) {
            case 0:
                w5x w5xVar = (w5x) obj4;
                rk5 rk5Var = (rk5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((od1) obj).getClass();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                    c5q.b(f, ((fp9) w5xVar.getValue()).b, null, wceVar, 0);
                } else {
                    wceVar.w0();
                }
                return Unit.a;
            case 1:
                x1a x1aVar = (x1a) obj4;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                rk5 rk5Var2 = (rk5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= ((wce) rk5Var2).i(zBooleanValue) ? 4 : 2;
                }
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                    l7l l7lVar = l7l.b;
                    if (zBooleanValue) {
                        wceVar2.F0(151983256);
                        hj30.d(x1aVar, phw.i(phw.c(l7lVar, 1.0f), 40.0f, 0.0f, 2), wceVar2, 48);
                        wceVar2.w(false);
                    } else {
                        wceVar2.F0(152254444);
                        hj30.A(f, x1aVar, phw.i(phw.c(l7lVar, 1.0f), 40.0f, 0.0f, 2), wceVar2, 384);
                        wceVar2.w(false);
                    }
                } else {
                    wceVar2.w0();
                }
                return Unit.a;
            default:
                hqw hqwVar = (hqw) obj4;
                ook ookVar = (ook) obj;
                znk znkVar = (znk) obj2;
                ookVar.getClass();
                znkVar.getClass();
                jdq jdqVarS = znkVar.S(((b96) obj3).a);
                int i = jdqVarS.b;
                int iG = hqwVar.g();
                int iB = gmk.b(f - (i / 2.0f));
                int i2 = iG - i;
                if (i2 < 0) {
                    i2 = 0;
                }
                return ook.w0(ookVar, hqwVar.g(), jdqVarS.c, new ir(jdqVarS, ixr.d(iB, 0, i2), (byte) 8));
        }
    }

    public /* synthetic */ vt4(byte b, float f, w5x w5xVar) {
        this.b = b;
        this.c = f;
        this.d = w5xVar;
    }
}
