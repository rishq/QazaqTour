package androidx.compose.foundation;

import defpackage.l7l;
import defpackage.lgl;
import defpackage.o7l;
import defpackage.put;
import defpackage.qk5;
import defpackage.rk5;
import defpackage.sig;
import defpackage.tig;
import defpackage.u;
import defpackage.wce;
import defpackage.y3e;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class a implements y3e {
    public final /* synthetic */ sig b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ String d;
    public final /* synthetic */ put e;
    public final /* synthetic */ Function0 f;

    public a(sig sigVar, boolean z, String str, put putVar, Function0 function0) {
        this.b = sigVar;
        this.c = z;
        this.d = str;
        this.e = putVar;
        this.f = function0;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        ((Number) obj3).intValue();
        wce wceVar = (wce) ((rk5) obj2);
        wceVar.F0(-1525724089);
        Object objO0 = wceVar.o0();
        if (objO0 == qk5.a) {
            objO0 = u.d(wceVar);
        }
        lgl lglVar = (lgl) objO0;
        o7l o7lVarD = tig.a(l7l.b, lglVar, this.b).d(new ClickableElement(lglVar, null, false, this.c, this.d, this.e, this.f));
        wceVar.w(false);
        return o7lVarD;
    }
}
