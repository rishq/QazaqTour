package defpackage;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class bxr extends cxr implements Serializable {
    public bxr(DefaultConstructorMarker defaultConstructorMarker) {
    }

    private final void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization is supported via proxy only");
    }

    private final Object writeReplace() {
        return axr.b;
    }

    @Override // defpackage.cxr
    public final int a(int i) {
        return cxr.c.a(i);
    }

    @Override // defpackage.cxr
    public final void b(byte[] bArr) {
        bArr.getClass();
        cxr.c.b(bArr);
    }

    @Override // defpackage.cxr
    public final byte[] c(int i, byte[] bArr) {
        bArr.getClass();
        cxr.c.c(i, bArr);
        return bArr;
    }

    @Override // defpackage.cxr
    public final double d() {
        return cxr.c.d();
    }

    @Override // defpackage.cxr
    public final int e() {
        return cxr.c.e();
    }

    @Override // defpackage.cxr
    public final int f(int i, int i2) {
        return cxr.c.f(i, i2);
    }

    @Override // defpackage.cxr
    public final long g() {
        return cxr.c.g();
    }

    @Override // defpackage.cxr
    public final long h(long j) {
        throw null;
    }

    @Override // defpackage.cxr
    public final long i(long j) {
        return cxr.c.i(j);
    }

    public final boolean j() {
        return cxr.c.j().nextBoolean();
    }
}
