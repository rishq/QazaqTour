package defpackage;

import android.app.Activity;
import android.content.Context;
import android.media.MediaExtractor;
import android.media.MediaMetadataRetriever;
import android.os.Parcel;
import com.alltrails.alltrails.R;
import com.userleap.internal.data.ReplayRequest;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class xpu implements gw6, tvg, ah20, nj30, es30, uh60, zh40, ai40, iys, b260, a350, c060 {
    public static final /* synthetic */ xpu c = new xpu((byte) 16);
    public final /* synthetic */ byte b;

    public xpu(Context context) {
        this.b = (byte) 9;
    }

    public static bq8 k(k040 k040Var, Map map) throws Throwable {
        String str = k040Var.d;
        HashMap map2 = new HashMap();
        map2.putAll(map);
        map2.putAll(k040Var.c());
        URL url = new URL(str);
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setInstanceFollowRedirects(HttpURLConnection.getFollowRedirects());
        int i = k040Var.m.a;
        httpURLConnection.setConnectTimeout(i);
        httpURLConnection.setReadTimeout(i);
        boolean z = false;
        httpURLConnection.setUseCaches(false);
        httpURLConnection.setDoInput(true);
        "https".equals(url.getProtocol());
        try {
            for (String str2 : map2.keySet()) {
                httpURLConnection.setRequestProperty(str2, (String) map2.get(str2));
            }
            if (k040Var.c) {
                httpURLConnection.setRequestMethod("POST");
                byte[] bArrK = k040Var.k();
                if (bArrK != null) {
                    httpURLConnection.setDoOutput(true);
                    if (!httpURLConnection.getRequestProperties().containsKey("Content-Type")) {
                        httpURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded; charset=UTF-8");
                    }
                    DataOutputStream dataOutputStream = new DataOutputStream(httpURLConnection.getOutputStream());
                    dataOutputStream.write(bArrK);
                    dataOutputStream.close();
                }
            } else {
                httpURLConnection.setRequestMethod("GET");
            }
            int responseCode = httpURLConnection.getResponseCode();
            if (responseCode == -1) {
                throw new IOException("Could not retrieve response code from HttpUrlConnection.");
            }
            if ((responseCode >= 100 && responseCode < 200) || responseCode == 204 || responseCode == 304) {
                bq8 bq8Var = new bq8(responseCode, l(httpURLConnection.getHeaderFields()), -1, (x040) null);
                httpURLConnection.disconnect();
                return bq8Var;
            }
            try {
                return new bq8(responseCode, l(httpURLConnection.getHeaderFields()), httpURLConnection.getContentLength(), new x040(httpURLConnection));
            } catch (Throwable th) {
                th = th;
                z = true;
                if (!z) {
                    httpURLConnection.disconnect();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static ArrayList l(Map map) {
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry entry : map.entrySet()) {
            if (entry.getKey() != null) {
                Iterator it = ((List) entry.getValue()).iterator();
                while (it.hasNext()) {
                    arrayList.add(new g040((String) entry.getKey(), (String) it.next()));
                }
            }
        }
        return arrayList;
    }

    @Override // defpackage.a350
    /* JADX INFO: renamed from: a */
    public void mo404a(Object obj) {
        switch (this.b) {
            case 19:
                ((pq30) obj).f0();
                break;
            case 20:
                ((x150) obj).f();
                break;
            default:
                ((e450) obj).n();
                break;
        }
    }

    @Override // defpackage.b260
    public Object b() {
        switch (this.b) {
            case 17:
                ry60.c.get();
                Boolean bool = (Boolean) ty60.a.a();
                bool.getClass();
                return bool;
            case 18:
                ly60.c.get();
                Boolean bool2 = (Boolean) py60.a.a();
                bool2.getClass();
                return bool2;
            case 19:
            case 20:
            case 22:
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
            default:
                return -1;
            case 21:
                cw60.c.get();
                Long l = (Long) fw60.b.a();
                l.getClass();
                return l;
            case 23:
                cw60.c.get();
                Long l2 = (Long) fw60.h.a();
                l2.getClass();
                return l2;
            case 24:
                cw60.c.get();
                return Integer.valueOf((int) ((Long) fw60.r.a()).longValue());
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                cw60.c.get();
                return Integer.valueOf((int) ((Long) fw60.n.a()).longValue());
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                cw60.c.get();
                return Integer.valueOf((int) ((Long) fw60.u.a()).longValue());
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                ez60.c.get();
                Boolean bool3 = (Boolean) gz60.a.a();
                bool3.getClass();
                return bool3;
        }
    }

    @Override // defpackage.ai40
    public /* bridge */ /* synthetic */ JSONObject c(Object obj) {
        return (JSONObject) obj;
    }

    @Override // defpackage.nj30
    public hpk d(ReplayRequest replayRequest) {
        return new ql30(replayRequest, (byte) 24);
    }

    @Override // defpackage.zh40
    public Object e(JSONObject jSONObject) {
        switch (this.b) {
            case 14:
                return jSONObject;
            default:
                return new mm40(jSONObject);
        }
    }

    public ui10 f(sqr sqrVar, Context context) {
        String string;
        context.getClass();
        if (sqrVar instanceof qqr) {
            String string2 = context.getString(R.string.pro_upsell_error_purchasing_dialog_title);
            return new qi10(string2, sh5.p(context, R.string.no_pro_purchase_found, string2));
        }
        if (sqrVar instanceof rqr) {
            String string3 = context.getString(R.string.mod_upsell_error_play_store_title);
            return new qi10(string3, sh5.p(context, R.string.mod_upsell_error_play_store_description, string3));
        }
        if (sqrVar instanceof pqr) {
            String string4 = context.getString(R.string.mod_upsell_error_play_store_title);
            string4.getClass();
            pqr pqrVar = (pqr) sqrVar;
            int i = x9j.I(pqrVar).b;
            switch (y9w.b[pqrVar.ordinal()]) {
                case 1:
                    string = context.getString(R.string.pro_upsell_error_purchasing, Integer.valueOf(i));
                    string.getClass();
                    break;
                case 2:
                    string = context.getString(R.string.mod_upsell_error_play_store_description);
                    string.getClass();
                    break;
                case 3:
                    string = context.getString(R.string.mod_upsell_error_play_store_description);
                    string.getClass();
                    break;
                case 4:
                    string = context.getString(R.string.mod_upsell_error_play_store_description);
                    string.getClass();
                    break;
                case 5:
                    string = context.getString(R.string.playstore_account_collision);
                    string.getClass();
                    break;
                case 6:
                    string = context.getString(R.string.pro_upsell_error_purchasing, Integer.valueOf(i));
                    string.getClass();
                    break;
                case 7:
                    string = context.getString(R.string.pro_upsell_error_purchasing, Integer.valueOf(i));
                    string.getClass();
                    break;
                case 8:
                    string = context.getString(R.string.pro_upsell_error_purchasing, Integer.valueOf(i));
                    string.getClass();
                    break;
                case 9:
                    string = context.getString(R.string.mod_upsell_error_alltrails_description);
                    string.getClass();
                    break;
                case 10:
                    string = context.getString(R.string.mod_upsell_error_alltrails_description);
                    string.getClass();
                    break;
                case 11:
                    string = context.getString(R.string.mod_upsell_error_alltrails_description);
                    string.getClass();
                    break;
                default:
                    k530.a();
                    return null;
            }
            return new qi10(string4, string);
        }
        if (sqrVar instanceof lqr) {
            String string5 = context.getString(R.string.pro_upsell_error_purchasing_dialog_title);
            return new qi10(string5, sh5.p(context, R.string.playstore_account_collision, string5));
        }
        if (sqrVar instanceof mqr) {
            String string6 = context.getString(R.string.pro_upsell_error_purchasing_dialog_title);
            return new qi10(string6, sh5.p(context, R.string.pro_upsell_error_from_alltrails_server, string6));
        }
        if (sqrVar instanceof nqr) {
            String string7 = context.getString(R.string.pro_upsell_error_purchasing_dialog_title);
            return new qi10(string7, sh5.p(context, R.string.pro_upsell_error_from_alltrails_server, string7));
        }
        if (sqrVar instanceof iqr) {
            String string8 = context.getString(R.string.pro_upsell_error_purchasing_dialog_title);
            return new qi10(string8, sh5.p(context, R.string.pro_upsell_error_client_already_plus, string8));
        }
        if (sqrVar.equals(kqr.b)) {
            String string9 = context.getString(R.string.pro_upsell_error_purchasing_dialog_title);
            return new qi10(string9, sh5.p(context, R.string.upsell_error_upsell_shown_by_mistake, string9));
        }
        if (sqrVar instanceof gqr) {
            String string10 = context.getString(R.string.mod_upsell_error_alltrails_title);
            return new qi10(string10, sh5.p(context, R.string.mod_upsell_error_alltrails_description, string10));
        }
        if (sqrVar instanceof jqr) {
            String string11 = context.getString(R.string.pro_upsell_error_purchasing_dialog_title);
            return new qi10(string11, sh5.p(context, R.string.pro_upsell_error_client_update_failed, string11));
        }
        if (sqrVar.equals(eqr.b) || sqrVar.equals(hqr.b)) {
            ti10.Companion.getClass();
            return si10.a(context);
        }
        if (!(sqrVar instanceof fqr)) {
            k530.a();
            return null;
        }
        fqr fqrVar = (fqr) sqrVar;
        smx smxVar = fqrVar.b;
        int i2 = smxVar == null ? -1 : y9w.a[smxVar.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                ti10.Companion.getClass();
                return si10.a(context);
            }
            ni10.Companion.getClass();
            String string12 = context.getString(R.string.manage_subscription_cross_platform_title_web);
            String strP = sh5.p(context, R.string.manage_subscription_cross_platform_description_web, string12);
            String string13 = context.getString(R.string.manage_subscription_cross_platform_cta_web);
            return new ni10(R.string.help_manage_subscription_force_web_path, string12, strP, string13, sh5.p(context, R.string.manage_subscription_cross_platform_dismiss, string13), true);
        }
        mi10 mi10Var = ni10.Companion;
        nnx nnxVar = fqrVar.c;
        mi10Var.getClass();
        nnxVar.getClass();
        String string14 = context.getString(R.string.manage_subscription_cross_platform_title_ios);
        String strP2 = sh5.p(context, R.string.manage_subscription_cross_platform_description_ios, string14);
        String string15 = context.getString(R.string.manage_subscription_cross_platform_cta);
        return new ni10(nnxVar.equals(lnx.INSTANCE) ? R.string.help_upgrading_plus_to_peak_url : R.string.help_downgrade_peak_to_plus_url, string14, strP2, string15, sh5.p(context, R.string.manage_subscription_cross_platform_dismiss, string15), false);
    }

    @Override // defpackage.ah20
    public void g(MediaExtractor mediaExtractor, Object obj) throws IOException {
        mediaExtractor.setDataSource(new zg20((ByteBuffer) obj));
    }

    @Override // defpackage.ah20
    public void h(MediaMetadataRetriever mediaMetadataRetriever, Object obj) {
        mediaMetadataRetriever.setDataSource(new zg20((ByteBuffer) obj));
    }

    public void i(Activity activity, yi10 yi10Var, Function0 function0) {
        activity.getClass();
        yi10Var.getClass();
        s7j.N(activity, new gh5(true, -1879468612, new x9w(yi10Var, function0, (byte) 0)));
    }

    @Override // defpackage.iys
    public void n(mh1 mh1Var, hey heyVar) {
        zg50 zg50Var = (zg50) mh1Var;
        zg50Var.getClass();
        if (!zg50Var.b(ov60.d)) {
            d270 d270Var = (d270) zg50Var.getService();
            Parcel parcelE1 = d270Var.E1();
            int i = rq40.a;
            parcelE1.writeInt(0);
            d270Var.n3(12, parcelE1);
            heyVar.b(Boolean.TRUE);
            return;
        }
        d270 d270Var2 = (d270) zg50Var.getService();
        u650 u650Var = new u650(Boolean.TRUE, heyVar);
        Parcel parcelE2 = d270Var2.E1();
        int i2 = rq40.a;
        parcelE2.writeInt(0);
        parcelE2.writeStrongBinder(u650Var);
        d270Var2.n3(84, parcelE2);
    }

    @Override // defpackage.es30
    public void u() {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.es30
    public xs30 v(int i, int i2) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.es30
    public void w(rs30 rs30Var) {
        throw new UnsupportedOperationException();
    }

    public /* synthetic */ xpu(byte b) {
        this.b = b;
    }
}
