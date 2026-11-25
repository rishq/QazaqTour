package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class xj7 implements a4e {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ xj7(m1i m1iVar, int i, y3e y3eVar) {
        this.d = m1iVar;
        this.c = i;
        this.e = y3eVar;
    }

    @Override // defpackage.a4e
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.b;
        Object obj5 = this.e;
        Object obj6 = this.d;
        switch (b) {
            case 0:
                xfx xfxVar = (xfx) obj6;
                riy riyVar = (riy) obj5;
                String str = (String) obj2;
                rk5 rk5Var = (rk5) obj3;
                int iIntValue = ((Integer) obj4).intValue();
                ((ic1) obj).getClass();
                str.getClass();
                if ((iIntValue & 48) == 0) {
                    iIntValue |= ((wce) rk5Var).h(str) ? 32 : 16;
                }
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 145) != 144)) {
                    vlf.u.y(new apy(str), null, null, xfxVar, riyVar, null, null, this.c, 0, null, wceVar, 0, 0, 870);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                m1i m1iVar = (m1i) obj6;
                y3e y3eVar = (y3e) obj5;
                ((Integer) obj2).intValue();
                rk5 rk5Var2 = (rk5) obj3;
                int iIntValue2 = ((Integer) obj4).intValue();
                ((exh) obj).getClass();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(1 & iIntValue2, (iIntValue2 & 129) != 128)) {
                    Object objB = m1iVar.b(this.c);
                    t9v t9vVar = objB instanceof t9v ? (t9v) objB : null;
                    if (t9vVar == null) {
                        wceVar2.F0(-1847246261);
                    } else {
                        wceVar2.F0(-1847246260);
                        y3eVar.invoke(t9vVar, wceVar2, 0);
                    }
                    wceVar2.w(false);
                } else {
                    wceVar2.w0();
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ xj7(xfx xfxVar, riy riyVar, int i) {
        this.d = xfxVar;
        this.e = riyVar;
        this.c = i;
    }
}
