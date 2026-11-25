package defpackage;

import android.app.Notification;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class c8n extends p8n {
    public CharSequence a;

    public final void a(CharSequence charSequence) {
        this.a = d8n.e(charSequence);
    }

    @Override // defpackage.p8n
    public final void apply(v7n v7nVar) {
        Notification.BigTextStyle bigTextStyleBigText = new Notification.BigTextStyle(((q8n) v7nVar).b).setBigContentTitle(this.mBigContentTitle).bigText(this.a);
        if (this.mSummaryTextSet) {
            bigTextStyleBigText.setSummaryText(this.mSummaryText);
        }
    }

    public final void b(CharSequence charSequence) {
        this.mBigContentTitle = d8n.e(charSequence);
    }

    public final void c(CharSequence charSequence) {
        this.mSummaryText = d8n.e(charSequence);
        this.mSummaryTextSet = true;
    }

    @Override // defpackage.p8n
    public final String getClassName() {
        return "androidx.core.app.NotificationCompat$BigTextStyle";
    }
}
