package defpackage;

import ch.qos.logback.core.net.SyslogConstants;
import com.alltrails.alltrails.ui.map.util.MapDisplayFragment;
import io.ktor.client.engine.okhttp.OkHttpEngine;
import io.ktor.server.netty.NettyChannelInitializer;
import java.lang.annotation.Annotation;
import java.util.LinkedHashMap;
import java.util.Locale;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a8j implements Function0 {
    public final /* synthetic */ byte b;

    public /* synthetic */ a8j(byte b) {
        this.b = b;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.b) {
            case 0:
                return new Locale.Builder().setLanguage("en").setRegion("001").build();
            case 1:
                return MapDisplayFragment.offlineBasePatternFactory_delegate$lambda$0();
            case 2:
                return Unit.a;
            case 3:
                return NettyChannelInitializer.alpnProvider_delegate$lambda$12();
            case 4:
                return OkHttpEngine.okHttpClientPrototype_delegate$lambda$5();
            case 5:
                return new sqo();
            case 6:
                return Unit.a;
            case 7:
                return Unit.a;
            case 8:
                return Unit.a;
            case 9:
                return new fju(new LinkedHashMap());
            case 10:
            case 11:
                return null;
            case 12:
                return new zyu(0);
            case 13:
                return null;
            case 14:
                return new vxv(pwt.b(4.0f), pwt.b(4.0f), pwt.b(0.0f));
            case 15:
                bx9 bx9Var = biw.a;
                return vlf.d;
            case 16:
                return nie.v("io.embrace.android.embracesdk.internal.payload.Span.Status", utw.values(), new String[]{"Unset", "Error", "Ok"}, new Annotation[][]{null, null, null});
            case 17:
                return r510.a;
            case 18:
                return nr8.a();
            default:
                ioy ioyVar = r510.a;
                grd grdVar = grd.g;
                ioy ioyVarA = ioy.a(ioyVar, 0L, roy.g(96), grdVar, null, roy.f(-1.5d), roy.g(SyslogConstants.LOG_ALERT), null, null, 16646009);
                ioy ioyVarA2 = ioy.a(ioyVar, 0L, roy.g(60), grdVar, null, roy.f(-0.5d), roy.g(72), null, null, 16646009);
                grd grdVar2 = grd.h;
                ioy ioyVarA3 = ioy.a(ioyVar, 0L, roy.g(48), grdVar2, null, roy.g(0), roy.g(56), null, null, 16646009);
                ioy ioyVarA4 = ioy.a(ioyVar, 0L, roy.g(34), grdVar2, null, roy.f(0.25d), roy.g(36), null, null, 16646009);
                ioy ioyVarA5 = ioy.a(ioyVar, 0L, roy.g(24), grdVar2, null, roy.g(0), roy.g(24), null, null, 16646009);
                grd grdVar3 = grd.i;
                return new q510(gqd.b, ioyVarA, ioyVarA2, ioyVarA3, ioyVarA4, ioyVarA5, ioy.a(ioyVar, 0L, roy.g(20), grdVar3, null, roy.f(0.15d), roy.g(24), null, null, 16646009), ioy.a(ioyVar, 0L, roy.g(16), grdVar2, null, roy.f(0.15d), roy.g(24), null, null, 16646009), ioy.a(ioyVar, 0L, roy.g(14), grdVar3, null, roy.f(0.1d), roy.g(24), null, null, 16646009), ioy.a(ioyVar, 0L, roy.g(16), grdVar2, null, roy.f(0.5d), roy.g(24), null, null, 16646009), ioy.a(ioyVar, 0L, roy.g(14), grdVar2, null, roy.f(0.25d), roy.g(20), null, null, 16646009), ioy.a(ioyVar, 0L, roy.g(14), grdVar3, null, roy.f(1.25d), roy.g(16), null, null, 16646009), ioy.a(ioyVar, 0L, roy.g(12), grdVar2, null, roy.f(0.4d), roy.g(16), null, null, 16646009), ioy.a(ioyVar, 0L, roy.g(10), grdVar2, null, roy.f(1.5d), roy.g(16), null, null, 16646009));
        }
    }
}
