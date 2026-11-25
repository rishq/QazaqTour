package defpackage;

import android.text.TextUtils;
import android.view.View;
import com.google.android.gms.ads.internal.client.zzr;
import java.lang.ref.WeakReference;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class y650 {
    public final i950 a;
    public final t850 b;
    public final tx40 c;
    public final n550 d;

    public y650(i950 i950Var, t850 t850Var, tx40 tx40Var, n550 n550Var) {
        this.a = i950Var;
        this.b = t850Var;
        this.c = tx40Var;
        this.d = n550Var;
    }

    public final View a() {
        gt40 gt40VarA = this.a.a(zzr.e0(), null, null);
        gt40VarA.K().setVisibility(8);
        final byte b = 0;
        gt40VarA.c1("/sendMessageToSdk", new jf40(this) { // from class: t650
            public final /* synthetic */ y650 c;

            {
                this.c = this;
            }

            @Override // defpackage.jf40
            public final void f(Object obj, Map map) {
                byte b2 = b;
                y650 y650Var = this.c;
                switch (b2) {
                    case 0:
                        y650Var.b.b(map);
                        break;
                    case 1:
                        y650Var.d.z();
                        break;
                    case 2:
                        gt40 gt40Var = (gt40) obj;
                        gt40Var.W().h = new g620(y650Var, map, (byte) 19);
                        String str = (String) map.get("overlayHtml");
                        String str2 = (String) map.get("baseUrl");
                        if (!TextUtils.isEmpty(str2)) {
                            gt40Var.loadDataWithBaseURL(str2, str, "text/html", "UTF-8", null);
                        } else {
                            gt40Var.loadData(str, "text/html", "UTF-8");
                        }
                        break;
                    case 3:
                        zvz.V("Showing native ads overlay.");
                        ((gt40) obj).K().setVisibility(0);
                        y650Var.c.g = true;
                        break;
                    default:
                        zvz.V("Hiding native ads overlay.");
                        ((gt40) obj).K().setVisibility(8);
                        y650Var.c.g = false;
                        break;
                }
            }
        });
        final byte b2 = 1;
        gt40VarA.c1("/adMuted", new jf40(this) { // from class: t650
            public final /* synthetic */ y650 c;

            {
                this.c = this;
            }

            @Override // defpackage.jf40
            public final void f(Object obj, Map map) {
                byte b3 = b2;
                y650 y650Var = this.c;
                switch (b3) {
                    case 0:
                        y650Var.b.b(map);
                        break;
                    case 1:
                        y650Var.d.z();
                        break;
                    case 2:
                        gt40 gt40Var = (gt40) obj;
                        gt40Var.W().h = new g620(y650Var, map, (byte) 19);
                        String str = (String) map.get("overlayHtml");
                        String str2 = (String) map.get("baseUrl");
                        if (!TextUtils.isEmpty(str2)) {
                            gt40Var.loadDataWithBaseURL(str2, str, "text/html", "UTF-8", null);
                        } else {
                            gt40Var.loadData(str, "text/html", "UTF-8");
                        }
                        break;
                    case 3:
                        zvz.V("Showing native ads overlay.");
                        ((gt40) obj).K().setVisibility(0);
                        y650Var.c.g = true;
                        break;
                    default:
                        zvz.V("Hiding native ads overlay.");
                        ((gt40) obj).K().setVisibility(8);
                        y650Var.c.g = false;
                        break;
                }
            }
        });
        WeakReference weakReference = new WeakReference(gt40VarA);
        final byte b3 = 2;
        jf40 jf40Var = new jf40(this) { // from class: t650
            public final /* synthetic */ y650 c;

            {
                this.c = this;
            }

            @Override // defpackage.jf40
            public final void f(Object obj, Map map) {
                byte b4 = b3;
                y650 y650Var = this.c;
                switch (b4) {
                    case 0:
                        y650Var.b.b(map);
                        break;
                    case 1:
                        y650Var.d.z();
                        break;
                    case 2:
                        gt40 gt40Var = (gt40) obj;
                        gt40Var.W().h = new g620(y650Var, map, (byte) 19);
                        String str = (String) map.get("overlayHtml");
                        String str2 = (String) map.get("baseUrl");
                        if (!TextUtils.isEmpty(str2)) {
                            gt40Var.loadDataWithBaseURL(str2, str, "text/html", "UTF-8", null);
                        } else {
                            gt40Var.loadData(str, "text/html", "UTF-8");
                        }
                        break;
                    case 3:
                        zvz.V("Showing native ads overlay.");
                        ((gt40) obj).K().setVisibility(0);
                        y650Var.c.g = true;
                        break;
                    default:
                        zvz.V("Hiding native ads overlay.");
                        ((gt40) obj).K().setVisibility(8);
                        y650Var.c.g = false;
                        break;
                }
            }
        };
        t850 t850Var = this.b;
        t850Var.c("/loadHtml", new s850(t850Var, weakReference, "/loadHtml", jf40Var));
        final byte b4 = 3;
        t850Var.c("/showOverlay", new s850(t850Var, new WeakReference(gt40VarA), "/showOverlay", new jf40(this) { // from class: t650
            public final /* synthetic */ y650 c;

            {
                this.c = this;
            }

            @Override // defpackage.jf40
            public final void f(Object obj, Map map) {
                byte b5 = b4;
                y650 y650Var = this.c;
                switch (b5) {
                    case 0:
                        y650Var.b.b(map);
                        break;
                    case 1:
                        y650Var.d.z();
                        break;
                    case 2:
                        gt40 gt40Var = (gt40) obj;
                        gt40Var.W().h = new g620(y650Var, map, (byte) 19);
                        String str = (String) map.get("overlayHtml");
                        String str2 = (String) map.get("baseUrl");
                        if (!TextUtils.isEmpty(str2)) {
                            gt40Var.loadDataWithBaseURL(str2, str, "text/html", "UTF-8", null);
                        } else {
                            gt40Var.loadData(str, "text/html", "UTF-8");
                        }
                        break;
                    case 3:
                        zvz.V("Showing native ads overlay.");
                        ((gt40) obj).K().setVisibility(0);
                        y650Var.c.g = true;
                        break;
                    default:
                        zvz.V("Hiding native ads overlay.");
                        ((gt40) obj).K().setVisibility(8);
                        y650Var.c.g = false;
                        break;
                }
            }
        }));
        final byte b5 = 4;
        t850Var.c("/hideOverlay", new s850(t850Var, new WeakReference(gt40VarA), "/hideOverlay", new jf40(this) { // from class: t650
            public final /* synthetic */ y650 c;

            {
                this.c = this;
            }

            @Override // defpackage.jf40
            public final void f(Object obj, Map map) {
                byte b6 = b5;
                y650 y650Var = this.c;
                switch (b6) {
                    case 0:
                        y650Var.b.b(map);
                        break;
                    case 1:
                        y650Var.d.z();
                        break;
                    case 2:
                        gt40 gt40Var = (gt40) obj;
                        gt40Var.W().h = new g620(y650Var, map, (byte) 19);
                        String str = (String) map.get("overlayHtml");
                        String str2 = (String) map.get("baseUrl");
                        if (!TextUtils.isEmpty(str2)) {
                            gt40Var.loadDataWithBaseURL(str2, str, "text/html", "UTF-8", null);
                        } else {
                            gt40Var.loadData(str, "text/html", "UTF-8");
                        }
                        break;
                    case 3:
                        zvz.V("Showing native ads overlay.");
                        ((gt40) obj).K().setVisibility(0);
                        y650Var.c.g = true;
                        break;
                    default:
                        zvz.V("Hiding native ads overlay.");
                        ((gt40) obj).K().setVisibility(8);
                        y650Var.c.g = false;
                        break;
                }
            }
        }));
        return gt40VarA.K();
    }
}
