package io.embrace.android.embracesdk.internal.instrumentation;

import defpackage.g98;
import defpackage.lwm;
import defpackage.q2e;
import defpackage.qtg;
import defpackage.qw;
import defpackage.rtg;
import defpackage.zs5;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/embrace/android/embracesdk/internal/instrumentation/HucLiteInstrumentationProvider;", "Lrtg;", "<init>", "()V", "embrace-android-instrumentation-huc-lite"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class HucLiteInstrumentationProvider implements rtg {
    @Override // defpackage.rtg
    public final int a() {
        return 10000;
    }

    @Override // defpackage.rtg
    public final g98 b(qtg qtgVar) {
        return new g98(new qw(qtgVar, (byte) 3), new q2e(0, ((zs5) qtgVar.a).q, lwm.class, "isHucLiteInstrumentationEnabled", "isHucLiteInstrumentationEnabled()Z", 0, (byte) 26));
    }

    @Override // defpackage.rtg
    /* JADX INFO: renamed from: c */
    public final boolean getB() {
        return false;
    }
}
