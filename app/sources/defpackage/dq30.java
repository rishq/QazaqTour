package defpackage;

import android.os.Bundle;
import com.google.android.gms.common.ConnectionResult;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class dq30 {
    public Boolean a;
    public boolean b;
    public final /* synthetic */ m33 c;
    public final int d;
    public final Bundle e;
    public final /* synthetic */ m33 f;

    public dq30(m33 m33Var, int i, Bundle bundle) {
        this.f = m33Var;
        Boolean bool = Boolean.TRUE;
        this.c = m33Var;
        this.a = bool;
        this.b = false;
        this.d = i;
        this.e = bundle;
    }

    public abstract boolean a();

    public abstract void b(ConnectionResult connectionResult);
}
