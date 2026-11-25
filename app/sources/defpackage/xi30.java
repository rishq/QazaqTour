package defpackage;

import android.security.NetworkSecurityPolicy;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class xi30 extends v4e implements Function1 {
    public static final xi30 b = new xi30(1, hj30.class, "systemPermitsCleartextTo", "systemPermitsCleartextTo(Ljava/lang/String;)Z", 1);

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String str = (String) obj;
        return Boolean.valueOf((str == null || str.length() == 0) ? NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted() : NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(str));
    }
}
