package defpackage;

import com.alltrails.alltrails.community.notifications.NotificationsInboxFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ddn implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ NotificationsInboxFragment c;

    public /* synthetic */ ddn(NotificationsInboxFragment notificationsInboxFragment, byte b) {
        this.b = b;
        this.c = notificationsInboxFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        NotificationsInboxFragment notificationsInboxFragment = this.c;
        switch (b) {
            case 0:
                notificationsInboxFragment.b();
                return Unit.a;
            default:
                el20 el20Var = notificationsInboxFragment.f;
                if (el20Var != null) {
                    return el20Var;
                }
                Intrinsics.l("viewModelFactory");
                throw null;
        }
    }
}
