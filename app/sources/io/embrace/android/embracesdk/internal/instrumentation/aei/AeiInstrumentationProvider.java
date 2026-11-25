package io.embrace.android.embracesdk.internal.instrumentation.aei;

import android.os.Build;
import defpackage.g98;
import defpackage.qtg;
import defpackage.qw;
import defpackage.rtg;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/embrace/android/embracesdk/internal/instrumentation/aei/AeiInstrumentationProvider;", "Lrtg;", "<init>", "()V", "embrace-android-instrumentation-app-exit-info"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AeiInstrumentationProvider implements rtg {
    @Override // defpackage.rtg
    public final int a() {
        return 10000;
    }

    @Override // defpackage.rtg
    public final g98 b(qtg qtgVar) {
        if (Build.VERSION.SDK_INT < 30) {
            return null;
        }
        return new g98(new qw(qtgVar, (byte) 0), new qw(qtgVar, (byte) 1));
    }

    @Override // defpackage.rtg
    /* JADX INFO: renamed from: c */
    public final boolean getB() {
        return true;
    }
}
