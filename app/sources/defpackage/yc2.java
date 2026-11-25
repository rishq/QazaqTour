package defpackage;

import android.content.Context;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class yc2 implements zrx {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Context c;

    public /* synthetic */ yc2(Context context, byte b) {
        this.b = b;
        this.c = context;
    }

    @Override // defpackage.zrx
    public final Object get() {
        nl8 nl8Var;
        byte b = this.b;
        Context context = this.c;
        switch (b) {
            case 0:
                return cd2.u(context);
            case 1:
                return new tb60(context);
            case 2:
                return new np8(new dm8(context, new nn8()), new zm8());
            case 3:
                return new ds8(context);
            default:
                cqs cqsVar = nl8.p;
                synchronized (nl8.class) {
                    nl8Var = nl8.v;
                    if (nl8Var == null) {
                        Context applicationContext = context == null ? null : context.getApplicationContext();
                        HashMap map = new HashMap(8);
                        map.put(0, 1000000L);
                        map.put(2, -9223372036854775807L);
                        map.put(3, -9223372036854775807L);
                        map.put(4, -9223372036854775807L);
                        map.put(5, -9223372036854775807L);
                        map.put(10, -9223372036854775807L);
                        map.put(9, -9223372036854775807L);
                        map.put(7, -9223372036854775807L);
                        nl8Var = new nl8(applicationContext, map);
                        nl8.v = nl8Var;
                    }
                    break;
                }
                return nl8Var;
        }
    }
}
