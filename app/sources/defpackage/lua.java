package defpackage;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class lua implements y210 {
    public final mua b;
    public final String[] c;
    public final String d;

    public lua(mua muaVar, String... strArr) {
        muaVar.getClass();
        this.b = muaVar;
        this.c = strArr;
        String debugText = pta.ERROR_TYPE.getDebugText();
        String debugMessage = muaVar.getDebugMessage();
        Object[] objArrCopyOf = Arrays.copyOf(strArr, strArr.length);
        this.d = String.format(debugText, Arrays.copyOf(new Object[]{String.format(debugMessage, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length))}, 1));
    }

    @Override // defpackage.y210
    public final do4 C() {
        oua.a.getClass();
        return oua.c;
    }

    @Override // defpackage.y210
    public final boolean E() {
        return false;
    }

    @Override // defpackage.y210
    public final Collection c() {
        return y9a.b;
    }

    @Override // defpackage.y210
    public final zkh d() {
        v2y v2yVar = ol8.f;
        return gn1.I();
    }

    @Override // defpackage.y210
    public final List getParameters() {
        return y9a.b;
    }

    public final String toString() {
        return this.d;
    }
}
