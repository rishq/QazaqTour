package defpackage;

import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.internal.measurement.zzdw;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class x850 extends no40 implements h750 {
    public static h750 asInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService");
        return iInterfaceQueryLocalInterface instanceof h750 ? (h750) iInterfaceQueryLocalInterface : new i850(iBinder);
    }

    @Override // defpackage.no40
    public final boolean g0(int i, Parcel parcel, Parcel parcel2) {
        boolean z;
        q950 la50Var = null;
        q950 la50Var2 = null;
        q950 la50Var3 = null;
        q950 la50Var4 = null;
        w950 va50Var = null;
        w950 va50Var2 = null;
        w950 va50Var3 = null;
        q950 la50Var5 = null;
        q950 la50Var6 = null;
        q950 la50Var7 = null;
        q950 la50Var8 = null;
        q950 la50Var9 = null;
        q950 la50Var10 = null;
        jc50 yb50Var = null;
        q950 la50Var11 = null;
        q950 la50Var12 = null;
        q950 la50Var13 = null;
        q950 la50Var14 = null;
        q950 la50Var15 = null;
        switch (i) {
            case 1:
                h7g h7gVarN3 = ngn.n3(parcel.readStrongBinder());
                zzdw zzdwVar = (zzdw) yn40.a(parcel, zzdw.CREATOR);
                long j = parcel.readLong();
                yn40.d(parcel);
                initialize(h7gVarN3, zzdwVar, j);
                break;
            case 2:
                String string = parcel.readString();
                String string2 = parcel.readString();
                Bundle bundle = (Bundle) yn40.a(parcel, Bundle.CREATOR);
                boolean z2 = parcel.readInt() != 0;
                boolean z3 = parcel.readInt() != 0;
                long j2 = parcel.readLong();
                yn40.d(parcel);
                logEvent(string, string2, bundle, z2, z3, j2);
                break;
            case 3:
                String string3 = parcel.readString();
                String string4 = parcel.readString();
                Bundle bundle2 = (Bundle) yn40.a(parcel, Bundle.CREATOR);
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    la50Var = iInterfaceQueryLocalInterface instanceof q950 ? (q950) iInterfaceQueryLocalInterface : new la50(strongBinder);
                }
                q950 q950Var = la50Var;
                long j3 = parcel.readLong();
                yn40.d(parcel);
                logEventAndBundle(string3, string4, bundle2, q950Var, j3);
                break;
            case 4:
                String string5 = parcel.readString();
                String string6 = parcel.readString();
                h7g h7gVarN4 = ngn.n3(parcel.readStrongBinder());
                ClassLoader classLoader = yn40.a;
                z = parcel.readInt() != 0;
                long j4 = parcel.readLong();
                yn40.d(parcel);
                setUserProperty(string5, string6, h7gVarN4, z, j4);
                break;
            case 5:
                String string7 = parcel.readString();
                String string8 = parcel.readString();
                ClassLoader classLoader2 = yn40.a;
                z = parcel.readInt() != 0;
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    la50Var15 = iInterfaceQueryLocalInterface2 instanceof q950 ? (q950) iInterfaceQueryLocalInterface2 : new la50(strongBinder2);
                }
                yn40.d(parcel);
                getUserProperties(string7, string8, z, la50Var15);
                break;
            case 6:
                String string9 = parcel.readString();
                IBinder strongBinder3 = parcel.readStrongBinder();
                if (strongBinder3 != null) {
                    IInterface iInterfaceQueryLocalInterface3 = strongBinder3.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    la50Var14 = iInterfaceQueryLocalInterface3 instanceof q950 ? (q950) iInterfaceQueryLocalInterface3 : new la50(strongBinder3);
                }
                yn40.d(parcel);
                getMaxUserProperties(string9, la50Var14);
                break;
            case 7:
                String string10 = parcel.readString();
                long j5 = parcel.readLong();
                yn40.d(parcel);
                setUserId(string10, j5);
                break;
            case 8:
                Bundle bundle3 = (Bundle) yn40.a(parcel, Bundle.CREATOR);
                long j6 = parcel.readLong();
                yn40.d(parcel);
                setConditionalUserProperty(bundle3, j6);
                break;
            case 9:
                String string11 = parcel.readString();
                String string12 = parcel.readString();
                Bundle bundle4 = (Bundle) yn40.a(parcel, Bundle.CREATOR);
                yn40.d(parcel);
                clearConditionalUserProperty(string11, string12, bundle4);
                break;
            case 10:
                String string13 = parcel.readString();
                String string14 = parcel.readString();
                IBinder strongBinder4 = parcel.readStrongBinder();
                if (strongBinder4 != null) {
                    IInterface iInterfaceQueryLocalInterface4 = strongBinder4.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    la50Var13 = iInterfaceQueryLocalInterface4 instanceof q950 ? (q950) iInterfaceQueryLocalInterface4 : new la50(strongBinder4);
                }
                yn40.d(parcel);
                getConditionalUserProperties(string13, string14, la50Var13);
                break;
            case 11:
                ClassLoader classLoader3 = yn40.a;
                z = parcel.readInt() != 0;
                long j7 = parcel.readLong();
                yn40.d(parcel);
                setMeasurementEnabled(z, j7);
                break;
            case 12:
                long j8 = parcel.readLong();
                yn40.d(parcel);
                resetAnalyticsData(j8);
                break;
            case 13:
                long j9 = parcel.readLong();
                yn40.d(parcel);
                setMinimumSessionDuration(j9);
                break;
            case 14:
                long j10 = parcel.readLong();
                yn40.d(parcel);
                setSessionTimeoutDuration(j10);
                break;
            case 15:
                h7g h7gVarN5 = ngn.n3(parcel.readStrongBinder());
                String string15 = parcel.readString();
                String string16 = parcel.readString();
                long j11 = parcel.readLong();
                yn40.d(parcel);
                setCurrentScreen(h7gVarN5, string15, string16, j11);
                break;
            case 16:
                IBinder strongBinder5 = parcel.readStrongBinder();
                if (strongBinder5 != null) {
                    IInterface iInterfaceQueryLocalInterface5 = strongBinder5.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    la50Var12 = iInterfaceQueryLocalInterface5 instanceof q950 ? (q950) iInterfaceQueryLocalInterface5 : new la50(strongBinder5);
                }
                yn40.d(parcel);
                getCurrentScreenName(la50Var12);
                break;
            case 17:
                IBinder strongBinder6 = parcel.readStrongBinder();
                if (strongBinder6 != null) {
                    IInterface iInterfaceQueryLocalInterface6 = strongBinder6.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    la50Var11 = iInterfaceQueryLocalInterface6 instanceof q950 ? (q950) iInterfaceQueryLocalInterface6 : new la50(strongBinder6);
                }
                yn40.d(parcel);
                getCurrentScreenClass(la50Var11);
                break;
            case 18:
                IBinder strongBinder7 = parcel.readStrongBinder();
                if (strongBinder7 != null) {
                    IInterface iInterfaceQueryLocalInterface7 = strongBinder7.queryLocalInterface("com.google.android.gms.measurement.api.internal.IStringProvider");
                    yb50Var = iInterfaceQueryLocalInterface7 instanceof jc50 ? (jc50) iInterfaceQueryLocalInterface7 : new yb50(strongBinder7);
                }
                yn40.d(parcel);
                setInstanceIdProvider(yb50Var);
                break;
            case 19:
                IBinder strongBinder8 = parcel.readStrongBinder();
                if (strongBinder8 != null) {
                    IInterface iInterfaceQueryLocalInterface8 = strongBinder8.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    la50Var10 = iInterfaceQueryLocalInterface8 instanceof q950 ? (q950) iInterfaceQueryLocalInterface8 : new la50(strongBinder8);
                }
                yn40.d(parcel);
                getCachedAppInstanceId(la50Var10);
                break;
            case 20:
                IBinder strongBinder9 = parcel.readStrongBinder();
                if (strongBinder9 != null) {
                    IInterface iInterfaceQueryLocalInterface9 = strongBinder9.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    la50Var9 = iInterfaceQueryLocalInterface9 instanceof q950 ? (q950) iInterfaceQueryLocalInterface9 : new la50(strongBinder9);
                }
                yn40.d(parcel);
                getAppInstanceId(la50Var9);
                break;
            case 21:
                IBinder strongBinder10 = parcel.readStrongBinder();
                if (strongBinder10 != null) {
                    IInterface iInterfaceQueryLocalInterface10 = strongBinder10.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    la50Var8 = iInterfaceQueryLocalInterface10 instanceof q950 ? (q950) iInterfaceQueryLocalInterface10 : new la50(strongBinder10);
                }
                yn40.d(parcel);
                getGmpAppId(la50Var8);
                break;
            case 22:
                IBinder strongBinder11 = parcel.readStrongBinder();
                if (strongBinder11 != null) {
                    IInterface iInterfaceQueryLocalInterface11 = strongBinder11.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    la50Var7 = iInterfaceQueryLocalInterface11 instanceof q950 ? (q950) iInterfaceQueryLocalInterface11 : new la50(strongBinder11);
                }
                yn40.d(parcel);
                generateEventId(la50Var7);
                break;
            case 23:
                String string17 = parcel.readString();
                long j12 = parcel.readLong();
                yn40.d(parcel);
                beginAdUnitExposure(string17, j12);
                break;
            case 24:
                String string18 = parcel.readString();
                long j13 = parcel.readLong();
                yn40.d(parcel);
                endAdUnitExposure(string18, j13);
                break;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                h7g h7gVarN6 = ngn.n3(parcel.readStrongBinder());
                long j14 = parcel.readLong();
                yn40.d(parcel);
                onActivityStarted(h7gVarN6, j14);
                break;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                h7g h7gVarN7 = ngn.n3(parcel.readStrongBinder());
                long j15 = parcel.readLong();
                yn40.d(parcel);
                onActivityStopped(h7gVarN7, j15);
                break;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                h7g h7gVarN8 = ngn.n3(parcel.readStrongBinder());
                Bundle bundle5 = (Bundle) yn40.a(parcel, Bundle.CREATOR);
                long j16 = parcel.readLong();
                yn40.d(parcel);
                onActivityCreated(h7gVarN8, bundle5, j16);
                break;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                h7g h7gVarN9 = ngn.n3(parcel.readStrongBinder());
                long j17 = parcel.readLong();
                yn40.d(parcel);
                onActivityDestroyed(h7gVarN9, j17);
                break;
            case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                h7g h7gVarN10 = ngn.n3(parcel.readStrongBinder());
                long j18 = parcel.readLong();
                yn40.d(parcel);
                onActivityPaused(h7gVarN10, j18);
                break;
            case 30:
                h7g h7gVarN11 = ngn.n3(parcel.readStrongBinder());
                long j19 = parcel.readLong();
                yn40.d(parcel);
                onActivityResumed(h7gVarN11, j19);
                break;
            case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
                h7g h7gVarN12 = ngn.n3(parcel.readStrongBinder());
                IBinder strongBinder12 = parcel.readStrongBinder();
                if (strongBinder12 != null) {
                    IInterface iInterfaceQueryLocalInterface12 = strongBinder12.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    la50Var6 = iInterfaceQueryLocalInterface12 instanceof q950 ? (q950) iInterfaceQueryLocalInterface12 : new la50(strongBinder12);
                }
                long j20 = parcel.readLong();
                yn40.d(parcel);
                onActivitySaveInstanceState(h7gVarN12, la50Var6, j20);
                break;
            case 32:
                Bundle bundle6 = (Bundle) yn40.a(parcel, Bundle.CREATOR);
                IBinder strongBinder13 = parcel.readStrongBinder();
                if (strongBinder13 != null) {
                    IInterface iInterfaceQueryLocalInterface13 = strongBinder13.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    la50Var5 = iInterfaceQueryLocalInterface13 instanceof q950 ? (q950) iInterfaceQueryLocalInterface13 : new la50(strongBinder13);
                }
                long j21 = parcel.readLong();
                yn40.d(parcel);
                performAction(bundle6, la50Var5, j21);
                break;
            case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
                int i2 = parcel.readInt();
                String string19 = parcel.readString();
                h7g h7gVarN13 = ngn.n3(parcel.readStrongBinder());
                h7g h7gVarN14 = ngn.n3(parcel.readStrongBinder());
                h7g h7gVarN15 = ngn.n3(parcel.readStrongBinder());
                yn40.d(parcel);
                logHealthData(i2, string19, h7gVarN13, h7gVarN14, h7gVarN15);
                break;
            case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
                IBinder strongBinder14 = parcel.readStrongBinder();
                if (strongBinder14 != null) {
                    IInterface iInterfaceQueryLocalInterface14 = strongBinder14.queryLocalInterface("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
                    va50Var3 = iInterfaceQueryLocalInterface14 instanceof w950 ? (w950) iInterfaceQueryLocalInterface14 : new va50(strongBinder14);
                }
                yn40.d(parcel);
                setEventInterceptor(va50Var3);
                break;
            case ct10.FEATUREENTITLEMENTS_FIELD_NUMBER /* 35 */:
                IBinder strongBinder15 = parcel.readStrongBinder();
                if (strongBinder15 != null) {
                    IInterface iInterfaceQueryLocalInterface15 = strongBinder15.queryLocalInterface("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
                    va50Var2 = iInterfaceQueryLocalInterface15 instanceof w950 ? (w950) iInterfaceQueryLocalInterface15 : new va50(strongBinder15);
                }
                yn40.d(parcel);
                registerOnMeasurementEventListener(va50Var2);
                break;
            case ct10.SERVERPREVIEWABLEFEATURES_FIELD_NUMBER /* 36 */:
                IBinder strongBinder16 = parcel.readStrongBinder();
                if (strongBinder16 != null) {
                    IInterface iInterfaceQueryLocalInterface16 = strongBinder16.queryLocalInterface("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
                    va50Var = iInterfaceQueryLocalInterface16 instanceof w950 ? (w950) iInterfaceQueryLocalInterface16 : new va50(strongBinder16);
                }
                yn40.d(parcel);
                unregisterOnMeasurementEventListener(va50Var);
                break;
            case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                HashMap hashMap = parcel.readHashMap(yn40.a);
                yn40.d(parcel);
                initForTests(hashMap);
                break;
            case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
                IBinder strongBinder17 = parcel.readStrongBinder();
                if (strongBinder17 != null) {
                    IInterface iInterfaceQueryLocalInterface17 = strongBinder17.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    la50Var4 = iInterfaceQueryLocalInterface17 instanceof q950 ? (q950) iInterfaceQueryLocalInterface17 : new la50(strongBinder17);
                }
                int i3 = parcel.readInt();
                yn40.d(parcel);
                getTestFlag(la50Var4, i3);
                break;
            case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
                ClassLoader classLoader4 = yn40.a;
                z = parcel.readInt() != 0;
                yn40.d(parcel);
                setDataCollectionEnabled(z);
                break;
            case 40:
                IBinder strongBinder18 = parcel.readStrongBinder();
                if (strongBinder18 != null) {
                    IInterface iInterfaceQueryLocalInterface18 = strongBinder18.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    la50Var3 = iInterfaceQueryLocalInterface18 instanceof q950 ? (q950) iInterfaceQueryLocalInterface18 : new la50(strongBinder18);
                }
                yn40.d(parcel);
                isDataCollectionEnabled(la50Var3);
                break;
            case 41:
            case 47:
            default:
                return false;
            case ct10.PHONENUMBER_FIELD_NUMBER /* 42 */:
                Bundle bundle7 = (Bundle) yn40.a(parcel, Bundle.CREATOR);
                yn40.d(parcel);
                setDefaultEventParameters(bundle7);
                break;
            case ct10.UUID_FIELD_NUMBER /* 43 */:
                long j22 = parcel.readLong();
                yn40.d(parcel);
                clearMeasurementEnabled(j22);
                break;
            case 44:
                Bundle bundle8 = (Bundle) yn40.a(parcel, Bundle.CREATOR);
                long j23 = parcel.readLong();
                yn40.d(parcel);
                setConsent(bundle8, j23);
                break;
            case 45:
                Bundle bundle9 = (Bundle) yn40.a(parcel, Bundle.CREATOR);
                long j24 = parcel.readLong();
                yn40.d(parcel);
                setConsentThirdParty(bundle9, j24);
                break;
            case 46:
                IBinder strongBinder19 = parcel.readStrongBinder();
                if (strongBinder19 != null) {
                    IInterface iInterfaceQueryLocalInterface19 = strongBinder19.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    la50Var2 = iInterfaceQueryLocalInterface19 instanceof q950 ? (q950) iInterfaceQueryLocalInterface19 : new la50(strongBinder19);
                }
                yn40.d(parcel);
                getSessionId(la50Var2);
                break;
            case 48:
                Intent intent = (Intent) yn40.a(parcel, Intent.CREATOR);
                yn40.d(parcel);
                setSgtmDebugInfo(intent);
                break;
        }
        parcel2.writeNoException();
        return true;
    }
}
