package defpackage;

import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.hiketogether.HikeTogetherEventActivity;
import com.qazaqtour.qazaqtour.ui.homepage.HomepageActivity;
import com.qazaqtour.model.MapIdentifier;
import com.mapbox.bindgen.Value;
import io.ktor.client.utils.HeadersKt;
import io.ktor.http.HeadersBuilder;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class bxe implements Function1 {
    public final /* synthetic */ byte b;

    public /* synthetic */ bxe(byte b) {
        this.b = b;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i;
        int i2;
        byte b;
        switch (this.b) {
            case 0:
                MapIdentifier mapIdentifier = (MapIdentifier) obj;
                mapIdentifier.getClass();
                return new tc5(mapIdentifier);
            case 1:
                synchronized (cqw.c) {
                    List list = cqw.i;
                    int size = list.size();
                    for (int i3 = 0; i3 < size; i3++) {
                        ((Function1) list.get(i3)).invoke(obj);
                    }
                }
                return Unit.a;
            case 2:
                return Integer.valueOf(-((Integer) obj).intValue());
            case 3:
                return Integer.valueOf(-((Integer) obj).intValue());
            case 4:
                return Float.valueOf(((Float) obj).floatValue() / 3.0f);
            case 5:
                ((twh) obj).getClass();
                return new d5f(pjf.m(twh.b));
            case 6:
                ((twh) obj).getClass();
                return new d5f(pjf.m(twh.b / 3));
            case 7:
                ((p5f) obj).getClass();
                return null;
            case 8:
                ((twh) obj).getClass();
                return new d5f(pjf.m(twh.b));
            case 9:
                xje xjeVar = (xje) obj;
                xjeVar.getClass();
                p9d p9dVar = p9d.GroundReportSortOrder;
                String key = p9dVar.getKey();
                String key2 = p9dVar.getKey();
                key2.getClass();
                b5c[] b5cVarArr = {new b5c(key2)};
                y4c y4cVar = new y4c("get");
                y4cVar.a(b5cVarArr[0]);
                b5c[] b5cVarArr2 = {y4cVar.c()};
                y4c y4cVar2 = new y4c("min");
                y4cVar2.a(b5cVarArr2[0]);
                r6c.c(xjeVar, new tr4(sjk.d(new Pair(key, y4cVar2.c()))), 16L, 14L, 4L);
                return Unit.a;
            case 10:
                cyx cyxVar = (cyx) obj;
                cyxVar.getClass();
                String key3 = p9d.Cluster.getKey();
                key3.getClass();
                b5c[] b5cVarArr3 = {new b5c(key3)};
                y4c y4cVar3 = new y4c("has");
                y4cVar3.a(b5cVarArr3[0]);
                b5c[] b5cVarArr4 = {y4cVar3.c()};
                y4c y4cVar4 = new y4c("!");
                y4cVar4.a(b5cVarArr4[0]);
                ((nqw) cyxVar.U0).setValue(new lyc((Value) y4cVar4.c()));
                ((nqw) cyxVar.R0).setValue(new ujj(11L));
                return Unit.a;
            case 11:
                to5 to5Var = (to5) obj;
                to5Var.getClass();
                return new b5c(d6e.m(to5Var.getAttributeUid(), "-cluster"));
            case 12:
                return Unit.a;
            case 13:
                return Unit.a;
            case 14:
                ((Integer) obj).getClass();
                return 100;
            case 15:
                zi8 zi8Var = (zi8) obj;
                zi8Var.c(jg3.c(zi8Var, "guides"), new dj8("guide_id"));
                cj8 cj8Var = new cj8("guides");
                fj8 fj8Var = fj8.a;
                zi8Var.c(cj8Var, fj8Var);
                zi8Var.d(new cj8("guides"), fj8Var);
                zi8Var.d(gj8.a, new cj8("guides"), fj8Var);
                return Unit.a;
            case 16:
                miv mivVar = (miv) obj;
                mivVar.getClass();
                jiv.o(mivVar);
                return Unit.a;
            case 17:
                miv mivVar2 = (miv) obj;
                mivVar2.getClass();
                jiv.p(mivVar2, -1.0f);
                return Unit.a;
            case 18:
                miv mivVar3 = (miv) obj;
                mivVar3.getClass();
                jiv.p(mivVar3, -1.0f);
                return Unit.a;
            case 19:
                return HeadersKt.buildHeaders$lambda$0((HeadersBuilder) obj);
            case 20:
                bmf bmfVar = (bmf) obj;
                bmfVar.getClass();
                int i4 = fmf.a[bmfVar.ordinal()];
                if (i4 == 1) {
                    i = R.string.heatmap_activity_all;
                } else if (i4 == 2) {
                    i = R.string.heatmap_activity_hiking_walking;
                } else if (i4 == 3) {
                    i = R.string.mountain_biking;
                } else if (i4 == 4) {
                    i = R.string.running;
                } else {
                    if (i4 != 5) {
                        k530.a();
                        return null;
                    }
                    i = R.string.heatmap_activity_cycling;
                }
                return new bpy(i);
            case 21:
                ymf ymfVar = (ymf) obj;
                ymfVar.getClass();
                int i5 = fmf.b[ymfVar.ordinal()];
                if (i5 == 1) {
                    i2 = R.string.heatmap_time_range_past_year;
                } else {
                    if (i5 != 2) {
                        k530.a();
                        return null;
                    }
                    i2 = R.string.heatmap_time_range_past_30_days;
                }
                return new bpy(i2);
            case 22:
                mfy mfyVar = (mfy) obj;
                mfyVar.getClass();
                mfyVar.c();
                mfyVar.d();
                mfyVar.f();
                mfyVar.a();
                mfyVar.e();
                return mfyVar;
            case 23:
                ((Integer) obj).getClass();
                return Unit.a;
            case 24:
                return Float.valueOf(((Float) obj).floatValue() / 2.0f);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                int i6 = HikeTogetherEventActivity.t;
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                zi8 zi8Var2 = (zi8) obj;
                zi8Var2.d(jg3.c(zi8Var2, "event"), new ej8("eventId"));
                zi8Var2.d(gj8.a, new cj8("event"), new ej8("eventId"));
                zi8Var2.c(new cj8("event"), new ej8("eventId"));
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                rsf rsfVar = (rsf) obj;
                rsfVar.getClass();
                return rsfVar.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                zi8 zi8Var3 = (zi8) obj;
                zi8Var3.c(jg3.c(zi8Var3, "screen"), new cj8("history"));
                cj8 cj8Var2 = new cj8("screen");
                cj8 cj8Var3 = new cj8("history");
                List listJ = iz4.j("recordings", "completed", "stats");
                listJ.getClass();
                zi8Var3.c(cj8Var2, cj8Var3, new hj8("location", listJ));
                return Unit.a;
            default:
                zs00 zs00Var = (zs00) obj;
                int i7 = HomepageActivity.O1;
                zs00Var.getClass();
                v810 v810Var = zs00Var.a;
                if (v810Var == null) {
                    b = -1;
                } else if (v810Var instanceof zu4) {
                    b = 0;
                } else if (v810Var instanceof ucp) {
                    b = 1;
                } else {
                    b = v810Var instanceof x02 ? (byte) 2 : (byte) -2;
                }
                return Boolean.valueOf(b == 0 || b == 1 || b == 2);
        }
    }
}
