package defpackage;

import com.qazaqtour.qazaqtour.ui.authentication.authbottomsheet.AuthBottomSheetFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ig2 implements Function2 {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ AuthBottomSheetFragment c;

    public /* synthetic */ ig2(AuthBottomSheetFragment authBottomSheetFragment) {
        this.c = authBottomSheetFragment;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        AuthBottomSheetFragment authBottomSheetFragment = this.c;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                authBottomSheetFragment.Content((rk5) obj, p45.i0(1));
                break;
            default:
                Boolean bool = (Boolean) obj;
                bool.getClass();
                Throwable th = (Throwable) obj2;
                th.getClass();
                authBottomSheetFragment.U(bool, jm2.a, th);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ ig2(AuthBottomSheetFragment authBottomSheetFragment, int i) {
        this.c = authBottomSheetFragment;
    }
}
