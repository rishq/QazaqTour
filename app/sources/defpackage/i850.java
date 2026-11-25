package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.internal.measurement.zzdw;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class i850 extends gq30 implements h750 {
    public i850(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService", (byte) 3);
    }

    @Override // defpackage.h750
    public final void beginAdUnitExposure(String str, long j) {
        Parcel parcelG0 = g0();
        parcelG0.writeString(str);
        parcelG0.writeLong(j);
        U2(23, parcelG0);
    }

    @Override // defpackage.h750
    public final void clearConditionalUserProperty(String str, String str2, Bundle bundle) {
        Parcel parcelG0 = g0();
        parcelG0.writeString(str);
        parcelG0.writeString(str2);
        yn40.c(parcelG0, bundle);
        U2(9, parcelG0);
    }

    @Override // defpackage.h750
    public final void endAdUnitExposure(String str, long j) {
        Parcel parcelG0 = g0();
        parcelG0.writeString(str);
        parcelG0.writeLong(j);
        U2(24, parcelG0);
    }

    @Override // defpackage.h750
    public final void generateEventId(q950 q950Var) {
        Parcel parcelG0 = g0();
        yn40.b(parcelG0, q950Var);
        U2(22, parcelG0);
    }

    @Override // defpackage.h750
    public final void getAppInstanceId(q950 q950Var) {
        Parcel parcelG0 = g0();
        yn40.b(parcelG0, q950Var);
        U2(20, parcelG0);
    }

    @Override // defpackage.h750
    public final void getCachedAppInstanceId(q950 q950Var) {
        Parcel parcelG0 = g0();
        yn40.b(parcelG0, q950Var);
        U2(19, parcelG0);
    }

    @Override // defpackage.h750
    public final void getConditionalUserProperties(String str, String str2, q950 q950Var) {
        Parcel parcelG0 = g0();
        parcelG0.writeString(str);
        parcelG0.writeString(str2);
        yn40.b(parcelG0, q950Var);
        U2(10, parcelG0);
    }

    @Override // defpackage.h750
    public final void getCurrentScreenClass(q950 q950Var) {
        Parcel parcelG0 = g0();
        yn40.b(parcelG0, q950Var);
        U2(17, parcelG0);
    }

    @Override // defpackage.h750
    public final void getCurrentScreenName(q950 q950Var) {
        Parcel parcelG0 = g0();
        yn40.b(parcelG0, q950Var);
        U2(16, parcelG0);
    }

    @Override // defpackage.h750
    public final void getGmpAppId(q950 q950Var) {
        Parcel parcelG0 = g0();
        yn40.b(parcelG0, q950Var);
        U2(21, parcelG0);
    }

    @Override // defpackage.h750
    public final void getMaxUserProperties(String str, q950 q950Var) {
        Parcel parcelG0 = g0();
        parcelG0.writeString(str);
        yn40.b(parcelG0, q950Var);
        U2(6, parcelG0);
    }

    @Override // defpackage.h750
    public final void getUserProperties(String str, String str2, boolean z, q950 q950Var) {
        Parcel parcelG0 = g0();
        parcelG0.writeString(str);
        parcelG0.writeString(str2);
        ClassLoader classLoader = yn40.a;
        parcelG0.writeInt(z ? 1 : 0);
        yn40.b(parcelG0, q950Var);
        U2(5, parcelG0);
    }

    @Override // defpackage.h750
    public final void initialize(h7g h7gVar, zzdw zzdwVar, long j) {
        Parcel parcelG0 = g0();
        yn40.b(parcelG0, h7gVar);
        yn40.c(parcelG0, zzdwVar);
        parcelG0.writeLong(j);
        U2(1, parcelG0);
    }

    @Override // defpackage.h750
    public final void logEvent(String str, String str2, Bundle bundle, boolean z, boolean z2, long j) {
        Parcel parcelG0 = g0();
        parcelG0.writeString(str);
        parcelG0.writeString(str2);
        yn40.c(parcelG0, bundle);
        parcelG0.writeInt(z ? 1 : 0);
        parcelG0.writeInt(1);
        parcelG0.writeLong(j);
        U2(2, parcelG0);
    }

    @Override // defpackage.h750
    public final void logHealthData(int i, String str, h7g h7gVar, h7g h7gVar2, h7g h7gVar3) {
        Parcel parcelG0 = g0();
        parcelG0.writeInt(5);
        parcelG0.writeString(str);
        yn40.b(parcelG0, h7gVar);
        yn40.b(parcelG0, h7gVar2);
        yn40.b(parcelG0, h7gVar3);
        U2(33, parcelG0);
    }

    @Override // defpackage.h750
    public final void onActivityCreated(h7g h7gVar, Bundle bundle, long j) {
        Parcel parcelG0 = g0();
        yn40.b(parcelG0, h7gVar);
        yn40.c(parcelG0, bundle);
        parcelG0.writeLong(j);
        U2(27, parcelG0);
    }

    @Override // defpackage.h750
    public final void onActivityDestroyed(h7g h7gVar, long j) {
        Parcel parcelG0 = g0();
        yn40.b(parcelG0, h7gVar);
        parcelG0.writeLong(j);
        U2(28, parcelG0);
    }

    @Override // defpackage.h750
    public final void onActivityPaused(h7g h7gVar, long j) {
        Parcel parcelG0 = g0();
        yn40.b(parcelG0, h7gVar);
        parcelG0.writeLong(j);
        U2(29, parcelG0);
    }

    @Override // defpackage.h750
    public final void onActivityResumed(h7g h7gVar, long j) {
        Parcel parcelG0 = g0();
        yn40.b(parcelG0, h7gVar);
        parcelG0.writeLong(j);
        U2(30, parcelG0);
    }

    @Override // defpackage.h750
    public final void onActivitySaveInstanceState(h7g h7gVar, q950 q950Var, long j) {
        Parcel parcelG0 = g0();
        yn40.b(parcelG0, h7gVar);
        yn40.b(parcelG0, q950Var);
        parcelG0.writeLong(j);
        U2(31, parcelG0);
    }

    @Override // defpackage.h750
    public final void onActivityStarted(h7g h7gVar, long j) {
        Parcel parcelG0 = g0();
        yn40.b(parcelG0, h7gVar);
        parcelG0.writeLong(j);
        U2(25, parcelG0);
    }

    @Override // defpackage.h750
    public final void onActivityStopped(h7g h7gVar, long j) {
        Parcel parcelG0 = g0();
        yn40.b(parcelG0, h7gVar);
        parcelG0.writeLong(j);
        U2(26, parcelG0);
    }

    @Override // defpackage.h750
    public final void performAction(Bundle bundle, q950 q950Var, long j) {
        Parcel parcelG0 = g0();
        yn40.c(parcelG0, bundle);
        yn40.b(parcelG0, q950Var);
        parcelG0.writeLong(j);
        U2(32, parcelG0);
    }

    @Override // defpackage.h750
    public final void registerOnMeasurementEventListener(w950 w950Var) {
        Parcel parcelG0 = g0();
        yn40.b(parcelG0, w950Var);
        U2(35, parcelG0);
    }

    @Override // defpackage.h750
    public final void setConditionalUserProperty(Bundle bundle, long j) {
        Parcel parcelG0 = g0();
        yn40.c(parcelG0, bundle);
        parcelG0.writeLong(j);
        U2(8, parcelG0);
    }

    @Override // defpackage.h750
    public final void setConsent(Bundle bundle, long j) {
        Parcel parcelG0 = g0();
        yn40.c(parcelG0, bundle);
        parcelG0.writeLong(j);
        U2(44, parcelG0);
    }

    @Override // defpackage.h750
    public final void setCurrentScreen(h7g h7gVar, String str, String str2, long j) {
        Parcel parcelG0 = g0();
        yn40.b(parcelG0, h7gVar);
        parcelG0.writeString(str);
        parcelG0.writeString(str2);
        parcelG0.writeLong(j);
        U2(15, parcelG0);
    }

    @Override // defpackage.h750
    public final void setDataCollectionEnabled(boolean z) {
        throw null;
    }

    @Override // defpackage.h750
    public final void setUserId(String str, long j) {
        Parcel parcelG0 = g0();
        parcelG0.writeString(str);
        parcelG0.writeLong(j);
        U2(7, parcelG0);
    }

    @Override // defpackage.h750
    public final void setUserProperty(String str, String str2, h7g h7gVar, boolean z, long j) {
        Parcel parcelG0 = g0();
        parcelG0.writeString(str);
        parcelG0.writeString(str2);
        yn40.b(parcelG0, h7gVar);
        parcelG0.writeInt(z ? 1 : 0);
        parcelG0.writeLong(j);
        U2(4, parcelG0);
    }
}
