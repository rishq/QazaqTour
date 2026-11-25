package defpackage;

import com.google.firebase.crashlytics.FirebaseCrashlytics;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class n75 extends skd {
    public final w7i g;
    public final io6 h;
    public final FirebaseCrashlytics i;
    public final String j;
    public final AtomicBoolean k;
    public final AtomicBoolean l;
    public y1x m;
    public y1x n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n75(w7i w7iVar, io6 io6Var, FirebaseCrashlytics firebaseCrashlytics, String str) {
        super(w7iVar, io6Var, firebaseCrashlytics, str);
        io6Var.getClass();
        this.g = w7iVar;
        this.h = io6Var;
        this.i = firebaseCrashlytics;
        this.j = str;
        this.k = new AtomicBoolean(false);
        this.l = new AtomicBoolean(false);
    }

    @Override // defpackage.skd
    public final void A(hyo hyoVar) {
        ln1.f0(this.g, this.h, null, new fl(hyoVar, this, null, (byte) 26), 2);
    }

    @Override // defpackage.skd
    public final String p() {
        return this.j;
    }
}
