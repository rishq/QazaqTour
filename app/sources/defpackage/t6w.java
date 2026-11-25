package defpackage;

import androidx.compose.runtime.b;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class t6w {
    public final uhl a;
    public final hqw b;
    public final uhl c;

    public t6w(tcq tcqVar) {
        vlf vlfVar = vlf.t;
        this.a = b.d(tcqVar, vlfVar);
        this.b = b.b(0);
        this.c = b.d(new fp9(0.0f), vlfVar);
    }

    public final int a(f7w f7wVar) {
        f7wVar.getClass();
        vcq vcqVar = (vcq) ((nqw) this.a).getValue();
        boolean zF = Intrinsics.f(vcqVar, ucq.a);
        hqw hqwVar = this.b;
        if (zF) {
            return hqwVar.g();
        }
        if (!(vcqVar instanceof tcq)) {
            k530.a();
            return 0;
        }
        if (f7wVar.ordinal() <= ((tcq) vcqVar).a.ordinal()) {
            return 0;
        }
        return hqwVar.g();
    }
}
