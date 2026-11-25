package defpackage;

import android.content.ComponentName;
import android.content.ContentResolver;
import android.graphics.Bitmap;
import android.location.Location;
import android.net.Uri;
import androidx.fragment.app.Fragment;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.homepage.c;
import com.qazaqtour.qazaqtour.ui.record.telemetry.RecordingTelemetryFragment;
import com.qazaqtour.explore.header.ui.ExploreHeaderViewState;
import com.qazaqtour.model.rpc.Error;
import com.qazaqtour.model.rpc.response.EmailValidationResponse;
import io.ktor.sse.ServerSentEventKt;
import java.io.File;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ucr implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ucr(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String string;
        Error error;
        InputStream inputStreamOpenInputStream;
        ck00 ck00Var;
        pd00 trailPhoto;
        String packageName;
        String packageName2;
        Object value;
        ExploreHeaderViewState exploreHeaderViewStateU4;
        h1j h1jVar;
        h1j h1jVar2;
        cot cotVar;
        byte b = this.b;
        String str = "Unknown";
        double[] dArrJ = null;
        dArrJ = null;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                zi6 zi6Var = (zi6) obj2;
                EmailValidationResponse emailValidationResponse = (EmailValidationResponse) obj;
                emailValidationResponse.getClass();
                if (emailValidationResponse.getIs_valid()) {
                    return wcr.a;
                }
                Collection<Error> errors = emailValidationResponse.getErrors();
                if (errors == null || (error = (Error) CollectionsKt.V(errors)) == null || (string = error.getMessage()) == null) {
                    string = zi6Var.a.getString(R.string.failure_unknown_error);
                    string.getClass();
                }
                return new vcr(string);
            case 1:
                her herVar = (her) obj2;
                y20 y20Var = (y20) obj;
                y20Var.getClass();
                if (!(y20Var instanceof x20)) {
                    return new bpy(R.string.unlock_more_with_plus);
                }
                f1e f1eVar = herVar.d;
                x20 x20Var = (x20) y20Var;
                n20 n20Var = x20Var.c;
                f1eVar.getClass();
                tfj.i(f1eVar.a, "FreeTrialCopyEngine.GetProfilePremiumBannerText", "Getting banner text for " + x20Var, null, 12);
                if (coi.v(1, n20Var.a)) {
                    return new bpy(R.string.try_plus_free);
                }
                return coi.v(2, n20Var.a) ? new bpy(R.string.try_plus_free14) : new bpy(R.string.try_plus_free);
            case 2:
                return ((Integer) obj).intValue() + ServerSentEventKt.SPACE + ((mfr) obj2).d;
            case 3:
                rdt rdtVar = (rdt) obj;
                rdtVar.C(((ypr) obj2).e.g() - Float.intBitsToFloat((int) (rdtVar.s & 4294967295L)));
                return Unit.a;
            case 4:
                uzr uzrVar = (uzr) obj;
                uzrVar.getClass();
                ((b0s) obj2).b.g(new nlc(uzrVar.getItemId(), new mlc.a(uzrVar.getReactionSummary())));
                return Unit.a;
            case 5:
                Uri uri = (Uri) obj;
                uri.getClass();
                ContentResolver contentResolverV = ((z340) obj2).v();
                if (contentResolverV != null && (inputStreamOpenInputStream = contentResolverV.openInputStream(uri)) != null) {
                    try {
                        dArrJ = new k1b(inputStreamOpenInputStream).j();
                        inputStreamOpenInputStream.close();
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            vbh.o(inputStreamOpenInputStream, th);
                            throw th2;
                        }
                    }
                }
                return dArrJ;
            case 6:
                e6x e6xVar = ((x3s) obj2).m;
                List list = ((yzs) obj).a;
                ArrayList arrayList = new ArrayList(jz4.q(10, list));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(bst.a((wzs) it.next()));
                }
                ArrayList arrayList2 = new ArrayList();
                for (Object obj3 : arrayList) {
                    if (mbj.h0(((fet) obj3).getComment())) {
                        arrayList2.add(obj3);
                    }
                }
                e6xVar.getClass();
                e6xVar.m(null, arrayList2);
                return Unit.a;
            case 7:
                ((gj9) obj).getClass();
                return new ik((f000) obj2, (byte) 20);
            case 8:
                ((rgs) obj2).a((ky9) obj);
                return Unit.a;
            case 9:
                vj00 vj00Var = (vj00) obj2;
                tz00 tz00Var = (tz00) obj;
                tz00Var.getClass();
                qyi qyiVar = (qyi) tz00Var.b;
                List list2 = (List) tz00Var.c;
                kk00 kk00Var = (kk00) tz00Var.d;
                if (qyiVar != null) {
                    if (qyiVar instanceof nyi) {
                        ck00Var = new ck00(false, new ak00(null));
                    } else if (qyiVar instanceof kyi) {
                        ck00Var = new ck00(kk00Var instanceof ik00, new ak00((Bitmap) ((kyi) qyiVar).a));
                    } else if (qyiVar instanceof myi) {
                        ck00Var = null;
                    }
                    list2.getClass();
                    List<a8k> list3 = list2;
                    ArrayList arrayList3 = new ArrayList(jz4.q(10, list3));
                    for (a8k a8kVar : list3) {
                        boolean z = (kk00Var instanceof jk00) && (trailPhoto = a8kVar.getTrailPhoto()) != null && ((jk00) kk00Var).a.getLocalId() == trailPhoto.getLocalId();
                        pd00 trailPhoto2 = a8kVar.getTrailPhoto();
                        arrayList3.add(trailPhoto2 != null ? new ck00(z, new bk00(trailPhoto2)) : null);
                    }
                    ArrayList arrayListS = CollectionsKt.S(CollectionsKt.s0(a.c(ck00Var), arrayList3));
                    List list4 = vj00Var.f;
                    vj00Var.f = arrayListS;
                    oo3.v(new tx8(list4, arrayListS, (byte) 3), true).c(vj00Var);
                    return Unit.a;
                }
                k530.a();
                return null;
            case 10:
                Integer num = (Integer) obj2;
                ((Long) obj).getClass();
                return num;
            case 11:
                t2w t2wVar = (t2w) obj2;
                List list5 = (List) obj;
                list5.getClass();
                ke9 ke9VarV = oo3.v(new kt(t2wVar.c, list5, (byte) 3), true);
                t2wVar.c = list5;
                ke9VarV.c(t2wVar);
                return Unit.a;
            case 12:
                File file = (File) obj;
                file.getClass();
                return new Pair((w3w) obj2, file);
            case 13:
                kis kisVar = (kis) obj2;
                List list6 = (List) obj;
                y.e("RecordingTelemetryFragment", "updateItems - " + list6.size() + " items");
                ke9 ke9VarV2 = oo3.v(new kt(kisVar.d, list6, (byte) 1), true);
                kisVar.d = list6;
                ke9VarV2.c(kisVar);
                return Unit.a;
            case 14:
                y.e("RecordingTelemetryFragment", "locationSubject");
                ((RecordingTelemetryFragment) obj2).y.g(new mis((Location) obj));
                return Unit.a;
            case 15:
                oms omsVar = (oms) obj2;
                ComponentName componentName = (ComponentName) obj;
                hz0 hz0Var = omsVar.a;
                uj0 uj0Var = omsVar.d;
                if (componentName != null && (packageName = componentName.getPackageName()) != null) {
                    str = packageName;
                }
                hz0Var.b(new p0h(uj0Var, str, ys0.Referral));
                return Unit.a;
            case 16:
                ComponentName componentName2 = (ComponentName) obj;
                hz0 hz0Var2 = ((sms) obj2).a;
                if (componentName2 != null && (packageName2 = componentName2.getPackageName()) != null) {
                    str = packageName2;
                }
                hz0Var2.b(new p0h(null, str, ys0.Referral));
                return Unit.a;
            case 17:
                c cVar = (c) obj2;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                cVar.getClass();
                b6x b6xVar = cVar.d;
                b6xVar.getClass();
                e6x e6xVar2 = b6xVar.c;
                do {
                    value = e6xVar2.getValue();
                    ((ExploreHeaderViewState) b6xVar.U4()).getClass();
                    ga6 ga6Var = cVar.f;
                    exploreHeaderViewStateU4 = cVar.U4();
                    ga6Var.getClass();
                } while (!e6xVar2.k(value, ga6.h(exploreHeaderViewStateU4, zBooleanValue)));
                return Unit.a;
            case 18:
                h9 h9Var = (h9) obj;
                h1j h1jVar3 = h1j.REFRESH;
                h9Var.a(h1jVar3);
                if (((ozs) obj2).a) {
                    e9 e9Var = e9.COMPLETED;
                    h9Var.e(h1jVar3, e9Var);
                    h1jVar = h1j.PREPEND;
                    h9Var.e(h1jVar, e9Var);
                    h1jVar2 = h1j.APPEND;
                    h9Var.e(h1jVar2, e9Var);
                    h9Var.c.clear();
                } else {
                    h1jVar = h1j.PREPEND;
                    e9 e9Var2 = e9.UNBLOCKED;
                    h9Var.e(h1jVar, e9Var2);
                    h1jVar2 = h1j.APPEND;
                    h9Var.e(h1jVar2, e9Var2);
                }
                h9Var.f(h1jVar, null);
                h9Var.f(h1jVar2, null);
                return Boolean.valueOf(h9Var.d() != null);
            case 19:
                y2e y2eVar = (y2e) obj2;
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                y.a("RequestLocationPermission", "hasGrantedLocationPermission: " + zBooleanValue2);
                if (zBooleanValue2) {
                    y2eVar.invoke();
                }
                return Unit.a;
            case 20:
                Map map = (Map) obj;
                map.getClass();
                return new Pair((s0k) obj2, ((Map.Entry) CollectionsKt.T(map.entrySet())).getValue());
            case 21:
                yr9 yr9Var = (yr9) obj;
                yr9Var.getClass();
                yr9.K(yr9Var, ofj.N((Pair[]) Arrays.copyOf((Pair[]) obj2, 2), 0.0f, 0.0f, 14), 0L, 0L, 0.0f, null, 126);
                return Unit.a;
            case 22:
                int iIntValue = ((Integer) obj).intValue();
                ykt yktVar = (ykt) ((m1i) obj2).b(iIntValue);
                return (yktVar == null || (cotVar = yktVar.v) == null) ? fbu.f(iIntValue, "review_") : Long.valueOf(cotVar.a);
            case 23:
                ((gj9) obj).getClass();
                return new ik((e000) obj2, (byte) 21);
            case 24:
                Fragment fragment = (Fragment) obj2;
                ((xkg) obj).getClass();
                j3t j3tVar = fragment instanceof j3t ? (j3t) fragment : null;
                if (j3tVar != null) {
                    j3tVar.y();
                }
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                String str2 = (String) obj;
                str2.getClass();
                ((i4g) obj2).invoke(str2);
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                q0e q0eVar = (q0e) obj;
                q0eVar.getClass();
                ((xut) obj2).h = q0eVar;
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                ia8 ia8Var = (ia8) obj;
                ia8Var.getClass();
                return ((bvt) obj2).h(ia8Var);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                ufu ufuVar = (ufu) obj;
                ((hvt) obj2).b.invoke(ufuVar);
                return Integer.valueOf(ufuVar.g1() ? ufuVar.a1() : 0);
            default:
                giu giuVar = (giu) obj2;
                u320 u320Var = (u320) obj;
                u320Var.getClass();
                giuVar.p(u320Var.a, u320Var.b, u320Var.e);
                return Unit.a;
        }
    }
}
