package defpackage;

import android.content.Context;
import com.google.android.gms.appset.AppSetIdClient;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.a;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class cz60 extends k1f implements AppSetIdClient {
    public static final fi1 d = new fi1("AppSet.API", new qc40((byte) 1), new rh1());
    public final Context b;
    public final a c;

    public cz60(Context context, a aVar) {
        super(context, null, d, oh1.a0, j1f.c);
        this.b = context;
        this.c = aVar;
    }

    @Override // com.google.android.gms.appset.AppSetIdClient
    public final Task getAppSetIdInfo() {
        if (this.c.isGooglePlayServicesAvailable(this.b, 212800000) != 0) {
            return Tasks.c(new ApiException(new Status(17, null, null, null)));
        }
        fey feyVarBuilder = gey.builder();
        feyVarBuilder.c = new Feature[]{tf50.a};
        feyVarBuilder.a = new dwx();
        feyVarBuilder.b = false;
        feyVarBuilder.d = (short) 27601;
        return doRead(feyVarBuilder.a());
    }
}
