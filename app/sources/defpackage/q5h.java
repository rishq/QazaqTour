package defpackage;

import java.lang.reflect.Member;
import java.lang.reflect.Type;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class q5h implements yw3 {
    public final /* synthetic */ r5h a;

    public q5h(r5h r5hVar) {
        this.a = r5hVar;
    }

    @Override // defpackage.yw3
    public final List a() {
        return y9a.b;
    }

    @Override // defpackage.yw3
    public final Member b() {
        return null;
    }

    @Override // defpackage.yw3
    public final boolean c() {
        return false;
    }

    @Override // defpackage.yw3
    public final Object call(Object[] objArr) {
        objArr.getClass();
        wra wraVar = this.a.e;
        int length = objArr.length;
        a().getClass();
        if (length == 0) {
            return wraVar;
        }
        a().getClass();
        wg3.i(length, "Callable expects 0 arguments, but ", " were provided.");
        return null;
    }

    @Override // defpackage.yw3
    public final Type getReturnType() {
        return p510.T(this.a.getReturnType());
    }
}
