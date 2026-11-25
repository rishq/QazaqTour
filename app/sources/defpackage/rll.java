package defpackage;

import io.embrace.android.embracesdk.internal.instrumentation.crash.ndk.jni.JniDelegateImpl;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.a;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class rll implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ tll c;

    public /* synthetic */ rll(tll tllVar, byte b) {
        this.b = b;
        this.c = tllVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String strCheckForOverwrittenHandlers;
        tih tihVar;
        Boolean bool;
        byte b = this.b;
        tll tllVar = this.c;
        switch (b) {
            case 0:
                JniDelegateImpl jniDelegateImpl = tllVar.c;
                bp2 bp2Var = ((zs5) tllVar.h).j;
                mys mysVar = bp2Var.b;
                if (((mysVar == null || (tihVar = mysVar.k) == null || (bool = tihVar.a) == null) ? bp2Var.c.is3rdPartySigHandlerDetectionEnabled() : bool.booleanValue()) && (strCheckForOverwrittenHandlers = jniDelegateImpl.checkForOverwrittenHandlers()) != null) {
                    List listC = a.c("libwebviewchromium.so");
                    if (!(listC instanceof Collection) || !listC.isEmpty()) {
                        Iterator it = listC.iterator();
                        while (it.hasNext()) {
                            if (StringsKt.L(strCheckForOverwrittenHandlers, (CharSequence) it.next(), false)) {
                                break;
                            }
                        }
                    }
                    jniDelegateImpl.reinstallSignalHandlers();
                    break;
                }
                break;
            default:
                tll.a(tllVar);
                break;
        }
    }
}
