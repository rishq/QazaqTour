package defpackage;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.alltrails.alltrails.ui.sharing.BaseShareFragment;
import io.ktor.client.plugins.BodyProgressKt;
import io.ktor.client.plugins.api.ClientPluginBuilder;
import io.ktor.client.request.BuildersJvmKt;
import io.ktor.client.request.HttpRequestBuilder;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class y92 implements Function1 {
    public final /* synthetic */ byte b;

    public /* synthetic */ y92(byte b) {
        this.b = b;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String str = "BaseShareFragment";
        char c = 1;
        switch (this.b) {
            case 0:
                return Unit.a;
            case 1:
                return Unit.a;
            case 2:
                return Unit.a;
            case 3:
                ((sqr) obj).getClass();
                return Unit.a;
            case 4:
                List list = (List) obj;
                list.getClass();
                return CollectionsKt.B0(CollectionsKt.B0(list, new gp6((byte) 18)), new gp6((byte) 19));
            case 5:
                List list2 = (List) obj;
                list2.getClass();
                List<ggz> list3 = list2;
                ArrayList arrayList = new ArrayList(jz4.q(10, list3));
                for (ggz ggzVar : list3) {
                    ggz ggzVar2 = new ggz(ggzVar);
                    String name = ggzVar.getName();
                    name.getClass();
                    Locale locale = Locale.getDefault();
                    locale.getClass();
                    ggzVar2.setName(c.h(name, locale));
                    arrayList.add(ggzVar2);
                }
                return arrayList;
            case 6:
                z8h z8hVar = (z8h) obj;
                z8hVar.getClass();
                z8hVar.c = true;
                return Unit.a;
            case 7:
                miv mivVar = (miv) obj;
                mivVar.getClass();
                dgh[] dghVarArr = jiv.a;
                liv livVar = hiv.p;
                Unit unit = Unit.a;
                mivVar.d(livVar, unit);
                return unit;
            case 8:
                miv mivVar2 = (miv) obj;
                mivVar2.getClass();
                jiv.p(mivVar2, 1.0f);
                return Unit.a;
            case 9:
                ((idq) obj).getClass();
                return Unit.a;
            case 10:
                Throwable th = (Throwable) obj;
                dgh[] dghVarArr2 = BaseShareFragment.r;
                th.getClass();
                y.i("BaseShareFragment", "Unable to load map overlay", th);
                return Unit.a;
            case 11:
                Throwable th2 = (Throwable) obj;
                dgh[] dghVarArr3 = BaseShareFragment.r;
                th2.getClass();
                new pnk(str, "Error finding network availability", c == true ? 1 : 0).accept(th2);
                return Unit.a;
            case 12:
                return Unit.a;
            case 13:
                Long l = (Long) obj;
                l.longValue();
                return l;
            case 14:
                an20 an20Var = (an20) obj;
                an20Var.getClass();
                return Boolean.valueOf(an20Var.b);
            case 15:
                ((miv) obj).getClass();
                return Unit.a;
            case 16:
                return BodyProgressKt.BodyProgress$lambda$0((ClientPluginBuilder) obj);
            case 17:
                ((dvh) obj).a();
                return Unit.a;
            case 18:
                e6l e6lVar = (e6l) obj;
                e6lVar.getClass();
                return Boolean.valueOf(e6lVar != e6l.HalfExpanded);
            case 19:
                q2q q2qVar = (q2q) obj;
                bx9 bx9Var = AndroidCompositionLocals_androidKt.b;
                q2qVar.getClass();
                if (((Context) hzg.N(q2qVar, bx9Var)).getPackageManager().hasSystemFeature("android.software.leanback")) {
                    return tl3.b;
                }
                rl3.a.getClass();
                return ql3.c;
            case 20:
                return BuildersJvmKt.prepareOptions$lambda$26((HttpRequestBuilder) obj);
            case 21:
                return BuildersJvmKt.delete$lambda$14((HttpRequestBuilder) obj);
            case 22:
                return BuildersJvmKt.preparePost$lambda$20((HttpRequestBuilder) obj);
            case 23:
                return BuildersJvmKt.preparePut$lambda$22((HttpRequestBuilder) obj);
            case 24:
                return BuildersJvmKt.prepareDelete$lambda$30((HttpRequestBuilder) obj);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return BuildersJvmKt.put$lambda$6((HttpRequestBuilder) obj);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return BuildersJvmKt.prepareGet$lambda$18((HttpRequestBuilder) obj);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return BuildersJvmKt.preparePatch$lambda$24((HttpRequestBuilder) obj);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return BuildersJvmKt.request$lambda$0((HttpRequestBuilder) obj);
            default:
                return BuildersJvmKt.options$lambda$10((HttpRequestBuilder) obj);
        }
    }
}
