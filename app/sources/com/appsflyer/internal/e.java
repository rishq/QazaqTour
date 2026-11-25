package com.appsflyer.internal;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class e implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ e(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                AFb1iSDK.getMediationNetwork((AFb1iSDK) obj);
                break;
            case 1:
                AFa1ySDK.getMediationNetwork((AFd1zSDK) obj);
                break;
            default:
                ((AFd1kSDK) obj).AFAdRevenueData();
                break;
        }
    }
}
