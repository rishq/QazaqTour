package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ngp implements y3e {
    public final /* synthetic */ byte b;
    public final /* synthetic */ long c;
    public final /* synthetic */ qkp d;

    public /* synthetic */ ngp(qkp qkpVar, long j) {
        this.b = (byte) 0;
        this.d = qkpVar;
        this.c = j;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.b;
        l7l l7lVar = l7l.b;
        qkp qkpVar = this.d;
        long j = this.c;
        exh exhVar = (exh) obj;
        rk5 rk5Var = (rk5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        switch (b) {
            case 0:
                exhVar.getClass();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                    tsi.k((mkp) qkpVar, a930.o(yg8.n(l7lVar, j, bb20.k)), wceVar, 0);
                } else {
                    wceVar.w0();
                }
                break;
            case 1:
                exhVar.getClass();
                wce wceVar2 = (wce) rk5Var;
                if (wceVar2.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                    waj.m((hkp) qkpVar, yg8.n(l7lVar, j, bb20.k), wceVar2, 0);
                } else {
                    wceVar2.w0();
                }
                break;
            default:
                exhVar.getClass();
                wce wceVar3 = (wce) rk5Var;
                if (wceVar3.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                    l3j.o((ikp) qkpVar, yg8.n(l7lVar, j, bb20.k), wceVar3, 0);
                } else {
                    wceVar3.w0();
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ ngp(long j, qkp qkpVar, byte b) {
        this.b = b;
        this.c = j;
        this.d = qkpVar;
    }
}
