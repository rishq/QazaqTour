package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class pua extends z66 {
    public final String b;

    public pua(String str) {
        super(Unit.a);
        this.b = str;
    }

    @Override // defpackage.z66
    public final vmh a(z9l z9lVar) {
        z9lVar.getClass();
        return oua.c(mua.ERROR_CONSTANT_VALUE, this.b);
    }

    @Override // defpackage.z66
    public final Object b() {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.z66
    public final String toString() {
        return this.b;
    }
}
