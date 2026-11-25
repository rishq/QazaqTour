package defpackage;

import android.text.TextUtils;
import java.lang.ref.WeakReference;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class m550 implements jf40 {
    public final /* synthetic */ byte b;
    public final WeakReference c;

    public /* synthetic */ m550(n550 n550Var, byte b) {
        this.b = b;
        switch (b) {
            case 1:
                this.c = new WeakReference(n550Var);
                break;
            default:
                this.c = new WeakReference(n550Var);
                break;
        }
    }

    @Override // defpackage.jf40
    public final void f(Object obj, Map map) {
        byte b = this.b;
        WeakReference weakReference = this.c;
        switch (b) {
            case 0:
                n550 n550Var = (n550) weakReference.get();
                if (n550Var != null) {
                    n450 n450Var = n550Var.i;
                    if ("_ac".equals((String) map.get("eventName"))) {
                        n550Var.h.f0();
                        if (((Boolean) qb40.d.c.a(xa40.sa)).booleanValue()) {
                            n450Var.p0();
                            if (!TextUtils.isEmpty((CharSequence) map.get("sccg"))) {
                                n450Var.C();
                            }
                        }
                    }
                    break;
                }
                break;
            default:
                n550 n550Var2 = (n550) weakReference.get();
                if (n550Var2 != null) {
                    n450 n450Var2 = n550Var2.i;
                    n550Var2.h.f0();
                    if (((Boolean) qb40.d.c.a(xa40.sa)).booleanValue()) {
                        n450Var2.p0();
                        if (!TextUtils.isEmpty((CharSequence) map.get("sccg"))) {
                            n450Var2.C();
                        }
                    }
                    break;
                }
                break;
        }
    }
}
