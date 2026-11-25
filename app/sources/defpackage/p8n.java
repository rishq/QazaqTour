package defpackage;

import android.os.Bundle;
import android.widget.RemoteViews;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class p8n {
    CharSequence mBigContentTitle;
    protected d8n mBuilder;
    CharSequence mSummaryText;
    boolean mSummaryTextSet = false;

    public void addCompatExtras(Bundle bundle) {
        if (this.mSummaryTextSet) {
            bundle.putCharSequence("android.summaryText", this.mSummaryText);
        }
        CharSequence charSequence = this.mBigContentTitle;
        if (charSequence != null) {
            bundle.putCharSequence("android.title.big", charSequence);
        }
        String className = getClassName();
        if (className != null) {
            bundle.putString("androidx.core.app.extra.COMPAT_TEMPLATE", className);
        }
    }

    public String getClassName() {
        return null;
    }

    public RemoteViews makeBigContentView(v7n v7nVar) {
        return null;
    }

    public RemoteViews makeContentView(v7n v7nVar) {
        return null;
    }

    public RemoteViews makeHeadsUpContentView(v7n v7nVar) {
        return null;
    }

    public void setBuilder(d8n d8nVar) {
        if (this.mBuilder != d8nVar) {
            this.mBuilder = d8nVar;
            if (d8nVar != null) {
                d8nVar.x(this);
            }
        }
    }

    public void apply(v7n v7nVar) {
    }
}
