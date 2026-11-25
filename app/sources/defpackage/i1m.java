package defpackage;

import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.qazaqtour.qazaqtour.ui.navigator.NavigatorActivity;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class i1m implements Function1 {
    public final /* synthetic */ byte b;

    public /* synthetic */ i1m(byte b) {
        this.b = b;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean z = false;
        switch (this.b) {
            case 0:
                b40 b40Var = (b40) obj;
                if (b40Var != null) {
                    return Long.valueOf(b40Var.getLocalId());
                }
                return null;
            case 1:
                ((fhm) obj).getClass();
                return Unit.a;
            case 2:
                laz lazVar = (laz) obj;
                int i = NavigatorActivity.K;
                lazVar.getClass();
                tfj.b(lazVar.d, "NavigatorActivity", "onCreate", null, 12);
                return Unit.a;
            case 3:
                ((qc1) obj).getClass();
                return ipa.b;
            case 4:
                ((qc1) obj).getClass();
                return w1b.b;
            case 5:
                ((qc1) obj).getClass();
                return ipa.b;
            case 6:
                ((qc1) obj).getClass();
                return w1b.b;
            case 7:
                ((fhm) obj).getClass();
                return Unit.a;
            case 8:
                b40 b40Var2 = (b40) obj;
                b40Var2.getClass();
                return new Pair(Long.valueOf(b40Var2.getRemoteId()), Long.valueOf(b40Var2.getLocalId()));
            case 9:
                ((fhm) obj).getClass();
                return Unit.a;
            case 10:
                b40 b40Var3 = (b40) obj;
                return new Pair(Long.valueOf(b40Var3.getRemoteId()), Long.valueOf(b40Var3.getLocalId()));
            case 11:
                FrameLayout frameLayout = (FrameLayout) obj;
                frameLayout.getClass();
                ViewParent parent = frameLayout.getParent();
                ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                if (viewGroup != null) {
                    viewGroup.removeView(frameLayout);
                }
                return Unit.a;
            case 12:
                ((fhm) obj).getClass();
                return Unit.a;
            case 13:
                qlo qloVar = (qlo) obj;
                qloVar.getClass();
                return qloVar.name();
            case 14:
                ((x8k) obj).getClass();
                return Unit.a;
            case 15:
                ((vie) obj).getClass();
                return Boolean.FALSE;
            case 16:
                tom tomVar = (tom) obj;
                tomVar.getClass();
                return Boolean.valueOf(tomVar.getAnalyticsSection() == et9.DeviceConnections || tomVar.getAnalyticsSection() == et9.DeviceConnectionCoros || tomVar.getAnalyticsSection() == et9.DeviceConnectionGarmin);
            case 17:
                kol kolVar = (kol) obj;
                kolVar.getClass();
                return new nnl(kolVar, j62.d);
            case 18:
                h0k h0kVar = (h0k) obj;
                h0kVar.getClass();
                if ((h0kVar instanceof h0k) && !h0kVar.a.contains(qlo.PhotosOverlay)) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 19:
                b40 b40Var4 = (b40) obj;
                return new tz00(Long.valueOf(b40Var4.getRemoteId()), Long.valueOf(b40Var4.getLocalId()), CollectionsKt.M0(b40Var4.getRoutes()));
            case 20:
                vje vjeVar = (vje) obj;
                vjeVar.getClass();
                skr skrVar = new skr("cluster", uny.e(Boolean.TRUE));
                HashMap map = vjeVar.b;
                map.put("cluster", skrVar);
                map.put("clusterRadius", new skr("clusterRadius", uny.e(30L)));
                map.put("clusterMaxZoom", new skr("clusterMaxZoom", uny.e(12L)));
                return Unit.a;
            case 21:
                ((tak) obj).getClass();
                return true;
            case 22:
                gym gymVar = (gym) obj;
                gymVar.getClass();
                return Boolean.valueOf(!gymVar.a.a.c());
            case 23:
                qtg qtgVar = (qtg) obj;
                qtgVar.getClass();
                return Boolean.valueOf(((zs5) qtgVar.a).j.c.isNetworkConnectivityCaptureEnabled());
            case 24:
                String str = (String) obj;
                str.getClass();
                return "\"" + str + "\"";
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                ca6 ca6Var = ((t1n) obj).a;
                if (ca6Var != null) {
                    ca6Var.invoke();
                }
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                wxw wxwVar = (wxw) obj;
                wxwVar.getClass();
                return ir5.r(wxwVar);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                q6u q6uVar = (q6u) obj;
                q6uVar.getClass();
                List<p6u> list = q6uVar.a;
                int i2 = 10;
                ArrayList arrayList = new ArrayList(jz4.q(10, list));
                for (p6u p6uVar : list) {
                    String str2 = p6uVar.a;
                    String str3 = p6uVar.b;
                    String str4 = p6uVar.c;
                    Integer num = p6uVar.d;
                    Integer num2 = p6uVar.e;
                    Double d = p6uVar.f;
                    Double d2 = p6uVar.g;
                    List list2 = p6uVar.h;
                    ArrayList<l6u> arrayList2 = new ArrayList();
                    for (Object obj2 : list2) {
                        if (!StringsKt.T(((l6u) obj2).b)) {
                            arrayList2.add(obj2);
                        }
                    }
                    ArrayList arrayList3 = new ArrayList(jz4.q(i2, arrayList2));
                    for (l6u l6uVar : arrayList2) {
                        String str5 = l6uVar.a;
                        Locale locale = Locale.US;
                        locale.getClass();
                        String lowerCase = str5.toLowerCase(locale);
                        lowerCase.getClass();
                        arrayList3.add(new sbv(lowerCase.equals("info") ? rbv.Info : rbv.Warning, l6uVar.b));
                    }
                    arrayList.add(new z5u(str2, str3, str4, num, num2, d, d2, arrayList3));
                    i2 = 10;
                }
                wxw wxwVar2 = q6uVar.b;
                return new a6u(arrayList, wxwVar2 != null ? ir5.r(wxwVar2) : null);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                n2n n2nVar = (n2n) obj;
                if (n2nVar != null) {
                    if (n2nVar instanceof m2n) {
                        return new f6u(((m2n) n2nVar).a);
                    }
                    if (n2nVar instanceof l2n) {
                        return new g6u((a6u) ((l2n) n2nVar).a);
                    }
                }
                k530.a();
                return null;
            default:
                n2n n2nVar2 = (n2n) obj;
                if (n2nVar2 != null) {
                    if (n2nVar2 instanceof m2n) {
                        return new oxw(((m2n) n2nVar2).a);
                    }
                    if (n2nVar2 instanceof l2n) {
                        return new pxw(((xxw) ((l2n) n2nVar2).a).a);
                    }
                }
                k530.a();
                return null;
        }
    }

    public /* synthetic */ i1m(ir5 ir5Var, byte b) {
        this.b = b;
    }
}
