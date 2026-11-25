package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.GestureDetector;
import android.view.ViewConfiguration;
import com.alltrails.invalid.localmunity.feed.singlepost.SingleCommunityFeedPostFragment;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.internal.ads.zzazw;
import com.google.android.gms.location.LastLocationRequest;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.Pair;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class usu implements ga3, pox, iys, tp40, b260, a350 {
    public static final /* synthetic */ usu c = new usu(10);
    public static final /* synthetic */ usu d = new usu(15);
    public final /* synthetic */ byte b;

    public usu(Context context, ziq ziqVar) {
        this.b = (byte) 9;
        context.getClass();
        ViewConfiguration.get(context).getScaledTouchSlop();
        new GestureDetector(context, new kke(this, (byte) 2));
    }

    public static tsu c(tsu tsuVar) {
        return tsu.c(tsuVar, null, null, null, null, false, null, 47);
    }

    public static SingleCommunityFeedPostFragment d(String str) {
        Bundle bundle = new Bundle();
        bundle.putString("post_url", str);
        SingleCommunityFeedPostFragment singleCommunityFeedPostFragment = new SingleCommunityFeedPostFragment();
        singleCommunityFeedPostFragment.setArguments(bundle);
        return singleCommunityFeedPostFragment;
    }

    public static SingleCommunityFeedPostFragment e(dew dewVar, u8h u8hVar) {
        Bundle bundle = new Bundle();
        bundle.putString("launch_config", u8hVar.c(jq6.i0(u8hVar.b, tos.b(dew.class)), dewVar));
        SingleCommunityFeedPostFragment singleCommunityFeedPostFragment = new SingleCommunityFeedPostFragment();
        singleCommunityFeedPostFragment.setArguments(bundle);
        return singleCommunityFeedPostFragment;
    }

    public static tsu f(tsu tsuVar, dru druVar) {
        tsuVar.getClass();
        return tsu.c(tsuVar, null, null, null, null, false, druVar, 31);
    }

    public static final e840 g(Context context, zzazw zzazwVar) {
        wgw wgwVar = new wgw(context, (byte) 14);
        e840 e840Var = new e840(wgwVar);
        hys hysVar = new hys(wgwVar, zzazwVar, e840Var);
        m330 m330Var = new m330(wgwVar, e840Var, false, (byte) 7);
        synchronized (wgwVar.e) {
            z640 z640Var = new z640(context, g470.A.r.q(), hysVar, m330Var);
            wgwVar.d = z640Var;
            z640Var.checkAvailabilityAndConnect();
        }
        return e840Var;
    }

    public static final void h(String str, JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(str);
        if (jSONArrayOptJSONArray != null) {
            ArrayList arrayList = new ArrayList(jSONArrayOptJSONArray.length());
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                arrayList.add(jSONArrayOptJSONArray.getString(i));
            }
            Collections.unmodifiableList(arrayList);
        }
    }

    @Override // defpackage.a350
    /* JADX INFO: renamed from: a */
    public void mo404a(Object obj) {
        switch (this.b) {
            case 19:
                ((g150) obj).L();
                break;
            case 20:
                ((y070) obj).l0();
                break;
            case 21:
                ((y250) obj).i();
                break;
            default:
                ((o450) obj).C();
                break;
        }
    }

    @Override // defpackage.ga3
    public Object apply(Object obj, Object obj2) {
        obj.getClass();
        obj2.getClass();
        return new Pair((List) obj, (d4y) obj2);
    }

    @Override // defpackage.b260
    public Object b() {
        switch (this.b) {
            case 17:
                zx60.c.get();
                Boolean bool = (Boolean) by60.a.a();
                bool.getClass();
                return bool;
            case 18:
                iw60.c.get();
                Boolean bool2 = (Boolean) mw60.a.a();
                bool2.getClass();
                return bool2;
            case 19:
            case 20:
            case 21:
            case 22:
            default:
                uz60.c.get();
                Boolean bool3 = (Boolean) xz60.c.a();
                bool3.getClass();
                return bool3;
            case 23:
                cw60.c.get();
                Long l = (Long) fw60.O.a();
                l.getClass();
                return l;
            case 24:
                hz60.c.get();
                Boolean bool4 = (Boolean) kz60.a.a();
                bool4.getClass();
                return bool4;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                cw60.c.get();
                return Integer.valueOf((int) ((Long) fw60.q.a()).longValue());
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                cw60.c.get();
                return (String) fw60.g.a();
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                cw60.c.get();
                return Integer.valueOf((int) ((Long) fw60.t.a()).longValue());
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                a070.c.get();
                Boolean bool5 = (Boolean) l070.a.a();
                bool5.getClass();
                return bool5;
        }
    }

    @Override // defpackage.pox
    public /* synthetic */ Task k(Object obj) {
        int i = GoogleApiAvailability.GOOGLE_PLAY_SERVICES_VERSION_CODE;
        return Tasks.d(null);
    }

    @Override // defpackage.iys
    public void n(mh1 mh1Var, hey heyVar) {
        ((zg50) mh1Var).d(new LastLocationRequest(Long.MAX_VALUE, 0, false, null), heyVar);
    }

    public /* synthetic */ usu(byte b) {
        this.b = b;
    }

    @Override // defpackage.tp40, defpackage.pr50
    /* JADX INFO: renamed from: b */
    public void mo425b() {
    }
}
