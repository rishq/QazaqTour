package defpackage;

import android.telephony.TelephonyCallback;
import android.telephony.TelephonyDisplayInfo;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class m0n extends TelephonyCallback implements TelephonyCallback.DisplayInfoListener {
    public final /* synthetic */ byte a;
    public final Object b;

    public /* synthetic */ m0n(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public final void onDisplayInfoChanged(TelephonyDisplayInfo telephonyDisplayInfo) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                int overrideNetworkType = telephonyDisplayInfo.getOverrideNetworkType();
                ((o0n) obj).g(overrideNetworkType == 3 || overrideNetworkType == 4 || overrideNetworkType == 5 ? 10 : 5);
                break;
            default:
                int overrideNetworkType2 = telephonyDisplayInfo.getOverrideNetworkType();
                uc50.u(true != (overrideNetworkType2 == 3 || overrideNetworkType2 == 4 || overrideNetworkType2 == 5) ? 5 : 10, (uc50) obj);
                break;
        }
    }
}
