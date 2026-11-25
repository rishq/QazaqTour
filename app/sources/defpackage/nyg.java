package defpackage;

import com.qazaqtour.qazaqtour.ui.ads.InterstitialAdActivity;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class nyg implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ InterstitialAdActivity c;

    public /* synthetic */ nyg(InterstitialAdActivity interstitialAdActivity, byte b) {
        this.b = b;
        this.c = interstitialAdActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        InterstitialAdActivity interstitialAdActivity = this.c;
        switch (b) {
            case 0:
                return interstitialAdActivity.getViewModelStore();
            default:
                return interstitialAdActivity.getDefaultViewModelCreationExtras();
        }
    }
}
