package defpackage;

import android.webkit.WebView;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class eg50 {
    public final WebView a;
    public final String b;
    public final String c;
    public final Object d;
    public final Serializable e;
    public final Serializable f;
    public final Enum g;

    public eg50(wuc wucVar, WebView webView, String str, String str2, wt50 wt50Var) {
        this.e = new ArrayList();
        this.f = new HashMap();
        this.d = wucVar;
        this.a = webView;
        this.g = wt50Var;
        this.c = str;
        this.b = str2;
    }

    public Object a() {
        String str = (String) this.d;
        fg50 fg50Var = (fg50) this.f;
        String str2 = (String) this.e;
        gg50 gg50Var = (gg50) this.g;
        wuc wucVarC = wuc.c(this.b, this.c);
        eu50 eu50VarO = u4u.o("javascript");
        eu50 eu50VarO2 = u4u.o(str);
        au50 au50VarM = u4u.m(fg50Var.toString());
        eu50 eu50Var = eu50.NONE;
        if (eu50VarO == eu50Var) {
            zvz.W("Omid js session error; Unable to parse impression owner: javascript");
            return null;
        }
        if (au50VarM == null) {
            zvz.W("Omid js session error; Unable to parse creative type: ".concat(String.valueOf(fg50Var)));
            return null;
        }
        if (au50VarM == au50.VIDEO && eu50VarO2 == eu50Var) {
            zvz.W("Omid js session error; Video events owner unknown for video creative: ".concat(String.valueOf(str)));
            return null;
        }
        eg50 eg50Var = new eg50(wucVarC, this.a, str2, "", wt50.JAVASCRIPT);
        lp3 lp3VarB = lp3.B(au50VarM, u4u.n(gg50Var.toString()), eu50VarO, eu50VarO2, true);
        if (nn1.k.c) {
            return new lg50(new xt50(lp3VarB, eg50Var, UUID.randomUUID().toString()), eg50Var);
        }
        k530.f("Method called before OM SDK activation");
        return null;
    }

    public /* synthetic */ eg50(String str, String str2, String str3, fg50 fg50Var, WebView webView, String str4, gg50 gg50Var) {
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.f = fg50Var;
        this.a = webView;
        this.e = str4;
        this.g = gg50Var;
    }
}
