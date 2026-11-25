package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import com.google.android.gms.tasks.Task;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class w140 extends s74 {
    public w140(Context context, j1f j1fVar) {
        super(context, null, j740.m, tx20.b, j1fVar);
    }

    @Override // defpackage.s74
    public final Task c(r74 r74Var, String str) {
        IntentFilter intentFilter = new IntentFilter("com.google.android.gms.wearable.CAPABILITY_CHANGED");
        intentFilter.addDataScheme("wear");
        intentFilter.addDataAuthority("*", null);
        if (!str.startsWith("/")) {
            str = "/".concat(str);
        }
        intentFilter.addDataPath(str, 0);
        tpi tpiVarQ = o41.q(getLooper(), r74Var, "CapabilityListener:".concat(str));
        e140 e140Var = new e140(r74Var, str);
        zps zpsVarA = aqs.a();
        zpsVarA.c = tpiVarQ;
        zpsVarA.a = new c9j(e140Var, tpiVarQ, new IntentFilter[]{intentFilter}, (byte) 23);
        zpsVarA.b = new fe20(e140Var, (byte) 5);
        zpsVarA.d = (short) 24013;
        return doRegisterEventListener(zpsVarA.a());
    }
}
