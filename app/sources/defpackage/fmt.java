package defpackage;

import com.alltrails.alltrails.ui.saved.SavedActivity;
import io.ktor.client.plugins.api.ClientPluginBuilder;
import io.ktor.client.plugins.sse.SSEKt;
import io.ktor.server.routing.Route;
import io.ktor.server.routing.RoutingPath;
import io.ktor.server.routing.RoutingPathSegment;
import io.ktor.server.routing.RoutingResolveResult;
import io.ktor.server.routing.RoutingResolveTrace;
import io.ktor.server.routing.RoutingRoot;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class fmt implements Function1 {
    public final /* synthetic */ byte b;

    public /* synthetic */ fmt(kqt kqtVar) {
        this.b = (byte) 1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b;
        switch (this.b) {
            case 0:
                ggz ggzVar = (ggz) obj;
                ggzVar.getClass();
                String name = ggzVar.getName();
                name.getClass();
                return name;
            case 1:
                Throwable th = (Throwable) obj;
                th.getClass();
                mqt.g.getClass();
                y.b(lqt.b, "Error iterating ids to retrieve", th);
                return Unit.a;
            case 2:
                Iterator it = ((k520) obj).getReviews().iterator();
                while (it.hasNext()) {
                    tht.a((fet) it.next());
                }
                return Unit.a;
            case 3:
                Iterator it2 = ((k520) obj).getReviews().iterator();
                while (it2.hasNext()) {
                    tht.a((fet) it2.next());
                }
                return Unit.a;
            case 4:
                ws10 ws10Var = (ws10) obj;
                ws10Var.getClass();
                return Long.valueOf(ws10Var.p());
            case 5:
                ((ufu) obj).getClass();
                return Unit.a;
            case 6:
                z8h z8hVar = (z8h) obj;
                z8hVar.getClass();
                z8hVar.c = true;
                return Unit.a;
            case 7:
                return Route.DefaultImpls.install$lambda$0(obj);
            case 8:
                ((fhm) obj).getClass();
                return Unit.a;
            case 9:
                v5u v5uVar = (v5u) obj;
                v5uVar.getClass();
                s5u s5uVar = v5uVar instanceof s5u ? (s5u) v5uVar : null;
                return (s5uVar != null ? s5uVar.a : null) instanceof dxt ? tos.a.b(dxt.class) : v5uVar;
            case 10:
                return RoutingPath.toString$lambda$0((RoutingPathSegment) obj);
            case 11:
                return RoutingResolveTrace.buildText$lambda$4$lambda$3$lambda$2((RoutingResolveResult.Success) obj);
            case 12:
                return RoutingResolveTrace.buildText$lambda$4$lambda$3((List) obj);
            case 13:
                return RoutingRoot.addDefaultTracing$lambda$0((RoutingResolveTrace) obj);
            case 14:
                Throwable th2 = (Throwable) obj;
                th2.getClass();
                y.b("TrackRecorder", "Error logging recorder paused on launch", th2);
                return Unit.a;
            case 15:
                mfu mfuVar = (mfu) obj;
                mfuVar.getClass();
                return mfuVar.a();
            case 16:
                return SSEKt.SSE$lambda$0((ClientPluginBuilder) obj);
            case 17:
                return Boolean.valueOf(((Integer) obj).intValue() == 0);
            case 18:
                miv mivVar = (miv) obj;
                mivVar.getClass();
                kiv.a(mivVar);
                return Unit.a;
            case 19:
                ((miv) obj).getClass();
                return Unit.a;
            case 20:
                miv mivVar2 = (miv) obj;
                mivVar2.getClass();
                jiv.f(mivVar2, new ez4(0));
                return Unit.a;
            case 21:
                m0i m0iVar = (m0i) obj;
                m0iVar.getClass();
                m0i.e(m0iVar, null, null, zi3.e, 3);
                return Unit.a;
            case 22:
                zs00 zs00Var = (zs00) obj;
                int i = SavedActivity.y1;
                zs00Var.getClass();
                v810 v810Var = zs00Var.a;
                if (v810Var == null) {
                    b = -1;
                } else if (v810Var instanceof yu4) {
                    b = 0;
                } else if (v810Var instanceof xu4) {
                    b = 1;
                } else if (v810Var instanceof ucp) {
                    b = 2;
                } else {
                    b = v810Var instanceof x02 ? (byte) 3 : (byte) -2;
                }
                return Boolean.valueOf(b == 0 || b == 1 || b == 2 || b == 3);
            case 23:
                miv mivVar3 = (miv) obj;
                mivVar3.getClass();
                kiv.a(mivVar3);
                return Unit.a;
            case 24:
                you youVar = (you) obj;
                youVar.getClass();
                return youVar.a.toString();
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return Long.valueOf(StringsKt.T((String) obj) ? 0L : 300L);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                ((Integer) obj).getClass();
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                ((Integer) obj).getClass();
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                List list = (List) obj;
                list.getClass();
                return new whl((egh) CollectionsKt.U(list), (byte) 0);
            default:
                List list2 = (List) obj;
                list2.getClass();
                return new whl((egh) CollectionsKt.U(list2), (byte) 1);
        }
    }

    public /* synthetic */ fmt(byte b) {
        this.b = b;
    }
}
