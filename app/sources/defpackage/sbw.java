package defpackage;

import android.os.ConditionVariable;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class sbw extends Thread {
    public final /* synthetic */ ConditionVariable b;
    public final /* synthetic */ tbw c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sbw(tbw tbwVar, ConditionVariable conditionVariable) {
        super("ExoPlayer:SimpleCacheInit");
        this.c = tbwVar;
        this.b = conditionVariable;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        synchronized (this.c) {
            this.b.open();
            this.c.g();
            this.c.b.getClass();
        }
    }
}
