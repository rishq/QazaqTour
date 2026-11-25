package defpackage;

import android.graphics.Bitmap;
import android.view.View;
import com.qazaqtour.qazaqtour.R;
import com.mapbox.geojson.Point;
import io.ktor.client.plugins.sse.BuildersKt;
import io.ktor.client.plugins.sse.SSEConfig;
import io.ktor.client.plugins.websocket.WebSockets;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.http.CodecsKt;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class qq implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Function1 c;

    public /* synthetic */ qq(Function1 function1, byte b) {
        this.b = b;
        this.c = function1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        Function1 function1 = this.c;
        switch (b) {
            case 0:
                xr xrVar = (xr) obj;
                xrVar.getClass();
                gh5 gh5Var = d0f.b;
                xrVar.d(f8v.Hidden, l9v.a, gh5Var);
                function1.invoke(xrVar);
                return Unit.a;
            case 1:
                m0i m0iVar = (m0i) obj;
                m0iVar.getClass();
                List listM0 = CollectionsKt.M0(new IntRange(1, 10, 1));
                m0iVar.f(listM0.size(), null, new sk(listM0, (byte) 2), new gh5(true, 802480018, new tk(listM0, function1, (byte) 1)));
                return Unit.a;
            case 2:
                Set set = (Set) obj;
                set.getClass();
                function1.invoke(new fa0(set));
                return Unit.a;
            case 3:
                function1.invoke(new h01(((Boolean) obj).booleanValue()));
                return Unit.a;
            case 4:
                Object tag = ((View) obj).getTag(R.id.binding_reference);
                tag.getClass();
                function1.invoke((dj20) tag);
                return Unit.a;
            case 5:
                Object tag2 = ((View) obj).getTag(R.id.binding_reference);
                tag2.getClass();
                function1.invoke((dj20) tag2);
                return Unit.a;
            case 6:
                lrq lrqVar = (lrq) obj;
                lrqVar.getClass();
                Boolean bool = (Boolean) function1.invoke(tsi.Q((Point) lrqVar.c));
                bool.getClass();
                return bool;
            case 7:
                lrq lrqVar2 = (lrq) obj;
                lrqVar2.getClass();
                function1.invoke(tsi.Q((Point) lrqVar2.c));
                return Unit.a;
            case 8:
                lrq lrqVar3 = (lrq) obj;
                lrqVar3.getClass();
                function1.invoke(tsi.Q((Point) lrqVar3.c));
                return Unit.a;
            case 9:
                Bitmap bitmap = (Bitmap) obj;
                if (bitmap != null) {
                    function1.invoke(new wt1(bitmap));
                }
                return Unit.a;
            case 10:
                guh guhVar = (guh) obj;
                guhVar.getClass();
                function1.invoke(Integer.valueOf((int) (guhVar.g() & 4294967295L)));
                return Unit.a;
            case 11:
                String str = (String) obj;
                str.getClass();
                function1.invoke(new kf2(str));
                return Unit.a;
            case 12:
                return BuildersKt.SSE$lambda$0(function1, (SSEConfig) obj);
            case 13:
                return io.ktor.client.plugins.websocket.BuildersKt.WebSockets$lambda$0(function1, (WebSockets.Config) obj);
            case 14:
                return io.ktor.client.plugins.websocket.BuildersKt.wss$lambda$16(function1, (HttpRequestBuilder) obj);
            case 15:
                return Boolean.valueOf(CodecsKt.forEach$lambda$11(function1, (em3) obj));
            case 16:
                qlo qloVar = (qlo) obj;
                qloVar.getClass();
                function1.invoke(new vjz(qloVar));
                return Unit.a;
            case 17:
                gdt gdtVar = (gdt) obj;
                gdtVar.getClass();
                function1.invoke(new sjz(gdtVar));
                return Unit.a;
            case 18:
                gdt gdtVar2 = (gdt) obj;
                gdtVar2.getClass();
                function1.invoke(new pjz(gdtVar2));
                return Unit.a;
            case 19:
                String str2 = (String) obj;
                str2.getClass();
                function1.invoke(new os6(str2));
                return Unit.a;
            case 20:
                String str3 = (String) obj;
                str3.getClass();
                function1.invoke(new ls6(str3));
                return Unit.a;
            case 21:
                ((s6w) obj).getClass();
                function1.invoke(ks6.a);
                return Unit.a;
            case 22:
                function1.invoke(new w37(((Boolean) obj).booleanValue()));
                return Unit.a;
            case 23:
                function1.invoke(new rok(((fp9) obj).b));
                return Unit.a;
            case 24:
                function1.invoke(new rok(((fp9) obj).b));
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                function1.invoke(new rok(((fp9) obj).b));
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                function1.invoke(new rok(((fp9) obj).b));
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                function1.invoke(Integer.valueOf((int) (((uug) obj).a & 4294967295L)));
                return Unit.a;
            default:
                return new ci9((di9) obj, function1);
        }
    }
}
