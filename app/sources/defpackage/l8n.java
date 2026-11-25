package defpackage;

import android.app.Notification;
import android.app.Person;
import android.os.Bundle;
import android.text.TextUtils;
import ch.qos.logback.core.joran.action.Action;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class l8n extends p8n {
    public final ArrayList a = new ArrayList();
    public final ArrayList b = new ArrayList();
    public final j3q c;
    public Boolean d;

    public l8n(j3q j3qVar) {
        if (TextUtils.isEmpty(j3qVar.a)) {
            k530.l("User's name must not be empty.");
            throw null;
        }
        this.c = j3qVar;
    }

    @Override // defpackage.p8n
    public final void addCompatExtras(Bundle bundle) {
        super.addCompatExtras(bundle);
        j3q j3qVar = this.c;
        bundle.putCharSequence("android.selfDisplayName", j3qVar.a);
        Bundle bundle2 = new Bundle();
        bundle2.putCharSequence("name", j3qVar.a);
        bundle2.putBundle("icon", null);
        bundle2.putString("uri", j3qVar.b);
        bundle2.putString(Action.KEY_ATTRIBUTE, j3qVar.c);
        bundle2.putBoolean("isBot", j3qVar.d);
        bundle2.putBoolean("isImportant", j3qVar.e);
        bundle.putBundle("android.messagingStyleUser", bundle2);
        bundle.putCharSequence("android.hiddenConversationTitle", null);
        ArrayList arrayList = this.a;
        if (!arrayList.isEmpty()) {
            bundle.putParcelableArray("android.messages", k8n.a(arrayList));
        }
        ArrayList arrayList2 = this.b;
        if (!arrayList2.isEmpty()) {
            bundle.putParcelableArray("android.messages.historic", k8n.a(arrayList2));
        }
        Boolean bool = this.d;
        if (bool != null) {
            bundle.putBoolean("android.isGroupConversation", bool.booleanValue());
        }
    }

    @Override // defpackage.p8n
    public final void apply(v7n v7nVar) {
        Boolean bool;
        d8n d8nVar = this.mBuilder;
        boolean zBooleanValue = false;
        if ((d8nVar == null || d8nVar.a.getApplicationInfo().targetSdkVersion >= 28 || this.d != null) && (bool = this.d) != null) {
            zBooleanValue = bool.booleanValue();
        }
        this.d = Boolean.valueOf(zBooleanValue);
        j3q j3qVar = this.c;
        j3qVar.getClass();
        Notification.MessagingStyle messagingStyleA = i8n.a(shj.Z(j3qVar));
        Iterator it = this.a.iterator();
        while (true) {
            Person personZ = null;
            if (!it.hasNext()) {
                break;
            }
            k8n k8nVar = (k8n) it.next();
            j3q j3qVar2 = k8nVar.c;
            CharSequence charSequence = k8nVar.a;
            long j = k8nVar.b;
            if (j3qVar2 != null) {
                personZ = shj.Z(j3qVar2);
            }
            g8n.a(messagingStyleA, j8n.b(charSequence, j, personZ));
        }
        for (k8n k8nVar2 : this.b) {
            j3q j3qVar3 = k8nVar2.c;
            h8n.a(messagingStyleA, j8n.b(k8nVar2.a, k8nVar2.b, j3qVar3 == null ? null : shj.Z(j3qVar3)));
        }
        this.d.getClass();
        g8n.b(messagingStyleA, null);
        i8n.b(messagingStyleA, this.d.booleanValue());
        messagingStyleA.setBuilder(((q8n) v7nVar).b);
    }

    @Override // defpackage.p8n
    public final String getClassName() {
        return "androidx.core.app.NotificationCompat$MessagingStyle";
    }
}
