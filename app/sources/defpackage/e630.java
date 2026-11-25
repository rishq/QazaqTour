package defpackage;

import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class e630 extends ContentObserver {
    public final /* synthetic */ sm3 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e630(sm3 sm3Var, Handler handler) {
        super(handler);
        this.a = sm3Var;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z, Uri uri) {
        this.a.mo44trySendJP2dKIU(Unit.a);
    }
}
