package com.appsflyer.internal;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class m implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ AFj1pSDK c;

    public /* synthetic */ m(AFj1pSDK aFj1pSDK, byte b) {
        this.b = b;
        this.c = aFj1pSDK;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        AFj1pSDK aFj1pSDK = this.c;
        switch (b) {
            case 0:
                aFj1pSDK.component4();
                break;
            case 1:
                aFj1pSDK.component2();
                break;
            default:
                aFj1pSDK.component1();
                break;
        }
    }
}
