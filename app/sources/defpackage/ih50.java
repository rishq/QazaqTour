package defpackage;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ih50 implements ng50 {
    public final /* synthetic */ byte a = 0;
    public final Context b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public ih50(Context context, Executor executor, iv40 iv40Var, ep50 ep50Var, pa50 pa50Var) {
        this.b = context;
        this.c = iv40Var;
        this.d = executor;
        this.e = ep50Var;
        this.f = pa50Var;
    }

    @Override // defpackage.ng50
    public final lpi a(zp50 zp50Var, fp50 fp50Var) {
        String string;
        byte b = this.a;
        Object obj = this.f;
        switch (b) {
            case 0:
                if (((Boolean) qb40.d.c.a(xa40.Fc)).booleanValue()) {
                    f000 f000VarA = ((pa50) obj).a();
                    f000VarA.B("action", "cstm_tbs_rndr");
                    f000VarA.Q();
                }
                try {
                    string = fp50Var.v.getString("tab_url");
                    break;
                } catch (Exception unused) {
                    string = null;
                }
                return ha50.h(f660.c, new hh50(this, string != null ? Uri.parse(string) : null, zp50Var, fp50Var, (hp50) zp50Var.b.d, (byte) 0), (Executor) this.d);
            default:
                ui50 ui50Var = new ui50(new View(this.b), null, new onu((byte) 26), (gp50) fp50Var.u.get(0));
                tnt tntVar = new tnt(zp50Var, fp50Var, (String) null);
                fv40 fv40Var = (fv40) ((py40) this.c);
                ev40 ev40Var = new ev40(fv40Var.d, fv40Var.e, tntVar, ui50Var);
                sb60 sb60Var = new sb60((w050) ev40Var.j.g(), (f150) ev40Var.m.g(), (p450) ev40Var.o.g(), (j450) ev40Var.x.g(), (mx40) ev40Var.e.g());
                ip50 ip50Var = fp50Var.s;
                wr50 wr50Var = (wr50) obj;
                sb60 sb60VarA = wr50Var.a(new sb60(wr50Var, ur50.CUSTOM_RENDER_SYN, (String) null, wr50.d, Collections.EMPTY_LIST, ((pp40) this.e).b(new im50(new m330(this, new db40(sb60Var, ip50Var.b, ip50Var.a), (byte) 19), (byte) 8))).C(), ur50.CUSTOM_RENDER_ACK);
                return new sb60((wr50) sb60VarA.h, sb60VarA.d, (String) null, (lpi) sb60VarA.e, (List) sb60VarA.f, ha50.h((lpi) sb60VarA.g, new li40(ha50.e(ev40Var.h()), (byte) 1), qp40.g)).C();
        }
    }

    @Override // defpackage.ng50
    public final boolean b(zp50 zp50Var, fp50 fp50Var) {
        String string;
        ip50 ip50Var;
        switch (this.a) {
            case 0:
                Context context = this.b;
                if (!(context instanceof Activity) || !hb40.a(context)) {
                    return false;
                }
                try {
                    string = fp50Var.v.getString("tab_url");
                    break;
                } catch (Exception unused) {
                    string = null;
                }
                return !TextUtils.isEmpty(string);
            default:
                return (((eb40) this.d) == null || (ip50Var = fp50Var.s) == null || ip50Var.a == null) ? false : true;
        }
    }

    public ih50(Context context, py40 py40Var, wr50 wr50Var, pp40 pp40Var, eb40 eb40Var) {
        this.b = context;
        this.c = py40Var;
        this.f = wr50Var;
        this.e = pp40Var;
        this.d = eb40Var;
    }
}
