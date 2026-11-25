package defpackage;

import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class yt6 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ du6 c;
    public final /* synthetic */ String d;
    public final /* synthetic */ String e;

    public /* synthetic */ yt6(du6 du6Var, String str, String str2, byte b) {
        this.b = b;
        this.c = du6Var;
        this.d = str;
        this.e = str2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        String str = this.e;
        String str2 = this.d;
        du6 du6Var = this.c;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                num.getClass();
                int iIntValue = num.intValue() + 1;
                fy10 fy10Var = new fy10();
                fy10Var.setType(fy10.b.USER_CUSTOM);
                fy10Var.setName(str2);
                fy10Var.setDescription(str);
                fy10Var.setMarkedForSync(true);
                fy10Var.setOrder(Integer.valueOf(iIntValue));
                fy10Var.setUserId(du6Var.c.k.p());
                fy10Var.setOwnerId(du6Var.c.k.p());
                return du6Var.e.o0(fy10Var);
            default:
                h220 h220Var = (h220) obj;
                h220Var.getClass();
                fy10 fy10Var2 = h220Var.a;
                fy10 fy10Var3 = new fy10();
                fy10Var3.setRemoteId(fy10Var2.getRemoteId());
                fy10Var3.setName(fy10Var2.getName());
                fy10Var3.setDescription(fy10Var2.getDescription());
                fy10Var3.setType(fy10Var2.getType());
                fy10Var3.setPrivacyLevel(fy10Var2.getPrivacyLevel());
                fy10Var3.setOwnerId(fy10Var2.getOwnerId());
                h220 h220Var2 = new h220(fy10Var3);
                List list = h220Var.b;
                list.getClass();
                h220Var2.b = list;
                fy10 fy10Var4 = h220Var.a;
                fy10Var4.setMarkedForSync(true);
                fy10Var4.setName(str2);
                fy10Var4.setDescription(str);
                return new qin(du6Var.e.o0(fy10Var4), new p36(new z64(h220Var2, (byte) 16), (byte) 28), (byte) 0);
        }
    }
}
