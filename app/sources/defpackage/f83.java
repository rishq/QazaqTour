package defpackage;

import android.app.Notification;
import android.content.Context;
import com.alltrails.alltrails.R;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class f83 implements lj {
    public final Context a;
    public final d8n b;
    public final dez c;

    public f83(Context context, d8n d8nVar, dez dezVar) {
        dezVar.getClass();
        this.a = context;
        this.b = d8nVar;
        this.c = dezVar;
    }

    @Override // defpackage.lj
    public final dez a() {
        return this.c;
    }

    @Override // defpackage.lj
    public final d8n b() {
        return this.b;
    }

    @Override // defpackage.lj
    public final Notification build() {
        eez trackRecorderStatus = this.c.getTrackRecorderStatus();
        eez eezVar = eez.PAUSED;
        Context context = this.a;
        d8n d8nVar = this.b;
        if (trackRecorderStatus == eezVar) {
            d8nVar.l(2, false);
            d8nVar.e = d8n.e(context.getString(R.string.record_notification_control_activity_paused));
            d8nVar.j(context.getString(R.string.record_notification_activity_content));
        } else {
            d8nVar.l(2, true);
            d8nVar.e = d8n.e(context.getString(R.string.record_notification_control_static_application_label));
            d8nVar.j(context.getString(R.string.record_notification_activity_content));
        }
        Notification notificationC = d8nVar.c();
        notificationC.getClass();
        return notificationC;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof f83) {
            f83 f83Var = (f83) obj;
            if (this.a.equals(f83Var.a) && this.b == f83Var.b && Intrinsics.f(this.c, f83Var.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "BasicNotification(context=" + this.a + ", builder=" + this.b + ", trackRecorderState=" + this.c + ")";
    }
}
