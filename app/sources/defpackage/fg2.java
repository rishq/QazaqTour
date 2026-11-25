package defpackage;

import com.qazaqtour.qazaqtour.ui.authentication.authbottomsheet.AuthBottomSheetFragment;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class fg2 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ AuthBottomSheetFragment c;

    public /* synthetic */ fg2(AuthBottomSheetFragment authBottomSheetFragment, byte b) {
        this.b = b;
        this.c = authBottomSheetFragment;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        Continuation continuation = null;
        AuthBottomSheetFragment authBottomSheetFragment = this.c;
        switch (b) {
            case 0:
                w1f w1fVar = (w1f) obj;
                w1fVar.getClass();
                ln1.f0(vbh.B(authBottomSheetFragment.getLifecycle()), null, null, new yu1((Object) authBottomSheetFragment, (Object) w1fVar, continuation, (byte) 16), 3);
                return Unit.a;
            case 1:
                rm2 rm2Var = (rm2) obj;
                rm2Var.getClass();
                authBottomSheetFragment.V(jm2.a, rm2Var);
                return Unit.a;
            default:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                aa9 aa9Var = authBottomSheetFragment.d;
                if (aa9Var != null) {
                    aa9.a(aa9Var, zBooleanValue);
                    return Unit.a;
                }
                Intrinsics.l("logOfflineNotificationShownUseCase");
                throw null;
        }
    }
}
