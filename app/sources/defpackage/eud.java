package defpackage;

import android.app.Notification;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class eud {
    public final int a;
    public final Notification b;
    public final boolean c;

    public eud(int i, Notification notification, boolean z) {
        notification.getClass();
        this.a = i;
        this.b = notification;
        this.c = z;
    }

    public final int a() {
        return this.a;
    }

    public final Notification b() {
        return this.b;
    }

    public final boolean c() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eud)) {
            return false;
        }
        eud eudVar = (eud) obj;
        return this.a == eudVar.a && Intrinsics.f(this.b, eudVar.b) && this.c == eudVar.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + ((this.b.hashCode() + (Integer.hashCode(this.a) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ForegroundNotification(id=");
        sb.append(this.a);
        sb.append(", notification=");
        sb.append(this.b);
        sb.append(", isPlaceholder=");
        return u.m(")", sb, this.c);
    }
}
