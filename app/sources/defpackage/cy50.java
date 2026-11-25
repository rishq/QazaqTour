package defpackage;

import android.os.Bundle;
import java.util.function.Consumer;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class cy50 implements Consumer {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ cy50(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                x860 x860Var = az50.c;
                ((Bundle) obj2).putString("sessionToken", str);
                break;
            case 1:
                x860 x860Var2 = az50.c;
                ((Bundle) obj2).putString("deeplinkUrl", str);
                break;
            case 2:
                x860 x860Var3 = az50.c;
                ((Bundle) obj2).putString("sessionToken", str);
                break;
            case 3:
                x860 x860Var4 = az50.c;
                ((Bundle) obj2).putString("appId", str);
                break;
            case 4:
                x860 x860Var5 = az50.c;
                ((Bundle) obj2).putString("thirdPartyAuthCallerId", str);
                break;
            case 5:
                x860 x860Var6 = az50.c;
                ((Bundle) obj2).putString("appId", str);
                break;
            case 6:
                x860 x860Var7 = az50.c;
                ((Bundle) obj2).putString("sessionToken", str);
                break;
            case 7:
                x860 x860Var8 = az50.c;
                ((Bundle) obj2).putString("appId", str);
                break;
            case 8:
                x860 x860Var9 = az50.c;
                ((Bundle) obj2).putString("adFieldEnifd", str);
                break;
            default:
                Bundle bundle = new Bundle();
                bundle.putString("mediaUrl", str);
                ((sp40) obj2).a(bundle);
                break;
        }
    }
}
