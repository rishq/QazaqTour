package defpackage;

import android.content.Context;
import android.content.Intent;
import android.location.Location;
import android.net.Uri;
import android.util.Base64;
import com.qazaqtour.qazaqtour.ui.user.profile.ProfileActivity;
import com.mapbox.maps.CustomLayerHost;
import com.mapbox.maps.CustomLayerRenderParameters;
import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class hw5 implements wej, f9c, CustomLayerHost, m3w, ywp {
    /* JADX WARN: Code duplicated, block: B:16:0x0039  */
    public static s39 a(s39 s39Var, Pair... pairArr) {
        s39 s39VarU = s39Var;
        for (Pair pair : pairArr) {
            String str = (String) pair.b;
            Object obj = pair.c;
            if (obj == null) {
                s39VarU = s39Var;
            } else if (obj instanceof String) {
                s39VarU = s39Var.V(str, (String) obj);
            } else if (obj instanceof Integer) {
                s39VarU = s39Var.T(((Number) obj).intValue(), str);
            } else if (obj instanceof Long) {
                s39VarU = s39Var.U(((Number) obj).longValue(), str);
            } else {
                s39VarU = s39Var;
            }
        }
        return s39VarU;
    }

    public static ByteArrayInputStream b(String str) {
        if (!str.startsWith("data:image")) {
            k530.l("Not a valid image data URL.");
            return null;
        }
        int iIndexOf = str.indexOf(44);
        if (iIndexOf == -1) {
            k530.l("Missing comma in data URL.");
            return null;
        }
        if (str.substring(0, iIndexOf).endsWith(";base64")) {
            return new ByteArrayInputStream(Base64.decode(str.substring(iIndexOf + 1), 0));
        }
        k530.l("Not a base64 image data URL.");
        return null;
    }

    public static nf5 c(Map map, long j) {
        map.getClass();
        List list = (List) map.get(new v30(j));
        if (list != null) {
            boolean zContains = list.contains(new l220(1001L));
            if (list.contains(new l220(1003L))) {
                return kf5.a;
            }
            if (zContains) {
                return jf5.a;
            }
        }
        return mf5.a;
    }

    public static Intent d(Context context, Long l, wd0 wd0Var, mb20 mb20Var) {
        context.getClass();
        wd0Var.getClass();
        Intent intent = new Intent(context, (Class<?>) ProfileActivity.class);
        if (l != null) {
            intent.putExtra("ProfileActivity.Key.UserRemoteId", l.longValue());
        }
        if (mb20Var != null) {
            intent.putExtra("ProfileActivity.Key.UserUuid", mb20Var.toString());
        }
        intent.putExtra("ProfileActivity.Key.FromTab", wd0Var.ordinal());
        return intent;
    }

    public static String r(Location location) {
        return location != null ? j61.n0(location, true) : "";
    }

    @Override // defpackage.f9c
    public Object e() {
        return new ArrayList();
    }

    @Override // defpackage.m3w
    public void f(Uri uri, hi6 hi6Var, Context context, String str) {
        uri.getClass();
        hi6Var.getClass();
        context.getClass();
        Intent intent = new Intent();
        intent.setAction("android.intent.action.SEND");
        intent.putExtra("android.intent.extra.STREAM", uri);
        if (str != null) {
            intent.putExtra("android.intent.extra.TEXT", str);
        }
        intent.addFlags(1);
        intent.addFlags(268435456);
        intent.setType(hi6Var.getMimeType());
        context.startActivity(Intent.createChooser(intent, null));
    }

    @Override // defpackage.m3w
    public String m() {
        return null;
    }

    @Override // defpackage.ywp
    public Unit n() {
        return Unit.a;
    }

    @Override // com.mapbox.maps.CustomLayerHost
    public void render(CustomLayerRenderParameters customLayerRenderParameters) {
        customLayerRenderParameters.getClass();
    }

    @Override // com.mapbox.maps.CustomLayerHost
    public void contextLost() {
    }

    @Override // com.mapbox.maps.CustomLayerHost
    public void deinitialize() {
    }

    @Override // com.mapbox.maps.CustomLayerHost
    public void initialize() {
    }

    @Override // defpackage.wej
    public void k() {
    }

    @Override // defpackage.wej
    public wej h(long j) {
        return this;
    }

    @Override // defpackage.wej
    public wej j(String str) {
        return this;
    }

    @Override // defpackage.wej
    public wej l(String str) {
        return this;
    }

    @Override // defpackage.wej
    public wej p(long j) {
        return this;
    }

    @Override // defpackage.wej
    public wej q(wvv wvvVar) {
        return this;
    }

    @Override // defpackage.wej
    /* JADX INFO: renamed from: g */
    public wej o(iwg iwgVar, Object obj) {
        return this;
    }
}
