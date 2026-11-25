package defpackage;

import com.qazaqtour.qazaqtour.ui.passport.StampBookActivity;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class i0x implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ StampBookActivity c;

    public /* synthetic */ i0x(StampBookActivity stampBookActivity, byte b) {
        this.b = b;
        this.c = stampBookActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        StampBookActivity stampBookActivity = this.c;
        switch (b) {
            case 0:
                return stampBookActivity.getViewModelStore();
            default:
                return stampBookActivity.getDefaultViewModelCreationExtras();
        }
    }
}
