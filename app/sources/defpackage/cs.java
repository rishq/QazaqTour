package defpackage;

import android.os.Build;
import android.os.Parcelable;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import com.alltrails.alltrails.R;
import io.ktor.sse.ServerSentEventKt;
import io.ktor.websocket.RawWebSocketCommonKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class cs implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ cs(int i, Object obj, byte b) {
        this.b = b;
        this.c = i;
        this.d = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        bpy bpyVar;
        x8g x8gVar;
        byte b = this.b;
        int i = this.c;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                ir9 ir9Var = (ir9) obj;
                ir9Var.getClass();
                for (Map.Entry entry : ((LinkedHashMap) obj2).entrySet()) {
                    ir9Var.a((f7w) entry.getKey(), i - ((Number) entry.getValue()).intValue());
                }
                return Unit.a;
            case 1:
                fy5 fy5Var = (fy5) obj2;
                ((gy5) obj).getClass();
                hy5 hy5Var = fy5Var.e;
                gy5 gy5Var = (gy5) fy5Var.d.d.b.getValue();
                hy5Var.getClass();
                gy5Var.getClass();
                return gy5.c(gy5Var, this.c, null, gsv.g, null, 10);
            case 2:
                return Boolean.valueOf(i == (((ggy) obj2).f.size() - 1) - ((Integer) obj).intValue());
            case 3:
                qy20 qy20Var = (qy20) obj;
                qy20Var.getClass();
                ArrayList<b58> arrayList = qy20Var.b;
                ((ne8) obj2).getClass();
                ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
                for (b58 b58Var : arrayList) {
                    switch (me8.a[b58Var.a.ordinal()]) {
                        case 1:
                            bpyVar = new bpy(R.string.trail_advanced_conditions_week_calendar_monday);
                            break;
                        case 2:
                            bpyVar = new bpy(R.string.trail_advanced_conditions_week_calendar_tuesday);
                            break;
                        case 3:
                            bpyVar = new bpy(R.string.trail_advanced_conditions_week_calendar_wednesday);
                            break;
                        case 4:
                            bpyVar = new bpy(R.string.trail_advanced_conditions_week_calendar_thursday);
                            break;
                        case 5:
                            bpyVar = new bpy(R.string.trail_advanced_conditions_week_calendar_friday);
                            break;
                        case 6:
                            bpyVar = new bpy(R.string.trail_advanced_conditions_week_calendar_saturday);
                            break;
                        case 7:
                            bpyVar = new bpy(R.string.trail_advanced_conditions_week_calendar_sunday);
                            break;
                        default:
                            k530.a();
                            return null;
                    }
                    y8g y8gVar = (y8g) ky20.a.get(Integer.valueOf(b58Var.b));
                    if (y8gVar == null || (x8gVar = y8gVar.b) == null) {
                        mx8 mx8Var = mx8.a;
                        x8gVar = hx8.x;
                    }
                    arrayList2.add(new je8(bpyVar, x8gVar, false));
                }
                return new ke8(i, isg.c0(arrayList2));
            case 4:
                uhl uhlVar = (uhl) obj2;
                String str = (String) obj;
                str.getClass();
                ArrayList arrayListO0 = CollectionsKt.O0((List) uhlVar.getValue());
                arrayListO0.set(i, wf8.a((wf8) arrayListO0.get(i), StringsKt.r0(str).toString(), 0L, false, false, 30));
                uhlVar.setValue(CollectionsKt.M0(arrayListO0));
                return Unit.a;
            case 5:
                y4c y4cVar = (y4c) obj;
                y4cVar.getClass();
                y4cVar.e(((String) obj2) + i);
                y4cVar.j(false);
                return Unit.a;
            case 6:
                t5g t5gVar = (t5g) obj2;
                ggl gglVar = (ggl) obj;
                gglVar.getClass();
                long jD = t5gVar.c.d();
                gta gtaVar = (1 > i || i >= 400) ? gta.c : null;
                String str2 = gglVar.b;
                String str3 = gglVar.a;
                bqj bqjVar = new bqj();
                bqjVar.put("url.full", str2);
                bqjVar.put("http.request.method", str3);
                bqjVar.put("http.response.status_code", a3j.L(i));
                bqjVar.put("user_agent.name", "HttpURLConnection");
                bqjVar.put("user_agent.version", String.valueOf(Build.VERSION.SDK_INT));
                Map mapB = bqjVar.b();
                e4a e4aVar = e4a.c;
                ufy ufyVar = t5gVar.d;
                String str4 = str3 + ServerSentEventKt.SPACE + t5gVar.j.invoke();
                AtomicLong atomicLong = t5gVar.k;
                long j = atomicLong.get() == -1 ? t5gVar.g : atomicLong.get();
                ajv ajvVar = e4aVar.b;
                if (ajvVar != ajv.DEFAULT) {
                    mapB = sjk.i(mapB, new Pair("emb.private.send_mode", ajvVar.name()));
                }
                zti.K(ufyVar, str4, j, jD, gtaVar, null, e4aVar, mapB, null, 720);
                return Unit.a;
            case 7:
                xzh xzhVar = (xzh) obj;
                go8 go8Var = ((ywh) obj2).a;
                wpw wpwVarV = eo1.v();
                eo1.H(wpwVarV, eo1.C(wpwVarV), wpwVarV != null ? wpwVarV.e() : null);
                go8Var.getClass();
                int i2 = xzhVar.a;
                if (i2 == -1) {
                    i2 = 2;
                }
                for (int i3 = 0; i3 < i2; i3++) {
                    xzhVar.a(i + i3);
                }
                return Unit.a;
            case 8:
                guh guhVar = (guh) obj;
                guhVar.getClass();
                ((hqw) obj2).h(((int) (guhVar.g() & 4294967295L)) + i);
                return Unit.a;
            case 9:
                return RawWebSocketCommonKt.mask$lambda$2(i, (ssw) obj2, (byte[]) obj);
            case 10:
                guh guhVar2 = (guh) obj;
                guhVar2.getClass();
                ((sqw) obj2).put(Integer.valueOf(i), Integer.valueOf((int) (4294967295L & guhVar2.g())));
                return Unit.a;
            case 11:
                List list = (List) obj;
                Parcelable.Creator<SnapshotStateList<Object>> creator = SnapshotStateList.CREATOR;
                return Boolean.valueOf(list.addAll(i, (Collection) obj2));
            default:
                ((w5z) obj2).e.g(Integer.valueOf(i));
                return Unit.a;
        }
    }

    public /* synthetic */ cs(Object obj, int i, byte b) {
        this.b = b;
        this.d = obj;
        this.c = i;
    }
}
