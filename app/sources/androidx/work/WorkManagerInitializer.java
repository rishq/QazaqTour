package androidx.work;

import android.content.Context;
import defpackage.klg;
import defpackage.kt5;
import defpackage.s0f;
import defpackage.tgj;
import defpackage.y830;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class WorkManagerInitializer implements klg {
    public static final String a = tgj.f("WrkMgrInitializer");

    @Override // defpackage.klg
    public final Object create(Context context) {
        tgj.d().a(a, "Initializing WorkManager with default configuration.");
        y830.e(context, new kt5(new s0f((byte) 22, false)));
        return y830.d(context);
    }

    @Override // defpackage.klg
    public final List dependencies() {
        return Collections.EMPTY_LIST;
    }
}
