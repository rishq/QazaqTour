package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.location.Geocoder;
import java.util.Locale;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class gke extends szr {
    public final Resources n;
    public Geocoder o;

    public gke(Context context, to6 to6Var) {
        Resources resources = context.getResources();
        resources.getClass();
        this.n = resources;
        Locale locale = Resources.getSystem().getConfiguration().getLocales().get(0);
        locale.getClass();
        this.o = new Geocoder(context, locale);
        Continuation continuation = null;
        uq50.O(new ced(a930.p(new lki(context, continuation, (byte) 12)), new hkd(this, context, continuation, (byte) 14), (byte) 2), to6Var);
    }

    public final qhn W(lcw lcwVar) {
        return new vf3(new e30((Object) lcwVar, (Object) this, (byte) 24), (byte) 2).E(tvu.a);
    }
}
