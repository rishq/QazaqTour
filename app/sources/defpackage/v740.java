package defpackage;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.google.android.gms.internal.ads.zzbtl;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class v740 {
    public final Context a;
    public boolean b;
    public final do40 c;
    public final zzbtl d = new zzbtl(false, Collections.EMPTY_LIST);

    public v740(Context context, do40 do40Var) {
        this.a = context;
        this.c = do40Var;
    }

    public final void a(String str) {
        List<String> list;
        zzbtl zzbtlVar = this.d;
        do40 do40Var = this.c;
        if ((do40Var == null || !do40Var.g.g) && !zzbtlVar.b) {
            return;
        }
        if (str == null) {
            str = "";
        }
        if (do40Var != null) {
            do40Var.a(str, null, 3);
            return;
        }
        if (!zzbtlVar.b || (list = zzbtlVar.c) == null) {
            return;
        }
        for (String str2 : list) {
            if (!TextUtils.isEmpty(str2)) {
                String strReplace = str2.replace("{NAVIGATION_URL}", Uri.encode(str));
                m170 m170Var = g470.A.c;
                new xn40(this.a, "", strReplace, null).B1();
            }
        }
    }

    public final boolean b() {
        do40 do40Var = this.c;
        return ((do40Var == null || !do40Var.g.g) && !this.d.b) || this.b;
    }
}
