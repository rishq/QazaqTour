package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class bup implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ l1r c;

    public /* synthetic */ bup(l1r l1rVar, byte b) {
        this.b = b;
        this.c = l1rVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        l7l l7lVar = l7l.b;
        l1r l1rVar = this.c;
        rk5 rk5Var = (rk5) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (b) {
            case 0:
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    cup.a.a(phw.n(l7lVar, l1rVar.m560getIconSizeD9Ej5fM()), wceVar, 48);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                wce wceVar2 = (wce) rk5Var;
                if (wceVar2.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    rjq.a.a(phw.n(l7lVar, l1rVar.m560getIconSizeD9Ej5fM()), wceVar2, 48);
                } else {
                    wceVar2.w0();
                }
                break;
        }
        return Unit.a;
    }
}
