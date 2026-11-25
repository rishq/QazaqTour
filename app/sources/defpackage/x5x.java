package defpackage;

import android.content.Context;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.map.layermenu.MapLayerMenuSheetFragment;
import com.alltrails.alltrails.worker.exception.InsufficientSpaceForDownloadException;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class x5x implements Function1 {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ x5x(cf7 cf7Var, String str, fdk fdkVar, String str2, long j) {
        this.d = cf7Var;
        this.e = str;
        this.f = fdkVar;
        this.g = str2;
        this.c = j;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String string;
        String string2;
        byte b = this.b;
        long j = this.c;
        Object obj2 = this.g;
        Object obj3 = this.f;
        Object obj4 = this.e;
        Object obj5 = this.d;
        switch (b) {
            case 0:
                z5x z5xVar = (z5x) obj5;
                rfy rfyVar = (rfy) obj4;
                Map map = (Map) obj2;
                ((ufy) obj).getClass();
                uc10 uc10Var = (uc10) z5xVar.n.getAndSet(c0f.h);
                uc10Var.getClass();
                int i = uc10Var.b;
                int i2 = uc10Var.a;
                obj3.getClass();
                sfy sfyVar = rfyVar.a;
                s7a s7aVar = sfyVar.a;
                if (s7aVar.c()) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap(map);
                    linkedHashMap.put("emb.state.new_value", obj3.toString());
                    if (i2 > 0) {
                        Integer numValueOf = Integer.valueOf(i2);
                        Set set = v6a.a;
                        linkedHashMap.put("emb.state.not_in_session", numValueOf.toString());
                    }
                    if (i > 0) {
                        Integer numValueOf2 = Integer.valueOf(i);
                        Set set2 = v6a.a;
                        linkedHashMap.put("emb.state.dropped_by_instrumentation", numValueOf2.toString());
                    }
                    Unit unit = Unit.a;
                    s7aVar.p("transition", Long.valueOf(j), sjk.m(linkedHashMap));
                    sfyVar.a("emb.state.transition_count", String.valueOf(rfyVar.b.incrementAndGet()));
                } else {
                    z5x.i(z5xVar.n, i2 + 1, i);
                }
                break;
            default:
                cf7 cf7Var = (cf7) obj5;
                Throwable th = (Throwable) obj;
                th.getClass();
                qdf qdfVar = (qdf) cf7Var.i;
                Long lValueOf = Long.valueOf(((fdk) obj3).e);
                String string3 = th.getClass().toString();
                string3.getClass();
                qdfVar.e((String) obj4, lValueOf, (String) obj2, string3, th.toString(), "TileLayerSelectorHelper", Long.valueOf(System.currentTimeMillis() - j));
                y.b((String) cf7Var.c, "Unable to download map layer", th);
                Context context = (Context) cf7Var.d;
                String string4 = context.getString(R.string.map_unable_to_download);
                string4.getClass();
                if (th instanceof InsufficientSpaceForDownloadException) {
                    InsufficientSpaceForDownloadException insufficientSpaceForDownloadException = (InsufficientSpaceForDownloadException) th;
                    es3 es3Var = new es3(insufficientSpaceForDownloadException.b);
                    double d = es3Var.c().a;
                    yze yzeVarB = es3Var.b();
                    if (d > 1000.0d) {
                        Locale locale = Locale.getDefault();
                        locale.getClass();
                        string = context.getString(R.string.size_in_gb, String.format(locale, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(yzeVarB.a)}, 1)));
                    } else {
                        Locale locale2 = Locale.getDefault();
                        locale2.getClass();
                        string = context.getString(R.string.size_in_mb, String.format(locale2, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1)));
                    }
                    string.getClass();
                    es3 es3Var2 = new es3(insufficientSpaceForDownloadException.c);
                    double d2 = es3Var2.c().a;
                    yze yzeVarB2 = es3Var2.b();
                    if (d2 > 1000.0d) {
                        Locale locale3 = Locale.getDefault();
                        locale3.getClass();
                        string2 = context.getString(R.string.size_in_gb, String.format(locale3, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(yzeVarB2.a)}, 1)));
                        string2.getClass();
                    } else {
                        Locale locale4 = Locale.getDefault();
                        locale4.getClass();
                        string2 = context.getString(R.string.size_in_mb, String.format(locale4, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(d2)}, 1)));
                        string2.getClass();
                    }
                    string4 = String.format("Unable to download this map layer.  The estimated space for this download would be %s but there is only %s available.", Arrays.copyOf(new Object[]{string2, string}, 2));
                }
                ((MapLayerMenuSheetFragment) cf7Var.g).i(string4);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ x5x(z5x z5xVar, rfy rfyVar, Object obj, long j, Map map) {
        this.d = z5xVar;
        this.e = rfyVar;
        this.f = obj;
        this.c = j;
        this.g = map;
    }
}
