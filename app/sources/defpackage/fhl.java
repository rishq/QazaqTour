package defpackage;

import android.app.Activity;
import android.content.Context;
import androidx.compose.runtime.b;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class fhl {
    public final String a;
    public final Context b;
    public final Activity c;
    public final uhl d;
    public foj e;

    public fhl(String str, Context context, Activity activity) {
        str.getClass();
        this.a = str;
        this.b = context;
        this.c = activity;
        this.d = b.d(a(), vlf.t);
    }

    public final hxp a() {
        String str = this.a;
        str.getClass();
        return szr.n(this.b, str) == 0 ? gxp.a : new fxp(szr.S(this.c, str));
    }

    public final hxp b() {
        return (hxp) ((nqw) this.d).getValue();
    }

    public final void c() {
        foj fojVar = this.e;
        Unit unit = null;
        if (fojVar != null) {
            fojVar.a(this.a, null);
            unit = Unit.a;
        }
        if (unit != null) {
            return;
        }
        k530.f("ActivityResultLauncher cannot be null");
    }
}
