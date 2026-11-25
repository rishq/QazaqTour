package defpackage;

import com.braze.BrazeUser;
import com.braze.events.IValueCallback;
import com.braze.ui.inappmessage.jsinterface.InAppMessageUserJavascriptInterface;
import com.mapbox.common.location.GoogleDeviceLocationProvider;
import com.mapbox.common.module.cronet.LazyEngine;
import com.mapbox.common.movement.GoogleActivityRecognition;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class h1f implements l7o, IValueCallback, b5o {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Function1 c;

    public /* synthetic */ h1f(Function1 function1, byte b) {
        this.b = b;
        this.c = function1;
    }

    @Override // defpackage.l7o
    public void onSuccess(Object obj) {
        byte b = this.b;
        Function1 function1 = this.c;
        switch (b) {
            case 0:
                GoogleActivityRecognition.Companion.withLogs$lambda$6(function1, obj);
                break;
            case 1:
                GoogleDeviceLocationProvider.removeLocationUpdates$lambda$9(function1, obj);
                break;
            case 2:
                GoogleDeviceLocationProvider.doStop$lambda$2(function1, obj);
                break;
            case 3:
                GoogleDeviceLocationProvider.requestLocationUpdates$lambda$7(function1, obj);
                break;
            case 4:
                InAppMessageUserJavascriptInterface.Companion.m83runOnUser$lambda0(function1, (BrazeUser) obj);
                break;
            default:
                LazyEngine.tryInstallFromGooglePlay$lambda$1(function1, obj);
                break;
        }
    }

    @Override // defpackage.b5o
    public void p(Exception exc) {
        exc.getClass();
        this.c.invoke(exc);
    }
}
