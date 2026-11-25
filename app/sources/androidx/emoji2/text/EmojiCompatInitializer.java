package androidx.emoji2.text;

import android.content.Context;
import androidx.lifecycle.ProcessLifecycleInitializer;
import androidx.startup.AppInitializer;
import defpackage.a61;
import defpackage.klg;
import defpackage.l8i;
import defpackage.m7i;
import defpackage.r8a;
import defpackage.rqd;
import defpackage.s8a;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class EmojiCompatInitializer implements klg {
    @Override // defpackage.klg
    public final Object create(Context context) {
        rqd rqdVar = new rqd(new a61(context, (byte) 1));
        rqdVar.b = true;
        if (r8a.k == null) {
            synchronized (r8a.j) {
                try {
                    if (r8a.k == null) {
                        r8a.k = new r8a(rqdVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        m7i lifecycle = ((l8i) AppInitializer.d(context).b(ProcessLifecycleInitializer.class)).getLifecycle();
        lifecycle.a(new s8a(this, lifecycle));
        return Boolean.TRUE;
    }

    @Override // defpackage.klg
    public final List dependencies() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }
}
