package defpackage;

import com.alltrails.alltrails.StartActivity;
import com.mapbox.maps.ImageStretches;
import io.ktor.server.application.RouteScopedPluginBuilder;
import io.ktor.server.http.content.StaticContentConfig;
import io.ktor.server.http.content.StaticContentKt;
import io.ktor.server.http.content.StaticContentResolutionKt;
import io.ktor.sse.ServerSentEventKt;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class o0x implements Function1 {
    public final /* synthetic */ byte b;

    public /* synthetic */ o0x(byte b) {
        this.b = b;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = 0;
        switch (this.b) {
            case 0:
                ((twh) obj).getClass();
                return new d5f(pjf.m(3));
            case 1:
                k3w k3wVar = (k3w) obj;
                k3wVar.getClass();
                return k3w.b(k3wVar, false, null, null, 239);
            case 2:
                k3w k3wVar2 = (k3w) obj;
                k3wVar2.getClass();
                return k3w.b(k3wVar2, false, null, w2w.Saved, 175);
            case 3:
                k3w k3wVar3 = (k3w) obj;
                k3wVar3.getClass();
                return k3w.b(k3wVar3, false, null, w2w.AssetCopied, 175);
            case 4:
                k3w k3wVar4 = (k3w) obj;
                k3wVar4.getClass();
                return k3w.b(k3wVar4, false, null, w2w.Copied, 191);
            case 5:
                k3w k3wVar5 = (k3w) obj;
                k3wVar5.getClass();
                return k3w.b(k3wVar5, false, null, w2w.ShareError, 175);
            case 6:
                ag10 ag10Var = (ag10) obj;
                int i = StartActivity.K1;
                ag10Var.getClass();
                return new rew(new xf10(ag10Var, b), b);
            case 7:
                ((qtg) obj).getClass();
                return Boolean.TRUE;
            case 8:
                return StaticContentConfig.defaultContentType$lambda$0(obj);
            case 9:
                return StaticContentConfig.cacheControl$lambda$1(obj);
            case 10:
                return Boolean.valueOf(StaticContentConfig.exclude$lambda$2(obj));
            case 11:
                return StaticContentKt.staticFiles$lambda$1((StaticContentConfig) obj);
            case 12:
                return StaticContentKt.StaticContentAutoHead$lambda$0((RouteScopedPluginBuilder) obj);
            case 13:
                return StaticContentKt.staticResources$lambda$2((StaticContentConfig) obj);
            case 14:
                return StaticContentKt.staticZip$lambda$3((StaticContentConfig) obj);
            case 15:
                return StaticContentKt.staticFileSystem$lambda$4((StaticContentConfig) obj);
            case 16:
                return StaticContentResolutionKt.resolveResource$lambda$0((String) obj);
            case 17:
                ((idq) obj).getClass();
                return Unit.a;
            case 18:
                Integer num = (Integer) obj;
                num.getClass();
                return num;
            case 19:
                app appVar = (app) obj;
                appVar.getClass();
                return appVar.a + " x" + appVar.c + ServerSentEventKt.SPACE + qej.Z(appVar.e, appVar.f);
            case 20:
                lfx lfxVar = (lfx) obj;
                lfxVar.getClass();
                return lfxVar.b;
            case 21:
                tex texVar = (tex) obj;
                texVar.getClass();
                return u.j(texVar.b.b(), " (", texVar.a.getLabel(), ")");
            case 22:
                ImageStretches imageStretches = (ImageStretches) obj;
                imageStretches.getClass();
                return imageStretches.getFirst() + "-" + imageStretches.getSecond();
            case 23:
                ImageStretches imageStretches2 = (ImageStretches) obj;
                imageStretches2.getClass();
                return imageStretches2.getFirst() + "-" + imageStretches2.getSecond();
            case 24:
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                List list = (List) obj;
                list.getClass();
                return new n56(list.size(), list);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                dgh[] dghVarArr = jiv.a;
                liv livVar = hiv.m;
                dgh dghVar = jiv.a[5];
                ((miv) obj).d(livVar, Boolean.TRUE);
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                ((miv) obj).getClass();
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return Unit.a;
            default:
                return Float.valueOf(((Float) obj).floatValue() * 0.7f);
        }
    }
}
