package defpackage;

import ch.qos.logback.classic.db.names.ColumnName;
import ch.qos.logback.classic.db.names.DBNameResolver;
import com.qazaqtour.invalid.localmunity.service.privacy.PrivacyPreferenceType;
import com.qazaqtour.invalid.localmunity.service.privacy.a;
import com.mapbox.bindgen.Value;
import com.mapbox.maps.StyleManager;
import io.embrace.android.embracesdk.internal.instrumentation.HucLiteInstrumentationProvider;
import io.embrace.android.embracesdk.internal.instrumentation.aei.AeiInstrumentationProvider;
import io.embrace.android.embracesdk.internal.instrumentation.crash.jvm.JvmCrashInstrumentationProvider;
import io.embrace.android.embracesdk.internal.instrumentation.crash.ndk.NdkCrashInstrumentationProvider;
import io.embrace.android.embracesdk.internal.instrumentation.fcm.PushNotificationInstrumentationProvider;
import io.embrace.android.embracesdk.internal.instrumentation.navigation.NavigationStateInstrumentationProvider;
import io.embrace.android.embracesdk.internal.instrumentation.network.NetworkCaptureInstrumentationProvider;
import io.embrace.android.embracesdk.internal.instrumentation.network.NetworkRequestInstrumentationProvider;
import io.embrace.android.embracesdk.internal.instrumentation.network.NetworkStateInstrumentationProvider;
import io.embrace.android.embracesdk.internal.instrumentation.network.NetworkStatusInstrumentationProvider;
import io.embrace.android.embracesdk.internal.instrumentation.okhttp.OkHttpInstrumentationProvider;
import io.embrace.android.embracesdk.internal.instrumentation.powersave.PowerSaveInstrumentationProvider;
import io.embrace.android.embracesdk.internal.instrumentation.powersave.PowerStateInstrumentationProvider;
import io.embrace.android.embracesdk.internal.instrumentation.thermalstate.ThermalStateInstrumentationProvider;
import io.embrace.android.embracesdk.internal.instrumentation.view.ViewInstrumentationProvider;
import io.embrace.android.embracesdk.internal.instrumentation.view.taps.TapInstrumentationProvider;
import io.embrace.android.embracesdk.internal.instrumentation.webview.WebviewInstrumentationProvider;
import io.embrace.android.embracesdk.internal.vitals.VitalsInstrumentationProvider;
import io.netty.util.concurrent.SingleThreadEventExecutor;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.ServiceConfigurationError;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class jwo {
    public static /* synthetic */ int A(PrivacyPreferenceType privacyPreferenceType) {
        if (privacyPreferenceType instanceof PrivacyPreferenceType.Map) {
            return 0;
        }
        if (privacyPreferenceType instanceof PrivacyPreferenceType.Recording) {
            return 1;
        }
        if (privacyPreferenceType instanceof PrivacyPreferenceType.List) {
            return 2;
        }
        return privacyPreferenceType instanceof PrivacyPreferenceType.FavoritesList ? 3 : -2;
    }

    public static /* synthetic */ int B(Object obj) {
        if (obj == null) {
            return -1;
        }
        if (obj instanceof String) {
            return 0;
        }
        if (obj instanceof Integer) {
            return 1;
        }
        if (obj instanceof Long) {
            return 2;
        }
        if (obj instanceof Boolean) {
            return 3;
        }
        return obj instanceof Float ? 4 : -2;
    }

    public static /* synthetic */ int C(h80 h80Var) {
        if (h80Var instanceof d80) {
            return 0;
        }
        if (h80Var instanceof f80) {
            return 1;
        }
        if (h80Var instanceof e80) {
            return 2;
        }
        return h80Var instanceof g80 ? 3 : -2;
    }

    public static /* synthetic */ int D(a aVar) {
        if (aVar == null) {
            return -1;
        }
        if (aVar instanceof a.C0032a) {
            return 0;
        }
        if (aVar instanceof a.c) {
            return 1;
        }
        return aVar instanceof a.d ? 2 : -2;
    }

    public static int a(vie vieVar, int i, int i2) {
        return (vieVar.hashCode() + i) * i2;
    }

    public static int b(ioy ioyVar, int i, int i2) {
        return (ioyVar.hashCode() + i) * i2;
    }

    public static int c(ArrayList arrayList, int i, int i2) {
        return (arrayList.hashCode() + i) * i2;
    }

    public static o7l d(wce wceVar, int i, int i2, wce wceVar2, l7l l7lVar) {
        wceVar.F0(i);
        return phw.n(l7lVar, cn1.b0(wceVar2, i2));
    }

    public static o7l e(l7l l7lVar, float f, wce wceVar, l7l l7lVar2, float f2) {
        e78.d(wceVar, phw.g(l7lVar, f));
        return phw.e(l7lVar2, f2);
    }

    public static f6s f(bsq bsqVar, wce wceVar) {
        bsqVar.n(bsqVar.g());
        return wceVar.E();
    }

    public static bpy g(l7l l7lVar, float f, wce wceVar, int i) {
        e78.d(wceVar, phw.g(l7lVar, f));
        return new bpy(i);
    }

    public static Value h(String str, String str2) {
        Value value = StyleManager.getStyleLayerPropertyDefaultValue(str, str2).getValue();
        value.getClass();
        return value;
    }

    public static ClassCastException i(Object obj) {
        obj.getClass();
        return new ClassCastException();
    }

    public static String j(int i, String str, String str2, String str3, String str4) {
        return str + str2 + str3 + i + str4;
    }

    public static String k(String str, StringBuilder sb, ArrayList arrayList) {
        sb.append(arrayList);
        sb.append(str);
        return sb.toString();
    }

    public static String l(StringBuilder sb, Integer num, String str) {
        sb.append(num);
        sb.append(str);
        return sb.toString();
    }

    public static /* synthetic */ Iterator m() {
        try {
            return Arrays.asList(new HucLiteInstrumentationProvider(), new OkHttpInstrumentationProvider(), new NetworkRequestInstrumentationProvider(), new NetworkCaptureInstrumentationProvider(), new AeiInstrumentationProvider(), new JvmCrashInstrumentationProvider(), new NdkCrashInstrumentationProvider(), new PushNotificationInstrumentationProvider(), new NavigationStateInstrumentationProvider(), new NetworkStateInstrumentationProvider(), new NetworkStatusInstrumentationProvider(), new PowerSaveInstrumentationProvider(), new PowerStateInstrumentationProvider(), new TapInstrumentationProvider(), new ThermalStateInstrumentationProvider(), new ViewInstrumentationProvider(), new VitalsInstrumentationProvider(), new WebviewInstrumentationProvider()).iterator();
        } catch (Throwable th) {
            throw new ServiceConfigurationError(th.getMessage(), th);
        }
    }

    public static void n(int i, String str, String str2, String str3, StringBuilder sb) {
        sb.append(i);
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
    }

    public static void o(b5c b5cVar, ayx ayxVar, String str) {
        ayxVar.getClass();
        ayxVar.g(new skr(str, b5cVar));
    }

    public static void p(gyc gycVar, String str, b5c b5cVar) {
        gycVar.getClass();
        gycVar.g(new skr(str, b5cVar));
    }

    public static void q(wce wceVar, int i, l7l l7lVar, float f, wce wceVar2) {
        wceVar.F0(i);
        e78.d(wceVar2, phw.g(l7lVar, f));
    }

    public static void r(wce wceVar, boolean z, boolean z2, boolean z3) {
        wceVar.w(z);
        wceVar.w(z2);
        wceVar.w(z3);
    }

    public static void s(xbi xbiVar, String str, b5c b5cVar) {
        xbiVar.getClass();
        xbiVar.g(new skr(str, b5cVar));
    }

    public static void t(l7l l7lVar, float f, wce wceVar, boolean z) {
        e78.d(wceVar, phw.g(l7lVar, f));
        wceVar.w(z);
    }

    public static void u(DBNameResolver dBNameResolver, ColumnName columnName, StringBuilder sb, String str) {
        sb.append(dBNameResolver.getColumnName(columnName));
        sb.append(str);
    }

    public static /* synthetic */ boolean v(wdv wdvVar, Object obj) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = wdv.g;
        pq8 pq8Var = p45.f;
        while (!atomicReferenceFieldUpdater.compareAndSet(wdvVar, obj, pq8Var)) {
            if (atomicReferenceFieldUpdater.get(wdvVar) != obj) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ boolean w(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, SingleThreadEventExecutor singleThreadEventExecutor, Object obj) {
        while (!atomicReferenceFieldUpdater.compareAndSet(singleThreadEventExecutor, null, obj)) {
            if (atomicReferenceFieldUpdater.get(singleThreadEventExecutor) != null) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ int x(h80 h80Var) {
        if (h80Var == null) {
            return -1;
        }
        if (h80Var instanceof d80) {
            return 0;
        }
        if (h80Var instanceof f80) {
            return 1;
        }
        if (h80Var instanceof e80) {
            return 2;
        }
        return h80Var instanceof g80 ? 3 : -2;
    }

    public static /* synthetic */ int y(qzi qziVar) {
        if (qziVar instanceof hzi) {
            return 0;
        }
        if (qziVar instanceof fzi) {
            return 1;
        }
        return qziVar instanceof kzi ? 2 : -2;
    }

    public static /* synthetic */ int z(a aVar) {
        if (aVar instanceof a.c) {
            return 0;
        }
        if (aVar instanceof a.C0032a) {
            return 1;
        }
        return aVar instanceof a.d ? 2 : -2;
    }
}
