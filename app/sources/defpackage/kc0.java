package defpackage;

import com.amplitude.android.plugins.AnalyticsConnectorIdentityPlugin;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class kc0 extends unh implements Function0 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ AnalyticsConnectorIdentityPlugin i;
    public final /* synthetic */ String j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kc0(AnalyticsConnectorIdentityPlugin analyticsConnectorIdentityPlugin, String str, byte b) {
        super(0);
        this.h = b;
        this.i = analyticsConnectorIdentityPlugin;
        this.j = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.h;
        String str = this.j;
        AnalyticsConnectorIdentityPlugin analyticsConnectorIdentityPlugin = this.i;
        switch (b) {
            case 0:
                jc0 jc0Var = analyticsConnectorIdentityPlugin.d;
                if (jc0Var == null) {
                    Intrinsics.l("connector");
                    throw null;
                }
                m930 m930Var = jc0Var.a;
                kag kagVarH = m930Var.h();
                m930Var.m(new kag(kagVarH.a, str, kagVarH.c));
                return Unit.a;
            default:
                jc0 jc0Var2 = analyticsConnectorIdentityPlugin.d;
                if (jc0Var2 == null) {
                    Intrinsics.l("connector");
                    throw null;
                }
                m930 m930Var2 = jc0Var2.a;
                kag kagVarH2 = m930Var2.h();
                m930Var2.m(new kag(str, kagVarH2.b, kagVarH2.c));
                return Unit.a;
        }
    }
}
