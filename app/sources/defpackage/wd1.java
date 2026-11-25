package defpackage;

import io.ktor.http.cio.internals.AsciiCharTree;
import io.ktor.http.content.OutgoingContent;
import io.ktor.server.application.ApplicationKt;
import io.ktor.server.application.ApplicationPluginKt;
import io.ktor.server.application.ServerConfigBuilder;
import io.ktor.server.engine.ApplicationEnvironmentBuilder;
import io.ktor.server.engine.ApplicationEnvironmentBuilderKt;
import io.ktor.server.response.ApplicationResponseFunctionsJvmKt;
import io.ktor.server.response.ApplicationResponseFunctionsKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class wd1 implements Function1 {
    public final /* synthetic */ byte b;

    public /* synthetic */ wd1(byte b) {
        this.b = b;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.b) {
            case 0:
                return new v30(((wb00) obj).b.b);
            case 1:
                nih nihVar = (nih) obj;
                nihVar.getClass();
                nihVar.a = (short) 1500;
                nihVar.a(0, Float.valueOf(0.0f)).b = wx9.d;
                nihVar.a(500, Float.valueOf(10.0f)).b = wx9.a;
                nihVar.a(1500, Float.valueOf(30.0f));
                return Unit.a;
            case 2:
                nih nihVar2 = (nih) obj;
                nihVar2.getClass();
                nihVar2.a = (short) 1500;
                nihVar2.a(500, Float.valueOf(0.8f)).b = wx9.a;
                nihVar2.a(1500, Float.valueOf(0.0f));
                return Unit.a;
            case 3:
                ((vie) obj).getClass();
                return Unit.a;
            case 4:
                ((vie) obj).getClass();
                return Unit.a;
            case 5:
                mfy mfyVar = (mfy) obj;
                mfyVar.getClass();
                mfyVar.c();
                mfyVar.d();
                mfyVar.f();
                mfyVar.a();
                mfyVar.e();
                mfyVar.a.add(chg.x);
                return mfyVar;
            case 6:
                return ApplicationEnvironmentBuilderKt.applicationEnvironment$lambda$0((ApplicationEnvironmentBuilder) obj);
            case 7:
                return ApplicationKt.serverConfig$lambda$0((ApplicationEnvironmentBuilder) obj);
            case 8:
                return ApplicationKt.serverConfig$lambda$1((ServerConfigBuilder) obj);
            case 9:
                return ApplicationPluginKt.install$lambda$5(obj);
            case 10:
                return ApplicationPluginKt.installIntoRoute$lambda$2(obj);
            case 11:
                return ApplicationPluginKt.install$lambda$1(obj);
            case 12:
                return ApplicationResponseFunctionsJvmKt.respondFile$lambda$2((OutgoingContent) obj);
            case 13:
                return ApplicationResponseFunctionsJvmKt.respondPath$lambda$1((OutgoingContent) obj);
            case 14:
                return ApplicationResponseFunctionsJvmKt.respondPath$lambda$3((OutgoingContent) obj);
            case 15:
                return ApplicationResponseFunctionsJvmKt.respondFile$lambda$0((OutgoingContent) obj);
            case 16:
                return ApplicationResponseFunctionsKt.respondBytes$lambda$1((OutgoingContent) obj);
            case 17:
                return ApplicationResponseFunctionsKt.respondText$lambda$0((OutgoingContent) obj);
            case 18:
                ((qc1) obj).getClass();
                return bpa.n(new z9((byte) 6));
            case 19:
                ((qc1) obj).getClass();
                return bpa.r(new wd1((byte) 20));
            case 20:
                return Integer.valueOf(-((Integer) obj).intValue());
            case 21:
                return Unit.a;
            case 22:
                ivu ivuVar = (ivu) obj;
                ivuVar.getClass();
                ivuVar.setZOrderOnTop(false);
                return Unit.a;
            case 23:
                ws10 ws10Var = (ws10) obj;
                ws10Var.getClass();
                return Long.valueOf(ws10Var.n());
            case 24:
                b42 b42Var = (b42) obj;
                b42Var.getClass();
                return b42.c(b42Var, null, 0L, null, null, null, y22.a, 191);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                b42 b42Var2 = (b42) obj;
                b42Var2.getClass();
                return b42.c(b42Var2, null, 0L, null, null, null, y22.a, 191);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return b42.c((b42) obj, null, 0L, null, null, null, z22.a, 191);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                Integer num = (Integer) obj;
                num.intValue();
                return num;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return Integer.valueOf(AsciiCharTree.Companion.build$lambda$0((CharSequence) obj));
            default:
                return Unit.a;
        }
    }
}
