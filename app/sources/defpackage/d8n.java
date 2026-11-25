package defpackage;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Icon;
import android.os.Bundle;
import android.widget.RemoteViews;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class d8n {
    public RemoteViews A;
    public RemoteViews B;
    public String C;
    public String D;
    public byte E;
    public final boolean F;
    public final Notification G;
    public boolean H;
    public Icon I;
    public final ArrayList J;
    public final Context a;
    public final ArrayList b;
    public final ArrayList c;
    public final ArrayList d;
    public CharSequence e;
    public CharSequence f;
    public String g;
    public PendingIntent h;
    public IconCompat i;
    public int j;
    public int k;
    public boolean l;
    public boolean m;
    public p8n n;
    public CharSequence o;
    public int p;
    public int q;
    public String r;
    public boolean s;
    public String t;
    public boolean u;
    public String v;
    public Bundle w;
    public int x;
    public int y;
    public Notification z;

    public d8n(Context context, String str) {
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.l = true;
        this.u = false;
        this.x = 0;
        this.y = 0;
        this.E = (byte) 0;
        Notification notification = new Notification();
        this.G = notification;
        this.a = context;
        this.C = str;
        notification.when = System.currentTimeMillis();
        notification.audioStreamType = -1;
        this.k = 0;
        this.J = new ArrayList();
        this.F = true;
    }

    public static CharSequence e(CharSequence charSequence) {
        return (charSequence != null && charSequence.length() > 5120) ? charSequence.subSequence(0, 5120) : charSequence;
    }

    public final void a(int i, PendingIntent pendingIntent, String str) {
        this.b.add(new z7n(i, str, pendingIntent));
    }

    public final void b(z7n z7nVar) {
        this.b.add(z7nVar);
    }

    public final Notification c() {
        Bundle bundle;
        RemoteViews remoteViewsMakeHeadsUpContentView;
        RemoteViews remoteViewsMakeBigContentView;
        q8n q8nVar = new q8n(this);
        d8n d8nVar = q8nVar.c;
        p8n p8nVar = d8nVar.n;
        if (p8nVar != null) {
            p8nVar.apply(q8nVar);
        }
        RemoteViews remoteViewsMakeContentView = p8nVar != null ? p8nVar.makeContentView(q8nVar) : null;
        Notification notificationBuild = q8nVar.b.build();
        if (remoteViewsMakeContentView != null) {
            notificationBuild.contentView = remoteViewsMakeContentView;
        } else {
            RemoteViews remoteViews = d8nVar.A;
            if (remoteViews != null) {
                notificationBuild.contentView = remoteViews;
            }
        }
        if (p8nVar != null && (remoteViewsMakeBigContentView = p8nVar.makeBigContentView(q8nVar)) != null) {
            notificationBuild.bigContentView = remoteViewsMakeBigContentView;
        }
        if (p8nVar != null && (remoteViewsMakeHeadsUpContentView = d8nVar.n.makeHeadsUpContentView(q8nVar)) != null) {
            notificationBuild.headsUpContentView = remoteViewsMakeHeadsUpContentView;
        }
        if (p8nVar != null && (bundle = notificationBuild.extras) != null) {
            p8nVar.addCompatExtras(bundle);
        }
        return notificationBuild;
    }

    public final void d() {
        this.b.clear();
    }

    public final void f(boolean z) {
        l(16, z);
    }

    public final void g(String str) {
        this.v = str;
    }

    public final void h(String str) {
        this.C = str;
    }

    public final void i(PendingIntent pendingIntent) {
        this.h = pendingIntent;
    }

    public final void j(CharSequence charSequence) {
        this.f = e(charSequence);
    }

    public final void k(CharSequence charSequence) {
        this.e = e(charSequence);
    }

    public final void l(int i, boolean z) {
        Notification notification = this.G;
        if (z) {
            notification.flags = i | notification.flags;
        } else {
            notification.flags = (~i) & notification.flags;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void m(int i) {
        this.E = i;
    }

    public final void n(String str) {
        this.r = str;
    }

    public final void o(Bitmap bitmap) {
        IconCompat iconCompat;
        if (bitmap == null) {
            iconCompat = null;
        } else {
            IconCompat iconCompat2 = new IconCompat(1);
            iconCompat2.b = bitmap;
            iconCompat = iconCompat2;
        }
        this.i = iconCompat;
    }

    public final void p() {
        this.u = true;
    }

    public final void q() {
        l(2, true);
    }

    public final void r() {
        l(8, true);
    }

    public final void s(int i) {
        this.k = i;
    }

    public final void t(int i, int i2) {
        this.p = i;
        this.q = i2;
    }

    public final void u() {
        this.H = true;
    }

    public final void v(int i) {
        this.G.icon = i;
    }

    public final void w(String str) {
        this.t = str;
    }

    public final void x(p8n p8nVar) {
        if (this.n != p8nVar) {
            this.n = p8nVar;
            if (p8nVar != null) {
                p8nVar.setBuilder(this);
            }
        }
    }

    public final void y(String str) {
        this.G.tickerText = e(str);
    }

    public final void z(long j) {
        this.G.when = j;
    }

    public d8n(Context context) {
        this(context, null);
    }
}
