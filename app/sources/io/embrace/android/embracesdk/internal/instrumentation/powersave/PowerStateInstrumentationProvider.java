package io.embrace.android.embracesdk.internal.instrumentation.powersave;

import defpackage.dxq;
import defpackage.exq;
import defpackage.qtg;
import defpackage.qw;
import defpackage.wwu;
import io.embrace.android.embracesdk.internal.arch.datasource.StateInstrumentationProvider;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lio/embrace/android/embracesdk/internal/instrumentation/powersave/PowerStateInstrumentationProvider;", "Lio/embrace/android/embracesdk/internal/arch/datasource/StateInstrumentationProvider;", "Ldxq;", "Lwwu;", "<init>", "()V", "embrace-android-instrumentation-power-save"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PowerStateInstrumentationProvider extends StateInstrumentationProvider<dxq, wwu> {
    public final boolean b;

    public PowerStateInstrumentationProvider() {
        super(new exq((byte) 0));
        this.b = true;
    }

    @Override // io.embrace.android.embracesdk.internal.arch.datasource.StateInstrumentationProvider, defpackage.rtg
    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getB() {
        return this.b;
    }

    @Override // io.embrace.android.embracesdk.internal.arch.datasource.StateInstrumentationProvider
    public final Function0 d(qtg qtgVar) {
        return new qw(qtgVar, (byte) 19);
    }
}
