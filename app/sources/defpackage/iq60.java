package defpackage;

import android.app.Service;
import android.os.Bundle;
import android.text.TextUtils;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class iq60 implements c060, oy60 {
    public final Object b;

    public /* synthetic */ iq60(Object obj) {
        this.b = obj;
    }

    public void a(ay50 ay50Var) {
        d9b d9bVar = (d9b) this.b;
        String str = ay50Var.b;
        int i = ay50Var.a;
        if (!TextUtils.isEmpty(str)) {
            if (!((Boolean) qb40.d.c.a(xa40.eb)).booleanValue()) {
                d9bVar.c = str;
            }
        }
        switch (i) {
            case 8152:
                d9bVar.s("onLMDOverlayOpened", new HashMap());
                break;
            case 8153:
                d9bVar.s("onLMDOverlayClicked", new HashMap());
                break;
            case 8155:
                d9bVar.s("onLMDOverlayClose", new HashMap());
                break;
            case 8157:
                d9bVar.c = null;
                d9bVar.d = null;
                d9bVar.b = false;
                break;
            case 8160:
            case 8161:
            case 8162:
                HashMap map = new HashMap();
                map.put("error", String.valueOf(i));
                d9bVar.s("onLMDOverlayFailedToOpen", map);
                break;
        }
    }

    @Override // defpackage.c060
    /* JADX INFO: renamed from: b */
    public Object mo550b() {
        return Boolean.valueOf(((gr60) this.b).A);
    }

    public qc60 c() {
        qc60 qc60Var = ln60.a((Service) this.b, null, null).j;
        ln60.e(qc60Var);
        return qc60Var;
    }

    @Override // defpackage.oy60
    public void g(String str, String str2, Bundle bundle) {
        boolean zIsEmpty = TextUtils.isEmpty(str);
        ax60 ax60Var = (ax60) this.b;
        if (!zIsEmpty) {
            ax60Var.m().d2(new hb4(this, str, str2, bundle, (byte) 17));
            return;
        }
        ln60 ln60Var = ax60Var.m;
        if (ln60Var != null) {
            qc60 qc60Var = ln60Var.j;
            ln60.e(qc60Var);
            qc60Var.h.a(str2, "AppId not known when logging event");
        }
    }
}
