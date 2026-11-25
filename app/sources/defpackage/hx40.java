package defpackage;

import android.text.TextUtils;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class hx40 implements jf40 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ix40 c;

    public /* synthetic */ hx40(ix40 ix40Var, byte b) {
        this.b = b;
        this.c = ix40Var;
    }

    @Override // defpackage.jf40
    public final void f(Object obj, Map map) {
        byte b = this.b;
        ix40 ix40Var = this.c;
        switch (b) {
            case 0:
                if (map != null) {
                    String str = (String) map.get("hashCode");
                    if (!TextUtils.isEmpty(str) && str.equals(ix40Var.a)) {
                        ix40Var.c.execute(new o340(this, (byte) 17));
                        break;
                    }
                }
                break;
            default:
                if (map != null) {
                    String str2 = (String) map.get("hashCode");
                    if (!TextUtils.isEmpty(str2) && str2.equals(ix40Var.a)) {
                        ix40Var.c.execute(new o340(this, (byte) 18));
                        break;
                    }
                }
                break;
        }
    }
}
