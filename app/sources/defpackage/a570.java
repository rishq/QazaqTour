package defpackage;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class a570 implements s450 {
    public final ia50 b;
    public final a470 c;
    public final String d;
    public final int e;

    public a570(ia50 ia50Var, a470 a470Var, String str, int i) {
        this.b = ia50Var;
        this.c = a470Var;
        this.d = str;
        this.e = i;
    }

    @Override // defpackage.s450
    public final void a(bg40 bg40Var) {
        String strOptString;
        if (bg40Var == null || this.e == 2) {
            return;
        }
        boolean zIsEmpty = TextUtils.isEmpty(bg40Var.c);
        ia50 ia50Var = this.b;
        a470 a470Var = this.c;
        if (zIsEmpty) {
            a470Var.b(this.d, bg40Var.b, ia50Var);
            return;
        }
        try {
            strOptString = new JSONObject(bg40Var.c).optString("request_id");
        } catch (JSONException e) {
            g470.A.g.h("RenderSignals.getRequestId", e);
            strOptString = null;
        }
        if (TextUtils.isEmpty(strOptString)) {
            return;
        }
        a470Var.b(strOptString, bg40Var.c, ia50Var);
    }

    @Override // defpackage.s450
    public final void b(String str) {
    }
}
