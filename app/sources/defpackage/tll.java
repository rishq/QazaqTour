package defpackage;

import android.os.Build;
import android.os.Handler;
import android.os.Trace;
import io.embrace.android.embracesdk.internal.instrumentation.crash.ndk.jni.JniDelegateImpl;
import java.io.File;
import kotlin.Unit;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class tll {
    public final qtg a;
    public final fe2 b;
    public final JniDelegateImpl c;
    public final ox50 d;
    public final v2y e;
    public final String f;
    public final String g;
    public final xs5 h;
    public final xxg i;
    public final vy2 j;
    public final cr4 k;

    public tll(qtg qtgVar, fe2 fe2Var, JniDelegateImpl jniDelegateImpl, ox50 ox50Var, v2y v2yVar) {
        String strA = qtgVar.h.A();
        this.a = qtgVar;
        this.b = fe2Var;
        this.c = jniDelegateImpl;
        this.d = ox50Var;
        this.e = v2yVar;
        this.f = strA;
        this.g = qtgVar.j;
        this.h = qtgVar.a;
        this.i = qtgVar.c;
        this.j = qtgVar.n.a(da30.d);
        this.k = qtgVar.d;
    }

    public static final void a(tll tllVar) {
        a4a a4aVar = a4a.a;
        boolean z = Build.VERSION.SDK_INT >= 29 && Trace.isEnabled();
        if (z) {
            Trace.beginSection("emb-install-native-crash-signal-handlers");
        }
        try {
            tllVar.b.a();
            tllVar.b();
            Unit unit = Unit.a;
        } finally {
            if (z) {
                Trace.endSection();
            }
        }
    }

    public static final Unit c(tll tllVar, String str) {
        str.getClass();
        a4a a4aVar = a4a.a;
        boolean z = Build.VERSION.SDK_INT >= 29 && Trace.isEnabled();
        if (z) {
            Trace.beginSection("emb-native-install-handlers");
        }
        try {
            tllVar.c.installSignalHandlers(str, tllVar.f, false);
            Unit unit = Unit.a;
            return Unit.a;
        } finally {
            if (z) {
                Trace.endSection();
            }
        }
    }

    public final void b() {
        Handler handler = (Handler) this.d.c;
        qtg qtgVar = this.a;
        try {
            if (this.b.a()) {
                String absolutePath = ((File) qtgVar.r.getValue()).getAbsolutePath();
                d();
                handler.postAtFrontOfQueue(new a7(new xfi((Object) this, (Object) absolutePath, (byte) 26), (byte) 4));
                byte b = 0;
                handler.postDelayed(new rll(this, b), 5000L);
                sll sllVar = new sll(this, b);
                zsv zsvVar = (zsv) qtgVar.o;
                zsvVar.getClass();
                zsvVar.c.add(sllVar);
            }
        } catch (Exception e) {
            ((zxg) this.i).c(axg.d, e);
        }
    }

    public final void d() {
        asv asvVar = (asv) this.a.q.invoke();
        String str = asvVar.b;
        if (StringsKt.T(str)) {
            str = "null";
        }
        String str2 = asvVar.a;
        String str3 = StringsKt.T(str2) ? "null" : str2;
        long jD = this.k.d();
        vsx vsxVar = vsx.CRASH;
        otp otpVar = otp.NATIVE_CRASH;
        String value = otpVar.getValue();
        String str4 = this.g;
        str4.getClass();
        vsxVar.getClass();
        value.getClass();
        String priority = vsxVar.getPriority();
        String filenameComponent = otpVar.getFilenameComponent();
        String str5 = str3.length() == 0 ? "none" : str3;
        String str6 = str.length() != 0 ? str : "none";
        StringBuilder sb = new StringBuilder();
        sb.append(priority);
        sb.append("_");
        sb.append(jD);
        sb.append("_");
        rr4.B(sb, str, "_", str4, "_true_");
        rr4.B(sb, filenameComponent, "_", str5, "_");
        String absolutePath = new File((File) this.e.getValue(), u.p(sb, str6, "_v2.json")).getAbsolutePath();
        absolutePath.getClass();
        this.c.onSessionChange(str, str3, absolutePath);
    }
}
