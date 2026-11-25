package defpackage;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.alltrails.infra.ui.compose.fragment.ComposeFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class aj5 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ComposeFragment c;

    public /* synthetic */ aj5(ComposeFragment composeFragment, byte b) {
        this.b = b;
        this.c = composeFragment;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        ComposeFragment composeFragment = this.c;
        byte b2 = 1;
        rk5 rk5Var = (rk5) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (b) {
            case 0:
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    k8 k8VarZ = sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b));
                    nn3.Companion.getClass();
                    nn3 nn3VarA = mn3.a();
                    nn3 nn3Var = nn3.Prod;
                    b39.a(k8VarZ, false, new phy(!(nn3VarA == nn3Var), !(mn3.a() == nn3Var)), szr.K(151297321, wceVar, new aj5(composeFragment, b2)), wceVar, 3072, 2);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                wce wceVar2 = (wce) rk5Var;
                if (wceVar2.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    composeFragment.Content(wceVar2, 0);
                } else {
                    wceVar2.w0();
                }
                break;
        }
        return Unit.a;
    }
}
