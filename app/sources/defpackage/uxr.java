package defpackage;

import com.mapbox.common.Cancelable;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class uxr implements fj9 {
    public final /* synthetic */ els a;
    public final /* synthetic */ Cancelable b;
    public final /* synthetic */ Cancelable c;
    public final /* synthetic */ Cancelable d;
    public final /* synthetic */ uhl e;
    public final /* synthetic */ String f;

    public uxr(els elsVar, Cancelable cancelable, Cancelable cancelable2, Cancelable cancelable3, uhl uhlVar, String str) {
        this.a = elsVar;
        this.b = cancelable;
        this.c = cancelable2;
        this.d = cancelable3;
        this.e = uhlVar;
        this.f = str;
    }

    @Override // defpackage.fj9
    public final void dispose() {
        m7h m7hVar = (m7h) this.a.b;
        if (m7hVar != null) {
            m7hVar.a(null);
        }
        this.b.cancel();
        this.c.cancel();
        this.d.cancel();
        ((Function2) this.e.getValue()).invoke(this.f, Boolean.FALSE);
    }
}
