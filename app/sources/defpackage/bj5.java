package defpackage;

import com.alltrails.denali.compose.dialog.ComposeHostBottomSheetDialogFragment;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class bj5 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ComposeHostBottomSheetDialogFragment c;

    public /* synthetic */ bj5(ComposeHostBottomSheetDialogFragment composeHostBottomSheetDialogFragment, byte b) {
        this.b = b;
        this.c = composeHostBottomSheetDialogFragment;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        ComposeHostBottomSheetDialogFragment composeHostBottomSheetDialogFragment = this.c;
        byte b2 = 1;
        rk5 rk5Var = (rk5) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (b) {
            case 0:
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    gh5 gh5VarK = szr.K(-541406644, wceVar, new bj5(composeHostBottomSheetDialogFragment, b2));
                    wceVar.F0(469434744);
                    jq6.c(false, null, 0.0f, szr.K(-1444475481, wceVar, new ux(gh5VarK, (byte) 3)), new xi50(new WeakReference(composeHostBottomSheetDialogFragment), (byte) 12), wceVar, 24576);
                    wceVar.w(false);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                wce wceVar2 = (wce) rk5Var;
                if (wceVar2.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    composeHostBottomSheetDialogFragment.c0(wceVar2, 0);
                } else {
                    wceVar2.w0();
                }
                break;
        }
        return Unit.a;
    }
}
