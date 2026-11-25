package com.appsflyer.internal;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class i implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ AFd1wSDK c;

    public /* synthetic */ i(AFd1wSDK aFd1wSDK, byte b) {
        this.b = b;
        this.c = aFd1wSDK;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        AFd1wSDK aFd1wSDK = this.c;
        switch (b) {
            case 0:
                AFd1wSDK.getMonetizationNetwork(aFd1wSDK);
                break;
            case 1:
                AFd1wSDK.getMediationNetwork(aFd1wSDK);
                break;
            default:
                AFd1wSDK.getRevenue(aFd1wSDK);
                break;
        }
    }
}
