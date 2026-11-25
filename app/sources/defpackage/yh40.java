package defpackage;

import java.util.AbstractMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class yh40 implements eh40, xh40 {
    public final hh40 b;
    public final HashSet c = new HashSet();

    public yh40(hh40 hh40Var) {
        this.b = hh40Var;
    }

    @Override // defpackage.ih40
    public final void a(String str, String str2) {
        l(str + "(" + str2 + ");");
    }

    @Override // defpackage.ch40
    public final /* synthetic */ void b(String str, JSONObject jSONObject) {
        dh40.c(this, jSONObject);
    }

    @Override // defpackage.ch40
    public final void c(String str, Map map) {
        try {
            b("openIntentAsync", ua40.f.a.i((HashMap) map));
        } catch (JSONException unused) {
            zvz.W("Could not convert parameters to JSON.");
        }
    }

    @Override // defpackage.xh40
    public final void i(String str, jf40 jf40Var) {
        this.b.i(str, jf40Var);
        this.c.remove(new AbstractMap.SimpleEntry(str, jf40Var));
    }

    @Override // defpackage.xh40
    public final void k(String str, jf40 jf40Var) {
        this.b.k(str, jf40Var);
        this.c.add(new AbstractMap.SimpleEntry(str, jf40Var));
    }

    @Override // defpackage.eh40, defpackage.ih40
    public final void l(String str) {
        this.b.l(str);
    }

    @Override // defpackage.ih40
    public final void n(String str, JSONObject jSONObject) {
        a(str, jSONObject.toString());
    }
}
