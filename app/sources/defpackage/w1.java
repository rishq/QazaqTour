package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.view.View;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentContainerView;
import androidx.fragment.app.a;
import androidx.fragment.app.q;
import androidx.fragment.app.y;
import ch.qos.logback.core.net.SyslogConstants;
import com.alltrails.alltrails.BasePhotoUploadFragment;
import com.alltrails.alltrails.R;
import com.alltrails.invalid.localmunity.feed.review.AddOrEditReviewBottomSheet;
import com.alltrails.alltrails.ui.areas.AreaTrailListActivity;
import com.alltrails.alltrails.ui.map.util.MapDisplayFragment;
import com.alltrails.alltrails.ui.photo.BasePhotoFragment;
import com.alltrails.bannertoolbar.BannerToolbar;
import com.alltrails.tagcloud.TagCloud;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.google.gson.Gson;
import io.ktor.http.cio.CIOHeaders;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class w1 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ w1(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Object value;
        List list;
        byte b = this.b;
        boolean z = true;
        Object[] objArr = 0;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                return obj == ((x1) obj2) ? "(this Collection)" : String.valueOf(obj);
            case 1:
                jah jahVar = (jah) obj2;
                k9h k9hVar = (k9h) obj;
                k9hVar.getClass();
                jahVar.P(k9hVar, (String) CollectionsKt.d0(jahVar.a));
                return Unit.a;
            case 2:
                b4 b4Var = (b4) obj2;
                Map.Entry entry = (Map.Entry) obj;
                x3 x3Var = b4.d;
                entry.getClass();
                Object key = entry.getKey();
                StringBuilder sb = new StringBuilder(key == b4Var ? "(this Map)" : String.valueOf(key));
                sb.append('=');
                Object value2 = entry.getValue();
                sb.append(value2 != b4Var ? String.valueOf(value2) : "(this Map)");
                return sb.toString();
            case 3:
                h1j h1jVar = (h1j) obj2;
                f9 f9Var = (f9) obj;
                f9Var.getClass();
                return Boolean.valueOf(f9Var.a == h1jVar);
            case 4:
                ((of) obj2).i.a(((v30) obj).a);
                return Unit.a;
            case 5:
                jm jmVar = (jm) obj2;
                ((gj9) obj).getClass();
                al alVar = ((im) jmVar.f.getValue()).b;
                if (alVar != null) {
                    jmVar.d.b = alVar == al.Community;
                }
                return new ik(jmVar, z ? (byte) 1 : (byte) 0);
            case 6:
                ((hw6) obj).getClass();
                return ((fx7) ((dl) obj2).f).a(y4z.Activity, null);
            case 7:
                d3i d3iVar = (d3i) obj;
                d3iVar.getClass();
                al alVarB = d3iVar.b();
                kk8 kk8Var = (kk8) ((cl) obj2);
                kk8Var.getClass();
                alVarB.getClass();
                jm jmVar2 = kk8Var.c;
                e6x e6xVar = jmVar2.f;
                im imVar = (im) e6xVar.getValue();
                if (imVar.a.contains(alVarB)) {
                    if (alVarB == imVar.b) {
                        jmVar2.h.a(alVarB);
                    } else {
                        jmVar2.e.c(alVarB.name(), "activity_tabs_selected_tab_id");
                        jmVar2.d.b = alVarB == al.Community;
                        do {
                            value = e6xVar.getValue();
                            list = ((im) value).a;
                            im imVar2 = im.c;
                            list.getClass();
                        } while (!e6xVar.k(value, new im(list, alVarB)));
                    }
                }
                return Unit.a;
            case 8:
                um umVar = (um) obj2;
                jjz jjzVar = (jjz) obj;
                jjzVar.getClass();
                TagCloud tagCloud = jjzVar.c;
                ShimmerFrameLayout shimmerFrameLayout = jjzVar.b;
                tagCloud.setTags(umVar.a());
                if (umVar instanceof sm) {
                    shimmerFrameLayout.d();
                } else {
                    if (!(umVar instanceof tm)) {
                        k530.a();
                        return null;
                    }
                    shimmerFrameLayout.e();
                    shimmerFrameLayout.a();
                }
                return Unit.a;
            case 9:
                ((jw8) obj2).b(new kw8(((Integer) obj).intValue()));
                return Unit.a;
            case 10:
                z9w z9wVar = (z9w) obj;
                z9wVar.getClass();
                z9wVar.a((AddOrEditReviewBottomSheet) obj2);
                return Unit.a;
            case 11:
                bu buVar = (bu) obj2;
                buVar.r.invoke((bjy) obj, yg8.u(buVar, AndroidCompositionLocals_androidKt.b));
                return Unit.a;
            case 12:
                ((miv) obj).d(egv.a, new dgv(ehf.Cursor, ((g2o) obj2).a(), cgv.Middle, true));
                return Unit.a;
            case 13:
                y yVar = (y) obj2;
                Fragment fragmentE = yVar != null ? yVar.E(((FragmentContainerView) obj).getId()) : null;
                if (fragmentE != null && !yVar.T()) {
                    a aVar = new a(yVar);
                    aVar.m(fragmentE);
                    aVar.i();
                }
                return Unit.a;
            case 14:
                AreaTrailListActivity areaTrailListActivity = (AreaTrailListActivity) obj2;
                ln1.f0(vbh.B(areaTrailListActivity.getLifecycle()), null, null, new yu1((Object) areaTrailListActivity, obj, (Continuation) (objArr == true ? 1 : 0), (byte) 12), 3);
                return Unit.a;
            case 15:
                return Boolean.valueOf(Intrinsics.f(((nnl) obj).b, ((nnl) obj2).b));
            case 16:
                jt3 jt3Var = (jt3) obj;
                jt3Var.getClass();
                return jt3Var.c(new ai((Object) z71.a(), (Object) jt3Var, (Object) new els(), obj2, (byte) 3));
            case 17:
                int i = BannerToolbar.h;
                ((View) obj).getClass();
                ((hu10) obj2).invoke();
                return Unit.a;
            case 18:
                g23 g23Var = (g23) obj2;
                if (((Boolean) obj).booleanValue()) {
                    hn hnVar = g23Var.c;
                    mk1 mk1Var = g23Var.b;
                    mm0 mm0Var = mm0.Unknown;
                    ((in) hnVar).getClass();
                    mk1Var.getClass();
                    mm0Var.getClass();
                    gn.g(mk1Var, mm0Var, null, null, SyslogConstants.LOG_CLOCK);
                }
                return Unit.a;
            case 19:
                i60 i60Var = (i60) obj2;
                String strL = (String) obj;
                strL.getClass();
                y.a(MapDisplayFragment.TAG, "updated style: " + strL.length());
                String str = (String) i60Var.h;
                Gson gson = (Gson) i60Var.d;
                if (!str.equals("en") || ((n030) i60Var.g).k() != vok.Imperial) {
                    strL = i60Var.l(strL);
                }
                strL.getClass();
                Map linkedHashMap = (Map) gson.fromJson(strL, new k43().getType());
                if (linkedHashMap == null) {
                    linkedHashMap = new LinkedHashMap();
                }
                linkedHashMap.put("glyphs", "mapbox://fonts/alltrails/{fontstack}/{range}.pbf");
                return gson.toJson(linkedHashMap);
            case 20:
                b6f b6fVar = (b6f) obj2;
                rdt rdtVar = (rdt) obj;
                rdtVar.getClass();
                rdtVar.s(((Number) b6fVar.invoke()).floatValue());
                rdtVar.v(((Number) b6fVar.invoke()).floatValue());
                rdtVar.A(go00.a(0.5f, 0.0f));
                return Unit.a;
            case 21:
                BasePhotoFragment basePhotoFragment = (BasePhotoFragment) obj2;
                q qVarRequireActivity = basePhotoFragment.requireActivity();
                v2y v2yVar = gn.a;
                qVarRequireActivity.getClass();
                Intent intentA = gn.a(qVarRequireActivity, null, false, wd0.Unknown);
                intentA.setFlags(268468224);
                basePhotoFragment.requireActivity().startActivity(intentA);
                return Unit.a;
            case 22:
                BasePhotoUploadFragment basePhotoUploadFragment = (BasePhotoUploadFragment) obj2;
                Iterator it = ((List) obj).iterator();
                while (it.hasNext()) {
                    basePhotoUploadFragment.c0((Uri) it.next());
                }
                return Unit.a;
            case 23:
                return new ik((n83) obj2, (byte) 7);
            case 24:
                Resources resources = (Resources) obj2;
                bn20 bn20Var = (bn20) obj;
                bn20Var.getClass();
                return bn20Var.a ? resources.getString(R.string.preference_units_metric) : resources.getString(R.string.preference_units_imperial);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                jt3 jt3Var2 = (jt3) obj;
                jt3Var2.getClass();
                return jt3Var2.c(new ec3((int) Float.intBitsToFloat((int) (jt3Var2.b.e() >> 32)), (int) Float.intBitsToFloat((int) (jt3Var2.b.e() & 4294967295L)), (fc3) obj2));
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                ((View) obj).getClass();
                ((en3) obj2).f.N1();
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return CIOHeaders.entries$lambda$4((CIOHeaders) obj2, ((Integer) obj).intValue());
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                ((m4w) ((xs4) obj2).e).a(null);
                return Unit.a;
            default:
                ((Context) obj).getClass();
                return ((h44) obj2).b;
        }
    }
}
