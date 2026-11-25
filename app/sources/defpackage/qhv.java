package defpackage;

import com.qazaqtour.shared.offline.ui.smartdownloads.SmartDownloadActivity;
import io.ktor.server.application.ApplicationCall;
import io.ktor.server.application.PluginBuilder;
import io.ktor.server.engine.ShutDownUrl;
import io.ktor.server.http.content.SPAConfig;
import io.ktor.server.http.content.SinglePageApplicationKt;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.sequences.Sequence;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class qhv implements Function1 {
    public final /* synthetic */ byte b;

    public /* synthetic */ qhv(byte b) {
        this.b = b;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.b) {
            case 0:
                return Unit.a;
            case 1:
                y.a("SelfReviewsViewModel", "loading reviews");
                return Unit.a;
            case 2:
                List list = (List) obj;
                list.getClass();
                return new Pair(list, syr.toRatingsBreakdown(list));
            case 3:
                ((iy5) obj).getClass();
                return Unit.a;
            case 4:
                ((iy5) obj).getClass();
                return Unit.a;
            case 5:
                Sequence sequence = (Sequence) obj;
                sequence.getClass();
                return sequence.iterator();
            case 6:
                return obj;
            case 7:
                Iterable iterable = (Iterable) obj;
                iterable.getClass();
                return iterable.iterator();
            case 8:
                z8h z8hVar = (z8h) obj;
                z8hVar.getClass();
                z8hVar.e = true;
                z8hVar.a = true;
                return Unit.a;
            case 9:
                s0k s0kVar = (s0k) obj;
                s0kVar.getClass();
                long jH = s0kVar.h();
                int iC = s0kVar.c();
                return u.p(yjx.n(jH, "(", ", ", iC), ", ", s0kVar.b());
            case 10:
                s0k s0kVar2 = (s0k) obj;
                s0kVar2.getClass();
                long jH2 = s0kVar2.h();
                int iC2 = s0kVar2.c();
                return u.p(yjx.n(jH2, "(", ", ", iC2), ", ", s0kVar2.b());
            case 11:
                return Integer.valueOf(((Integer) obj).intValue() / 2);
            case 12:
                return Integer.valueOf(((Integer) obj).intValue() / 2);
            case 13:
                ((Integer) obj).getClass();
                return Boolean.TRUE;
            case 14:
                ((vyv) obj).getClass();
                return Unit.a;
            case 15:
                ((String) obj).getClass();
                return Unit.a;
            case 16:
                a5w a5wVar = (a5w) obj;
                a5wVar.getClass();
                return a5wVar.a;
            case 17:
                return Unit.a;
            case 18:
                s6w s6wVar = (s6w) obj;
                s6wVar.getClass();
                s6wVar.a(f7w.Hidden);
                return Unit.a;
            case 19:
                ((s6w) obj).getClass();
                return Float.valueOf(1.0f);
            case 20:
                return Float.valueOf(((Float) obj).floatValue() * 0.15f);
            case 21:
                ((f7w) obj).getClass();
                return Boolean.TRUE;
            case 22:
                return Unit.a;
            case 23:
                return ShutDownUrl.ApplicationCallPlugin$lambda$0((PluginBuilder) obj);
            case 24:
                return Integer.valueOf(ShutDownUrl.Config.exitCodeSupplier$lambda$0((ApplicationCall) obj));
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return SinglePageApplicationKt.singlePageApplication$lambda$0((SPAConfig) obj);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                ((pr4) obj).getClass();
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                ((Float) obj).getClass();
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                int i = SmartDownloadActivity.e;
                ((llw) obj).getClass();
                return Unit.a;
            default:
                rdt rdtVar = (rdt) obj;
                rdtVar.getClass();
                rdtVar.r(180.0f);
                return Unit.a;
        }
    }
}
