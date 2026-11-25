package bo.p000app;

import android.content.Context;
import android.content.SharedPreferences;
import ch.qos.logback.core.CoreConstants;
import defpackage.rr4;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0005B\u000f\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0006H\u0002J\b\u0010\u0007\u001a\u00020\u0002H\u0016¨\u0006\f"}, d2 = {"Lbo/app/n0;", "Lbo/app/d2;", "", "generatedDeviceId", "", "a", "", "getDeviceId", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "<init>", "(Landroid/content/Context;)V", "android-sdk-base_release"}, k = 1, mv = {1, 6, 0})
public final class n0 implements d2 {
    public static final a b = new a(null);
    public final SharedPreferences a;

    public n0(Context context) {
        context.getClass();
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.appboy.device", 0);
        sharedPreferences.getClass();
        this.a = sharedPreferences;
    }

    private final boolean a() {
        if (this.a.contains("persistent_device_id")) {
            return !Intrinsics.f(b.a(), this.a.getString("persistent_device_id", ""));
        }
        return false;
    }

    @Override // bo.p000app.d2
    public String getDeviceId() {
        String string = a() ? null : this.a.getString("device_id", null);
        if (string == null) {
            String strF = rr4.f();
            a(strF);
            return strF;
        }
        if (!this.a.contains("persistent_device_id")) {
            a(string);
        }
        return string;
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\r\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00028FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u00028\u0006X\u0087T¢\u0006\f\n\u0004\b\n\u0010\t\u0012\u0004\b\u000b\u0010\u0006R\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\t¨\u0006\u000e"}, d2 = {"Lbo/app/n0$a;", "", "", "a", "()Ljava/lang/String;", "getPersistentDeviceId$annotations", "()V", "persistentDeviceId", "DEVICE_ID_KEY", "Ljava/lang/String;", "PERSISTENT_DEVICE_ID_KEY", "getPERSISTENT_DEVICE_ID_KEY$annotations", "SHARED_PREFS_FILENAME", "<init>", "android-sdk-base_release"}, k = 1, mv = {1, 6, 0})
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String a() {
            return String.valueOf(722989291);
        }

        private a() {
        }
    }

    private final void a(String generatedDeviceId) {
        this.a.edit().putString("device_id", generatedDeviceId).putString("persistent_device_id", b.a()).apply();
    }
}
