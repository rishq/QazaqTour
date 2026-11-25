package com.alltrails.alltrails.apiclient;

import android.os.Build;
import defpackage.far;
import defpackage.kbt;
import defpackage.m6t;
import defpackage.mvg;
import defpackage.nvg;
import defpackage.w1s;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000bR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\f8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0010\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/alltrails/alltrails/apiclient/DeviceInformationServiceRequestInterceptor;", "Lnvg;", "Lfar;", "proceedHandlingIOException", "<init>", "(Lfar;)V", "Lmvg;", "chain", "Lkbt;", "intercept", "(Lmvg;)Lkbt;", "Lfar;", "", "device", "Ljava/lang/String;", "manufacturer", "model", "Companion", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class DeviceInformationServiceRequestInterceptor implements nvg {
    private static final String X_AT_DEVICE = "X-AT-DEVICE";
    private static final String X_AT_MANUFACTURER = "X-AT-MANUFACTURER";
    private static final String X_AT_MODEL = "X-AT-MODEL";
    private final String device;
    private final String manufacturer;
    private final String model;
    private final far proceedHandlingIOException;
    public static final int $stable = 8;

    public DeviceInformationServiceRequestInterceptor(far farVar) {
        farVar.getClass();
        this.proceedHandlingIOException = farVar;
        String str = Build.DEVICE;
        str.getClass();
        this.device = str;
        String str2 = Build.MANUFACTURER;
        str2.getClass();
        this.manufacturer = str2;
        String str3 = Build.MODEL;
        str3.getClass();
        this.model = str3;
    }

    @Override // defpackage.nvg
    public kbt intercept(mvg chain) {
        chain.getClass();
        m6t m6tVarB = ((w1s) chain).e.b();
        m6tVarB.a(X_AT_DEVICE, this.device);
        m6tVarB.a(X_AT_MANUFACTURER, this.manufacturer);
        m6tVarB.a(X_AT_MODEL, this.model);
        return far.a(this.proceedHandlingIOException, chain, m6tVarB.b());
    }
}
