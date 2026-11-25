package defpackage;

import com.alltrails.invalid.localmunity.notifications.NotificationsInboxFragment;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class cdn implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ NotificationsInboxFragment c;

    public /* synthetic */ cdn(NotificationsInboxFragment notificationsInboxFragment, byte b) {
        this.b = b;
        this.c = notificationsInboxFragment;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        NotificationsInboxFragment notificationsInboxFragment = this.c;
        long jLongValue = ((Long) obj).longValue();
        switch (b) {
            case 0:
                tcn tcnVar = notificationsInboxFragment.g;
                if (tcnVar != null) {
                    return new icn(jLongValue, tcnVar);
                }
                Intrinsics.l("notificationsResources");
                throw null;
            default:
                tcn tcnVar2 = notificationsInboxFragment.g;
                if (tcnVar2 != null) {
                    return new y8n(jLongValue, tcnVar2);
                }
                Intrinsics.l("notificationsResources");
                throw null;
        }
    }
}
