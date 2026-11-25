package defpackage;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.util.Log;
import android.view.InputEvent;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class uok {
    public final tok a;

    public uok(tok tokVar) {
        this.a = tokVar;
    }

    public static final uok a(Context context) {
        context.getClass();
        StringBuilder sb = new StringBuilder("AdServicesInfo.version=");
        int i = Build.VERSION.SDK_INT;
        vo voVar = vo.a;
        sb.append(i >= 30 ? voVar.a() : 0);
        Log.d("MeasurementManager", sb.toString());
        tok tokVar = (i >= 30 ? voVar.a() : 0) >= 5 ? new tok(context) : null;
        if (tokVar != null) {
            return new uok(tokVar);
        }
        return null;
    }

    public lpi b() {
        return cd2.t(ln1.i(al6.J(pi9.b), null, new wdj((Object) this, (Continuation) null, (byte) 3), 3));
    }

    public lpi c(Uri uri, InputEvent inputEvent) {
        uri.getClass();
        return cd2.t(ln1.i(al6.J(pi9.b), null, new n0j(this, uri, inputEvent, null, (byte) 18), 3));
    }

    public lpi d(Uri uri) {
        uri.getClass();
        return cd2.t(ln1.i(al6.J(pi9.b), null, new v3k((Object) this, (Object) uri, (Continuation) null, (byte) 25), 3));
    }
}
