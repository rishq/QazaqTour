package defpackage;

import android.content.Context;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.internal.zab;
import com.google.android.gms.tasks.Task;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class dp30 extends k1f implements co30 {
    public static final fi1 b = new fi1("ClientNotification.API", new xm30((byte) 2), new rh1());

    public dp30(Context context) {
        super(context, null, b, oh1.a0, j1f.c);
    }

    public final Task c(zab zabVar) {
        fey feyVarBuilder = gey.builder();
        feyVarBuilder.c = new Feature[]{do30.b};
        feyVarBuilder.b = false;
        feyVarBuilder.a = new ug10(zabVar, (byte) 2);
        return doBestEffortWrite(feyVarBuilder.a());
    }
}
