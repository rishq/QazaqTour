package defpackage;

import android.os.Bundle;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class wp6 implements Callable {
    public final /* synthetic */ long b;
    public final /* synthetic */ xp6 c;

    public wp6(xp6 xp6Var, long j) {
        this.c = xp6Var;
        this.b = j;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Bundle bundle = new Bundle();
        bundle.putInt("fatal", 1);
        bundle.putLong("timestamp", this.b);
        this.c.k.g(bundle);
        return null;
    }
}
