package defpackage;

import com.alltrails.denali.compose.dialog.ComposeHostDialogFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class gj5 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ComposeHostDialogFragment c;

    public /* synthetic */ gj5(ComposeHostDialogFragment composeHostDialogFragment, byte b) {
        this.b = b;
        this.c = composeHostDialogFragment;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        ComposeHostDialogFragment composeHostDialogFragment = this.c;
        byte b2 = 2;
        byte b3 = 1;
        rk5 rk5Var = (rk5) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (b) {
            case 0:
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    b39.a((k8) wceVar.n(b39.b), false, null, szr.K(-431026430, wceVar, new gj5(composeHostDialogFragment, b3)), wceVar, 3072, 6);
                } else {
                    wceVar.w0();
                }
                break;
            case 1:
                wce wceVar2 = (wce) rk5Var;
                if (wceVar2.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    composeHostDialogFragment.c0(szr.K(-1763034384, wceVar2, new gj5(composeHostDialogFragment, b2)), wceVar2);
                } else {
                    wceVar2.w0();
                }
                break;
            default:
                wce wceVar3 = (wce) rk5Var;
                if (wceVar3.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    composeHostDialogFragment.d0(wceVar3, 0);
                } else {
                    wceVar3.w0();
                }
                break;
        }
        return Unit.a;
    }
}
