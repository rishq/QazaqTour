package defpackage;

import ch.qos.logback.core.CoreConstants;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class vra extends qjq {
    public final kmv m;
    public final v2y n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vra(String str, int i) {
        super(str, null, i);
        str.getClass();
        this.m = kmv.u;
        this.n = myh.b(new ura(i, str, this));
    }

    @Override // defpackage.qjq, defpackage.emv
    public final al6 b() {
        return this.m;
    }

    @Override // defpackage.qjq
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof emv)) {
            return false;
        }
        emv emvVar = (emv) obj;
        return emvVar.b() == kmv.u && Intrinsics.f(this.a, emvVar.i()) && Intrinsics.f(yg8.o(this), yg8.o(emvVar));
    }

    @Override // defpackage.qjq, defpackage.emv
    public final emv h(int i) {
        return ((emv[]) this.n.getValue())[i];
    }

    @Override // defpackage.qjq
    public final int hashCode() {
        int iHashCode = this.a.hashCode();
        hmv hmvVar = new hmv(this);
        int iHashCode2 = 1;
        while (hmvVar.hasNext()) {
            int i = iHashCode2 * 31;
            String str = (String) hmvVar.next();
            iHashCode2 = i + (str != null ? str.hashCode() : 0);
        }
        return (iHashCode * 31) + iHashCode2;
    }

    @Override // defpackage.qjq
    public final String toString() {
        return CollectionsKt.b0(new rm6(this, (byte) 2), ", ", u.o(new StringBuilder(), this.a, CoreConstants.LEFT_PARENTHESIS_CHAR), ")", null, 56);
    }
}
