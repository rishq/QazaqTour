package defpackage;

import android.net.Uri;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class i5g implements bvc {
    public final xvh a;
    public final xvh b;
    public final boolean c;

    public i5g(xvh xvhVar, xvh xvhVar2, boolean z) {
        this.a = xvhVar;
        this.b = xvhVar2;
        this.c = z;
    }

    @Override // defpackage.bvc
    public final cvc a(Object obj, dbo dboVar) {
        Uri uri = (Uri) obj;
        if (!Intrinsics.f(uri.getScheme(), "http") && !Intrinsics.f(uri.getScheme(), "https")) {
            return null;
        }
        return new l5g(uri.toString(), dboVar, this.a, this.b, this.c);
    }
}
