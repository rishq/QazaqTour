package defpackage;

import com.alltrails.debug.drawer.toolboxes.experiments.ExperimentType;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.regex.Pattern;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import okhttp3.OkHttpClient;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class g4b implements Function0 {
    public final /* synthetic */ byte b;

    public /* synthetic */ g4b(byte b) {
        this.b = b;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.b) {
            case 0:
                return Unit.a;
            case 1:
                return new a52(adw.a, (byte) 0);
            case 2:
                return new ydi(gdx.a, sug.a);
            case 3:
                return new a52(z4b.a, (byte) 0);
            case 4:
                t9h t9hVarL = al6.L(u8h.d, new b7a((byte) 12));
                t2o t2oVar = new t2o();
                g5b g5bVar = new g5b();
                ArrayList arrayList = t2oVar.c;
                arrayList.add(g5bVar);
                arrayList.add(new t4g());
                OkHttpClient okHttpClientB = t2oVar.b();
                m930 m930Var = new m930((byte) 10);
                Pattern pattern = usk.e;
                ((ArrayList) m930Var.d).add(v5g.F(t9hVarL, eo1.s("application/json; charset=UTF8")));
                m930Var.d("https://experiment.amplitude.com/api/1/");
                m930Var.b = okHttpClientB;
                return m930Var.e();
            case 5:
                nn3.Companion.getClass();
                return mn3.a() == nn3.Prod ? new j5b() : (i5b) ((yct) h5b.b.getValue()).b(i5b.class);
            case 6:
                ExperimentType[] experimentTypeArrValues = ExperimentType.values();
                experimentTypeArrValues.getClass();
                return new esa("com.alltrails.debug.drawer.toolboxes.experiments.ExperimentType", experimentTypeArrValues);
            case 7:
                return new mgn("com.alltrails.debug.drawer.toolboxes.experiments.ExperimentsToolboxDestination.Root", s6b.INSTANCE, new Annotation[0]);
            case 8:
                return Unit.a;
            case 9:
                return Unit.a;
            case 10:
                return Unit.a;
            case 11:
                return Unit.a;
            case 12:
                return Unit.a;
            case 13:
                return Unit.a;
            case 14:
                uos uosVar = tos.a;
                return new v1v("com.alltrails.infra.deeplink.navtypes.ExploreNavigation", uosVar.b(vib.class), new ceh[]{uosVar.b(kib.class), uosVar.b(lib.class), uosVar.b(oib.class), uosVar.b(rib.class), uosVar.b(uib.class)}, new egh[]{new mgn("com.alltrails.infra.deeplink.navtypes.ExploreNavigation.Default", kib.INSTANCE, new Annotation[0]), new mgn("com.alltrails.infra.deeplink.navtypes.ExploreNavigation.Filters", lib.INSTANCE, new Annotation[0]), mib.a, pib.a, sib.a}, new Annotation[0]);
            case 15:
                return new mgn("com.alltrails.infra.deeplink.navtypes.ExploreNavigation.Default", kib.INSTANCE, new Annotation[0]);
            case 16:
                return new mgn("com.alltrails.infra.deeplink.navtypes.ExploreNavigation.Filters", lib.INSTANCE, new Annotation[0]);
            case 17:
                return new mgn("com.alltrails.feature.offline.explore.ui.ExploreOfflineDestination.Body", cjb.INSTANCE, new Annotation[0]);
            case 18:
                return new mgn("com.alltrails.feature.offline.explore.ui.ExploreOfflineDestination.Settings", ejb.INSTANCE, new Annotation[0]);
            case 19:
                return new mgn("com.alltrails.feature.offline.explore.ui.ExploreOfflineDestination.SmartDownloads", fjb.INSTANCE, new Annotation[0]);
            case 20:
                return Unit.a;
            case 21:
                return Unit.a;
            case 22:
                return Unit.a;
            case 23:
                return new a52(gdx.a, (byte) 0);
            case 24:
                return new a52(gdx.a, (byte) 0);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return new a52(gdx.a, (byte) 0);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return new a52(gdx.a, (byte) 0);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return new a52(kyb.a, (byte) 0);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return new a52(gyb.a, (byte) 0);
            default:
                return new a52(gdx.a, (byte) 0);
        }
    }
}
