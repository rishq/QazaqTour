package com.appsflyer.internal;

import android.content.Context;
import android.hardware.SensorEvent;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class f implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ f(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                AFb1iSDK.getMonetizationNetwork((AFb1iSDK) obj2, (AFh1qSDK) obj);
                break;
            case 1:
                ((AFa1ySDK) obj2).getCurrencyIso4217Code((AFh1mSDK) obj);
                break;
            case 2:
                ((AFj1nSDK) obj2).G_((SensorEvent) obj);
                break;
            case 3:
                AFj1rSDK.getRevenue((AFj1rSDK) obj2, (Context) obj);
                break;
            case 4:
                ((AFj1wSDK) obj2).getRevenue((Context) obj);
                break;
            default:
                AFj1ySDK.getMonetizationNetwork((AFj1ySDK) obj2, (Context) obj);
                break;
        }
    }
}
