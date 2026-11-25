package com.appsflyer.internal;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class o implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ AFj1sSDK c;
    public final /* synthetic */ Runnable d;

    public /* synthetic */ o(AFj1sSDK aFj1sSDK, Runnable runnable, byte b) {
        this.b = b;
        this.c = aFj1sSDK;
        this.d = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        Runnable runnable = this.d;
        AFj1sSDK aFj1sSDK = this.c;
        switch (b) {
            case 0:
                aFj1sSDK.areAllFieldsValid(runnable);
                break;
            case 1:
                aFj1sSDK.getMonetizationNetwork(runnable);
                break;
            case 2:
                aFj1sSDK.AFAdRevenueData(runnable);
                break;
            default:
                aFj1sSDK.getRevenue(runnable);
                break;
        }
    }
}
