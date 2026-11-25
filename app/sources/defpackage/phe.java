package defpackage;

import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.d;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class phe implements epp {
    public static final y5c b = y5c.a();
    public final d a;

    public phe(d dVar) {
        this.a = dVar;
    }

    public final d a(byte[] bArr, int i, int i2, y5c y5cVar) throws InvalidProtocolBufferException {
        d dVarR = this.a.r();
        try {
            rnr rnrVar = rnr.c;
            rnrVar.getClass();
            jwu jwuVarA = rnrVar.a(dVarR.getClass());
            jwuVarA.j(dVarR, bArr, i, i + i2, new u42(y5cVar));
            jwuVarA.b(dVarR);
            if (d.n(dVarR, true)) {
                return dVarR;
            }
            throw new InvalidProtocolBufferException(new UninitializedMessageException().getMessage());
        } catch (InvalidProtocolBufferException e) {
            if (e.b) {
                throw new InvalidProtocolBufferException(e.getMessage(), e);
            }
            throw e;
        } catch (UninitializedMessageException e2) {
            throw new InvalidProtocolBufferException(e2.getMessage());
        } catch (IOException e3) {
            if (e3.getCause() instanceof InvalidProtocolBufferException) {
                throw ((InvalidProtocolBufferException) e3.getCause());
            }
            throw new InvalidProtocolBufferException(e3.getMessage(), e3);
        } catch (IndexOutOfBoundsException unused) {
            throw InvalidProtocolBufferException.g();
        }
    }
}
