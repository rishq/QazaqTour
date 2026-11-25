package defpackage;

import android.net.Uri;
import android.text.TextUtils;
import com.google.android.gms.internal.ads.zzben;
import io.ktor.http.ContentType;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class et30 implements iz50 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ et30(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // defpackage.iz50
    public final Object apply(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                r340 r340Var = (r340) obj3;
                String str = (String) obj;
                ArrayList arrayList = new ArrayList();
                for (Uri uri : (List) obj2) {
                    if (!r340.h4(uri, r340Var.A, r340Var.B) || TextUtils.isEmpty(str)) {
                        arrayList.add(uri);
                    } else {
                        arrayList.add(r340.j4(uri, "nas", str));
                    }
                }
                return arrayList;
            case 1:
                xh40 xh40Var = (xh40) obj;
                xh40Var.i((String) obj3, (jf40) obj2);
                return xh40Var;
            default:
                ey7 ey7Var = (ey7) obj3;
                JSONObject jSONObject = (JSONObject) obj2;
                List list = (List) obj;
                if (list == null || list.isEmpty()) {
                    return null;
                }
                String strOptString = jSONObject.optString(ContentType.Text.TYPE);
                Integer numQ = ey7.q("bg_color", jSONObject);
                Integer numQ2 = ey7.q("text_color", jSONObject);
                int iOptInt = jSONObject.optInt("text_size", -1);
                jSONObject.optBoolean("allow_pub_rendering");
                int iOptInt2 = jSONObject.optInt("animation_ms", 1000);
                return new wc40(strOptString, list, numQ, numQ2, iOptInt > 0 ? Integer.valueOf(iOptInt) : null, jSONObject.optInt("presentation_ms", 4000) + iOptInt2, ((zzben) ey7Var.d).f);
        }
    }
}
