package com.appsflyer;

import com.appsflyer.internal.AFh1ySDK;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ AFh1ySDK[] c;

    public /* synthetic */ a(AFh1ySDK[] aFh1ySDKArr, byte b) {
        this.b = b;
        this.c = aFh1ySDKArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        AFh1ySDK[] aFh1ySDKArr = this.c;
        switch (b) {
            case 0:
                AFLogger.getMediationNetwork(aFh1ySDKArr);
                break;
            default:
                AFLogger.getCurrencyIso4217Code(aFh1ySDKArr);
                break;
        }
    }
}
