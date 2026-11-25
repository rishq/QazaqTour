package defpackage;

import android.app.Notification;
import android.app.RemoteInput;
import android.content.Context;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.RemoteViews;
import androidx.core.graphics.drawable.IconCompat;
import io.ktor.http.LinkHeader;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class q8n implements v7n {
    public final Context a;
    public final Notification.Builder b;
    public final d8n c;
    public final Bundle d = new Bundle();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v5, types: [android.graphics.drawable.Icon] */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v4, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r3v33, types: [android.content.res.Resources] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v2, types: [android.content.Context, android.content.res.Resources] */
    /* JADX WARN: Type inference failed for: r8v8 */
    public q8n(d8n d8nVar) {
        byte b;
        Bundle[] bundleArr;
        int i;
        int i2;
        this.c = d8nVar;
        Context context = d8nVar.a;
        ArrayList arrayList = d8nVar.d;
        this.a = context;
        Notification.Builder builder = new Notification.Builder(context, d8nVar.C);
        this.b = builder;
        Notification notification = d8nVar.G;
        ?? r8 = 0;
        builder.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, null).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(d8nVar.e).setContentText(d8nVar.f).setContentInfo(null).setContentIntent(d8nVar.h).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(null, (notification.flags & 128) != 0).setNumber(d8nVar.j).setProgress(d8nVar.p, d8nVar.q, false);
        IconCompat iconCompat = d8nVar.i;
        builder.setLargeIcon(iconCompat == null ? null : nh60.v(iconCompat, context));
        builder.setSubText(d8nVar.o).setUsesChronometer(d8nVar.m).setPriority(d8nVar.k);
        for (z7n z7nVar : d8nVar.b) {
            IconCompat iconCompatB = z7nVar.b;
            if (iconCompatB == null && (i2 = z7nVar.f) != 0) {
                iconCompatB = IconCompat.b(r8, "", i2);
                z7nVar.b = iconCompatB;
            }
            boolean z = z7nVar.d;
            Bundle bundle = z7nVar.a;
            ?? r16 = r8;
            Notification.Action.Builder builder2 = new Notification.Action.Builder((Icon) (iconCompatB != null ? nh60.v(iconCompatB, r8) : r8), z7nVar.g, z7nVar.h);
            jzs[] jzsVarArr = z7nVar.c;
            if (jzsVarArr != null) {
                int length = jzsVarArr.length;
                RemoteInput[] remoteInputArr = new RemoteInput[length];
                if (jzsVarArr.length > 0) {
                    jzs jzsVar = jzsVarArr[0];
                    throw r16;
                }
                for (int i3 = 0; i3 < length; i3++) {
                    builder2.addRemoteInput(remoteInputArr[i3]);
                }
            }
            Bundle bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
            bundle2.putBoolean("android.support.allowGeneratedReplies", z);
            builder2.setAllowGeneratedReplies(z);
            bundle2.putInt("android.support.action.semanticAction", 0);
            builder2.setSemanticAction(0);
            int i4 = Build.VERSION.SDK_INT;
            if (i4 >= 29) {
                j61.s0(builder2);
            }
            if (i4 >= 31) {
                t41.p(builder2);
            }
            bundle2.putBoolean("android.support.action.showsUserInterface", z7nVar.e);
            builder2.addExtras(bundle2);
            this.b.addAction(builder2.build());
            r8 = r16;
        }
        ?? r17 = r8;
        Bundle bundle3 = d8nVar.w;
        if (bundle3 != null) {
            this.d.putAll(bundle3);
        }
        this.b.setShowWhen(d8nVar.l);
        this.b.setLocalOnly(d8nVar.u);
        this.b.setGroup(d8nVar.r);
        this.b.setSortKey(d8nVar.t);
        this.b.setGroupSummary(d8nVar.s);
        this.b.setCategory(d8nVar.v);
        this.b.setColor(d8nVar.x);
        this.b.setVisibility(d8nVar.y);
        this.b.setPublicVersion(d8nVar.z);
        this.b.setSound(notification.sound, notification.audioAttributes);
        ArrayList arrayList2 = d8nVar.J;
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                this.b.addPerson((String) it.next());
            }
        }
        if (arrayList.size() > 0) {
            Bundle bundle4 = d8nVar.w;
            if (bundle4 == null) {
                bundle4 = new Bundle();
                d8nVar.w = bundle4;
            }
            Bundle bundle5 = bundle4.getBundle("android.car.EXTENSIONS");
            bundle5 = bundle5 == null ? new Bundle() : bundle5;
            Bundle bundle6 = new Bundle(bundle5);
            Bundle bundle7 = new Bundle();
            int i5 = 0;
            while (i5 < arrayList.size()) {
                String string = Integer.toString(i5);
                z7n z7nVar2 = (z7n) arrayList.get(i5);
                Bundle bundle8 = new Bundle();
                IconCompat iconCompatB2 = z7nVar2.b;
                if (iconCompatB2 == null && (i = z7nVar2.f) != 0) {
                    iconCompatB2 = IconCompat.b(r17, "", i);
                    z7nVar2.b = iconCompatB2;
                }
                Bundle bundle9 = z7nVar2.a;
                bundle8.putInt("icon", iconCompatB2 != null ? iconCompatB2.c() : 0);
                bundle8.putCharSequence(LinkHeader.Parameters.Title, z7nVar2.g);
                bundle8.putParcelable("actionIntent", z7nVar2.h);
                Bundle bundle10 = bundle9 != null ? new Bundle(bundle9) : new Bundle();
                bundle10.putBoolean("android.support.allowGeneratedReplies", z7nVar2.d);
                bundle8.putBundle("extras", bundle10);
                jzs[] jzsVarArr2 = z7nVar2.c;
                if (jzsVarArr2 == null) {
                    bundleArr = null;
                } else {
                    bundleArr = new Bundle[jzsVarArr2.length];
                    if (jzsVarArr2.length > 0) {
                        jzs jzsVar2 = jzsVarArr2[0];
                        new Bundle();
                        throw null;
                    }
                }
                bundle8.putParcelableArray("remoteInputs", bundleArr);
                bundle8.putBoolean("showsUserInterface", z7nVar2.e);
                bundle8.putInt("semanticAction", 0);
                bundle7.putBundle(string, bundle8);
                i5++;
                arrayList = arrayList;
                r17 = 0;
            }
            bundle5.putBundle("invisible_actions", bundle7);
            bundle6.putBundle("invisible_actions", bundle7);
            Bundle bundle11 = d8nVar.w;
            if (bundle11 == null) {
                bundle11 = new Bundle();
                d8nVar.w = bundle11;
            }
            bundle11.putBundle("android.car.EXTENSIONS", bundle5);
            this.d.putBundle("android.car.EXTENSIONS", bundle6);
        }
        Icon icon = d8nVar.I;
        if (icon != null) {
            this.b.setSmallIcon(icon);
        }
        this.b.setExtras(d8nVar.w);
        this.b.setRemoteInputHistory(null);
        RemoteViews remoteViews = d8nVar.A;
        if (remoteViews != null) {
            this.b.setCustomContentView(remoteViews);
        }
        RemoteViews remoteViews2 = d8nVar.B;
        if (remoteViews2 != null) {
            this.b.setCustomBigContentView(remoteViews2);
        }
        this.b.setBadgeIconType(0);
        this.b.setSettingsText(null);
        this.b.setShortcutId(d8nVar.D);
        this.b.setTimeoutAfter(0L);
        this.b.setGroupAlertBehavior(0);
        if (!TextUtils.isEmpty(d8nVar.C)) {
            this.b.setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
        }
        for (j3q j3qVar : d8nVar.c) {
            Notification.Builder builder3 = this.b;
            j3qVar.getClass();
            builder3.addPerson(shj.Z(j3qVar));
        }
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 29) {
            j61.o0(this.b, d8nVar.F);
            j61.r0(this.b);
        }
        if (i6 >= 31 && (b = d8nVar.E) != 0) {
            t41.q(this.b, b);
        }
        if (i6 >= 36) {
            y7.h(this.b, d8nVar.g);
        }
        if (d8nVar.H) {
            int i7 = this.c.s ? 2 : 1;
            this.b.setVibrate(null);
            this.b.setSound(null);
            int i8 = notification.defaults & (-4);
            notification.defaults = i8;
            this.b.setDefaults(i8);
            if (TextUtils.isEmpty(this.c.r)) {
                this.b.setGroup("silent");
            }
            this.b.setGroupAlertBehavior(i7);
        }
    }
}
