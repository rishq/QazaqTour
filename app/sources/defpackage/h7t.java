package defpackage;

import co.datadome.sdk.DataDomeSDKListener;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class h7t extends DataDomeSDKListener {
    @Override // co.datadome.sdk.DataDomeSDKListener
    public final void onCaptchaCancelled() {
        y.a("NetworkModule", "DataDome onCaptchaCancelled");
        super.onCaptchaCancelled();
    }

    @Override // co.datadome.sdk.DataDomeSDKListener
    public final void onCaptchaDismissed() {
        y.a("NetworkModule", "DataDome onCaptchaDismissed");
        super.onCaptchaDismissed();
    }

    @Override // co.datadome.sdk.DataDomeSDKListener
    public final void onCaptchaLoaded() {
        y.a("NetworkModule", "DataDome onCaptchaLoaded");
        super.onCaptchaLoaded();
    }

    @Override // co.datadome.sdk.DataDomeSDKListener
    public final void onCaptchaSuccess() {
        y.a("NetworkModule", "DataDome onCaptchaSuccess");
        super.onCaptchaSuccess();
    }

    @Override // co.datadome.sdk.DataDomeSDKListener
    public final void onDataDomeResponse(int i, String str) {
        if (i == 403) {
            d6e.C("DataDome onDataDomeResponse: ", str, "NetworkModule");
        }
        super.onDataDomeResponse(i, str);
    }

    @Override // co.datadome.sdk.DataDomeSDKListener
    public final void onError(int i, String str) {
        y.a("NetworkModule", "DataDome onError, errno: " + i + ", error: " + str);
    }

    @Override // co.datadome.sdk.DataDomeSDKListener
    public final void onHangOnRequest(int i) {
        y.a("NetworkModule", "DataDome onHangOnRequest, code: " + i);
        super.onHangOnRequest(i);
    }
}
