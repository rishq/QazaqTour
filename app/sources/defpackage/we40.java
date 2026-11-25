package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.internal.ads.zzbvb;
import io.ktor.http.ContentType;
import io.ktor.http.LinkHeader;
import io.netty.handler.codec.http.multipart.HttpPostBodyUtil;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class we40 implements jf40 {
    public final /* synthetic */ byte b;
    public final Object c;

    public /* synthetic */ we40(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    @Override // defpackage.jf40
    public final void f(Object obj, Map map) {
        Bundle bundleA = null;
        bundleA = null;
        zzbvbVar = null;
        zzbvb zzbvbVar = null;
        switch (this.b) {
            case 0:
                xe40 xe40Var = (xe40) this.c;
                if (xe40Var == null) {
                    return;
                }
                String str = (String) map.get("name");
                if (str == null) {
                    zvz.V("Ad metadata with no name parameter.");
                    str = "";
                }
                if (map.containsKey("info")) {
                    try {
                        bundleA = al40.a(new JSONObject((String) map.get("info")));
                    } catch (JSONException e) {
                        zvz.U("Failed to convert ad metadata to JSON.", e);
                    }
                }
                if (bundleA == null) {
                    zvz.T("Failed to convert ad metadata to Bundle.");
                    return;
                } else {
                    xe40Var.E0(bundleA, str);
                    return;
                }
            case 1:
                String str2 = (String) map.get("name");
                if (str2 == null) {
                    zvz.W("App event with no name parameter.");
                    return;
                } else {
                    ((ye40) this.c).a(str2, (String) map.get("info"));
                    return;
                }
            case 2:
                yf40 yf40Var = (yf40) this.c;
                String str3 = (String) map.get("action");
                if (!"grant".equals(str3)) {
                    if ("video_start".equals(str3)) {
                        yf40Var.p();
                        return;
                    } else {
                        if ("video_complete".equals(str3)) {
                            yf40Var.n();
                            return;
                        }
                        return;
                    }
                }
                try {
                    int i = Integer.parseInt((String) map.get("amount"));
                    String str4 = (String) map.get(LinkHeader.Parameters.Type);
                    if (!TextUtils.isEmpty(str4)) {
                        zzbvbVar = new zzbvb(str4, i);
                    }
                } catch (NumberFormatException e2) {
                    zvz.X("Unable to parse reward amount.", e2);
                }
                yf40Var.T(zzbvbVar);
                return;
            case 3:
                if (!map.containsKey(ContentType.Text.TYPE) || TextUtils.isEmpty((CharSequence) map.get(ContentType.Text.TYPE))) {
                    return;
                }
                zvz.N("Opening Share Sheet with text: ".concat(String.valueOf((String) map.get(ContentType.Text.TYPE))));
                Intent intent = new Intent();
                intent.setAction("android.intent.action.SEND");
                intent.setType(HttpPostBodyUtil.DEFAULT_TEXT_CONTENT_TYPE);
                intent.putExtra("android.intent.extra.TEXT", (String) map.get(ContentType.Text.TYPE));
                if (map.containsKey(LinkHeader.Parameters.Title)) {
                    intent.putExtra("android.intent.extra.TITLE", (String) map.get(LinkHeader.Parameters.Title));
                }
                try {
                    m170 m170Var = g470.A.c;
                    m170.p((Context) this.c, intent);
                    return;
                } catch (RuntimeException e3) {
                    zvz.X("Failed to open Share Sheet", e3);
                    g470.A.g.h("ShareSheetGmsgHandler.onGmsg", e3);
                    return;
                }
            case 4:
                if (map == null || !map.containsKey("extras")) {
                    return;
                }
                long j = Long.MAX_VALUE;
                if (map.containsKey("expires")) {
                    try {
                        j = Long.parseLong((String) map.get("expires"));
                        break;
                    } catch (NumberFormatException unused) {
                    }
                }
                ec50 ec50Var = (ec50) this.c;
                String str5 = (String) map.get("extras");
                synchronized (ec50Var) {
                    ec50Var.o = str5;
                    ec50Var.q = j;
                    ec50Var.j();
                }
                return;
            case 5:
                String str6 = (String) map.get("action");
                if (str6 == null) {
                    zvz.W("Action missing from video GMSG.");
                    return;
                }
                if (str6.equals("src")) {
                    String str7 = (String) map.get("src");
                    if (str7 == null) {
                        zvz.W("src missing from video GMSG.");
                        return;
                    } else {
                        ((cy50) this.c).accept(str7);
                        return;
                    }
                }
                return;
            case 6:
                if (map != null) {
                    String str8 = (String) map.get("height");
                    if (TextUtils.isEmpty(str8)) {
                        return;
                    }
                    try {
                        int i2 = Integer.parseInt(str8);
                        synchronized (((st40) this.c)) {
                            try {
                                st40 st40Var = (st40) this.c;
                                if (st40Var.I != i2) {
                                    st40Var.I = i2;
                                    st40Var.requestLayout();
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                            break;
                        }
                        return;
                    } catch (Exception e4) {
                        zvz.X("Exception occurred while getting webview content height", e4);
                        return;
                    }
                }
                return;
            default:
                ((b750) this.c).b.b(map);
                return;
        }
    }
}
