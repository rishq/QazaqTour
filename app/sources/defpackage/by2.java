package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class by2 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ nnl c;

    public /* synthetic */ by2(nnl nnlVar, byte b) {
        this.b = b;
        this.c = nnlVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        nnl nnlVar = this.c;
        rk5 rk5Var = (rk5) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (b) {
            case 0:
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    nnlVar.a(wceVar, 0);
                } else {
                    wceVar.w0();
                }
                break;
            case 1:
                wce wceVar2 = (wce) rk5Var;
                if (wceVar2.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    nnlVar.a(wceVar2, 0);
                } else {
                    wceVar2.w0();
                }
                break;
            case 2:
                wce wceVar3 = (wce) rk5Var;
                if (wceVar3.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    nnlVar.a(wceVar3, 0);
                } else {
                    wceVar3.w0();
                }
                break;
            default:
                wce wceVar4 = (wce) rk5Var;
                if (wceVar4.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    nnlVar.a(wceVar4, 0);
                } else {
                    wceVar4.w0();
                }
                break;
        }
        return Unit.a;
    }
}
