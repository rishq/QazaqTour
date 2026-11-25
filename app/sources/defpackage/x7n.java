package defpackage;

import android.app.NotificationChannel;
import android.app.NotificationChannelGroup;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class x7n {
    public final String a;
    public final CharSequence b;
    public final String c;

    public x7n(NotificationChannelGroup notificationChannelGroup) {
        List list = Collections.EMPTY_LIST;
        String id = notificationChannelGroup.getId();
        id.getClass();
        this.a = id;
        this.b = notificationChannelGroup.getName();
        this.c = notificationChannelGroup.getDescription();
        notificationChannelGroup.isBlocked();
        List<NotificationChannel> channels = notificationChannelGroup.getChannels();
        ArrayList arrayList = new ArrayList();
        for (NotificationChannel notificationChannel : channels) {
            if (this.a.equals(notificationChannel.getGroup())) {
                arrayList.add(new w7n(notificationChannel));
            }
        }
    }

    public final NotificationChannelGroup a() {
        NotificationChannelGroup notificationChannelGroup = new NotificationChannelGroup(this.a, this.b);
        notificationChannelGroup.setDescription(this.c);
        return notificationChannelGroup;
    }
}
