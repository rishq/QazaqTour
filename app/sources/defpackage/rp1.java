package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;
import com.qazaqtour.qazaqtour.R;
import java.util.UUID;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class rp1 implements iyo, p0f {
    public final Context b;

    public /* synthetic */ rp1(Context context) {
        this.b = context;
    }

    @Override // defpackage.iyo
    public u7f C(Object obj) {
        njc njcVar = (njc) obj;
        njcVar.getClass();
        if (njcVar instanceof kjc) {
            return new q85((kjc) njcVar);
        }
        if (njcVar instanceof mjc) {
            return new cg20(this.b, R.dimen.space_16);
        }
        if (njcVar instanceof ljc) {
            UUID.randomUUID().getLeastSignificantBits();
            return new cg20(0.0f);
        }
        k530.a();
        return null;
    }

    @Override // defpackage.p0f
    public Object get() {
        return (ConnectivityManager) this.b.getSystemService("connectivity");
    }

    @Override // defpackage.iyo
    public Object s(u7f u7fVar, Object obj) {
        ((njc) obj).getClass();
        return Unit.a;
    }
}
