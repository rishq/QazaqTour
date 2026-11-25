package defpackage;

import com.amplitude.android.plugins.AndroidLifecyclePlugin;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class u61 extends unh implements Function0 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ AndroidLifecyclePlugin i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u61(AndroidLifecyclePlugin androidLifecyclePlugin, byte b) {
        super(0);
        this.h = b;
        this.i = androidLifecyclePlugin;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.h;
        AndroidLifecyclePlugin androidLifecyclePlugin = this.i;
        switch (b) {
            case 0:
                return Boolean.valueOf(androidLifecyclePlugin.h().c);
            case 1:
                return androidLifecyclePlugin.h();
            default:
                return androidLifecyclePlugin.h();
        }
    }
}
