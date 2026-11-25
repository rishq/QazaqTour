package defpackage;

import android.location.Location;
import android.os.RemoteException;
import com.google.android.gms.location.LocationResult;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class r550 extends v8j {
    public final /* synthetic */ hey a;
    public final /* synthetic */ zg50 b;

    public r550(zg50 zg50Var, hey heyVar) {
        this.a = heyVar;
        Objects.requireNonNull(zg50Var);
        this.b = zg50Var;
    }

    @Override // defpackage.v8j
    public final void onLocationResult(LocationResult locationResult) {
        List list = locationResult.b;
        int size = list.size();
        this.a.d(size == 0 ? null : (Location) list.get(size - 1));
        try {
            this.b.i(o41.s(this, "GetCurrentLocation"), false, new hey());
        } catch (RemoteException unused) {
        }
    }
}
