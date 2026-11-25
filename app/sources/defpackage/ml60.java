package defpackage;

import android.app.UiModeManager;
import android.util.Log;
import io.ktor.sse.ServerSentEventKt;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ml60 {
    public static UiModeManager c;
    public final /* synthetic */ byte a;
    public final Object b;

    public ml60(String str, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = Logger.getLogger(str);
                break;
            default:
                this.b = str;
                break;
        }
    }

    public static ml60 b(Class cls) {
        return System.getProperty("java.vm.name").equalsIgnoreCase("Dalvik") ? new ml60(cls.getSimpleName(), (byte) 0) : new ml60(cls.getSimpleName(), (byte) 1);
    }

    public final void a(String str) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                String str2 = (String) obj;
                StringBuilder sb = new StringBuilder(str.length() + str2.length() + 1);
                sb.append(str2);
                sb.append(ServerSentEventKt.COLON);
                sb.append(str);
                Log.d("isoparser", sb.toString());
                break;
            default:
                ((Logger) obj).logp(Level.FINE, "com.googlecode.mp4parser.util.JuliLogger", "logDebug", str);
                break;
        }
    }
}
