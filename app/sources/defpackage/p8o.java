package defpackage;

import android.net.ConnectivityManager;
import com.qazaqtour.model.MapIdentifier;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class p8o implements ygz {
    public final ygz b;
    public final ConnectivityManager c;
    public final z7b d;

    public p8o(zgz zgzVar, ConnectivityManager connectivityManager, z7b z7bVar) {
        zgzVar.getClass();
        connectivityManager.getClass();
        this.b = zgzVar;
        this.c = connectivityManager;
        this.d = z7bVar;
    }

    @Override // defpackage.ygz
    public final void D(MapIdentifier mapIdentifier, Integer num, q6p q6pVar) {
        ygz.H(this.b, mapIdentifier, num, 4);
    }

    @Override // defpackage.ygz
    public final void f(y60 y60Var, Integer num, boolean z) {
        y60Var.getClass();
        this.b.f(y60Var, num, z);
    }

    @Override // defpackage.ygz
    public final void k(long j) {
        this.b.k(j);
    }

    @Override // defpackage.ygz
    public final void z(y60 y60Var, Integer num, boolean z) {
        y60Var.getClass();
        if (yg8.J(this.c)) {
            this.b.z(y60Var, num, z);
        } else {
            this.d.invoke();
        }
    }
}
