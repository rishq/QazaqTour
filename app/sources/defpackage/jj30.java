package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.Debug;
import android.provider.Settings;
import android.util.DisplayMetrics;
import java.lang.reflect.Field;
import java.util.Map;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class jj30 implements qm30 {
    public final /* synthetic */ byte a;
    public final Context b;
    public final String c;

    public jj30(Context context, String str, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                context.getClass();
                str.getClass();
                this.b = context;
                this.c = str;
                break;
            default:
                str.getClass();
                this.b = context;
                this.c = str;
                break;
        }
    }

    @Override // defpackage.qm30
    public final Map a() {
        byte b = this.a;
        String str = this.c;
        Context context = this.b;
        switch (b) {
            case 0:
                return sjk.e(new Pair("a_debuggable", Boolean.valueOf((context.getApplicationInfo().flags & 2) != 0)), new Pair("a_debugger", Boolean.valueOf(Debug.isDebuggerConnected() || Debug.waitingForDebugger())), new Pair("a_debug", Boolean.FALSE), new Pair("ddv", "3.0.14"), new Pair("ddvv", str));
            default:
                DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
                String string = Settings.Secure.getString(context.getContentResolver(), "android_id");
                string.getClass();
                Pair pair = new Pair("ddv", "3.0.14");
                Pair pair2 = new Pair("ddvc", str);
                Pair pair3 = new Pair("os", "Android");
                Pair pair4 = new Pair("osr", Build.VERSION.RELEASE);
                Field[] fields = Build.VERSION_CODES.class.getFields();
                int i = Build.VERSION.SDK_INT;
                return sjk.e(pair, pair2, pair3, pair4, new Pair("osn", fields[i].getName()), new Pair("osv", String.valueOf(i)), new Pair("screen_x", Integer.valueOf(displayMetrics.widthPixels)), new Pair("screen_y", Integer.valueOf(displayMetrics.heightPixels)), new Pair("screen_d", String.valueOf(displayMetrics.density)), new Pair("camera", syi.z(context)), new Pair("mdl", Build.MODEL), new Pair("prd", Build.PRODUCT), new Pair("mnf", Build.MANUFACTURER), new Pair("dev", Build.DEVICE), new Pair("hrd", Build.HARDWARE), new Pair("fgp", Build.FINGERPRINT), new Pair("tgs", Build.TAGS), new Pair("d_ifv", string));
        }
    }
}
