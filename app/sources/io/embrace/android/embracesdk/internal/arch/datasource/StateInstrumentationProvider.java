package io.embrace.android.embracesdk.internal.arch.datasource;

import defpackage.g98;
import defpackage.o0x;
import defpackage.qtg;
import defpackage.rtg;
import defpackage.ycv;
import defpackage.z5x;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\b&\u0018\u0000*\u000e\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u00028\u00010\u0001*\b\b\u0001\u0010\u0004*\u00020\u00032\u00020\u0005¨\u0006\u0006"}, d2 = {"Lio/embrace/android/embracesdk/internal/arch/datasource/StateInstrumentationProvider;", "Lz5x;", "T", "", "S", "Lrtg;", "embrace-android-instrumentation-api"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class StateInstrumentationProvider<T extends z5x, S> implements rtg {
    public final Function1 a;

    public StateInstrumentationProvider() {
        this.a = new o0x((byte) 7);
    }

    @Override // defpackage.rtg
    public final int a() {
        return 10000;
    }

    @Override // defpackage.rtg
    public final g98 b(qtg qtgVar) {
        return new g98(d(qtgVar), new ycv((Object) this, (Object) qtgVar, (byte) 18));
    }

    @Override // defpackage.rtg
    /* JADX INFO: renamed from: c */
    public boolean getB() {
        return false;
    }

    public abstract Function0 d(qtg qtgVar);

    public StateInstrumentationProvider(Function1 function1) {
        this.a = function1;
    }
}
