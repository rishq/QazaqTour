package defpackage;

import androidx.datastore.preferences.protobuf.InvalidProtocolBufferException;
import androidx.datastore.preferences.protobuf.UninitializedMessageException;
import androidx.datastore.preferences.protobuf.b;
import androidx.datastore.preferences.protobuf.c;
import androidx.datastore.preferences.protobuf.d;
import androidx.datastore.preferences.protobuf.e;
import java.io.IOException;
import java.io.InputStream;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class k0r extends e {
    private static final k0r DEFAULT_INSTANCE;
    private static volatile fpp PARSER = null;
    public static final int PREFERENCES_FIELD_NUMBER = 1;
    private xzj preferences_ = xzj.c;

    static {
        k0r k0rVar = new k0r();
        DEFAULT_INSTANCE = k0rVar;
        e.i(k0r.class, k0rVar);
    }

    public static i0r n() {
        return (i0r) ((nhe) DEFAULT_INSTANCE.b(xhe.NEW_BUILDER));
    }

    public static k0r o(InputStream inputStream) {
        bi4 cVar;
        k0r k0rVar = DEFAULT_INSTANCE;
        if (inputStream == null) {
            byte[] bArr = fwg.b;
            int length = bArr.length;
            cVar = new b(bArr, 0, length, false);
            try {
                cVar.k(length);
            } catch (InvalidProtocolBufferException e) {
                throw new IllegalArgumentException(e);
            }
        } else {
            cVar = new c(inputStream);
        }
        a6c a6cVarA = a6c.a();
        e eVarH = k0rVar.h();
        try {
            snr snrVar = snr.c;
            snrVar.getClass();
            kwu kwuVarA = snrVar.a(eVarH.getClass());
            d dVar = (d) cVar.d;
            if (dVar == null) {
                dVar = new d(cVar);
            }
            kwuVarA.f(eVarH, dVar, a6cVarA);
            kwuVarA.b(eVarH);
            if (e.e(eVarH, true)) {
                return (k0r) eVarH;
            }
            throw new UninitializedMessageException().a();
        } catch (InvalidProtocolBufferException e2) {
            if (e2.b) {
                throw new InvalidProtocolBufferException(e2.getMessage(), e2);
            }
            throw e2;
        } catch (UninitializedMessageException e3) {
            throw e3.a();
        } catch (IOException e4) {
            if (e4.getCause() instanceof InvalidProtocolBufferException) {
                throw ((InvalidProtocolBufferException) e4.getCause());
            }
            throw new InvalidProtocolBufferException(e4.getMessage(), e4);
        } catch (RuntimeException e5) {
            if (e5.getCause() instanceof InvalidProtocolBufferException) {
                throw ((InvalidProtocolBufferException) e5.getCause());
            }
            throw e5;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.e
    public final Object b(xhe xheVar) {
        fpp qheVar;
        switch (h0r.a[xheVar.ordinal()]) {
            case 1:
                return new k0r();
            case 2:
                return new i0r(DEFAULT_INSTANCE);
            case 3:
                return new izr(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"preferences_", j0r.a});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                fpp fppVar = PARSER;
                if (fppVar != null) {
                    return fppVar;
                }
                synchronized (k0r.class) {
                    try {
                        qheVar = PARSER;
                        if (qheVar == null) {
                            qheVar = new qhe();
                            PARSER = qheVar;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return qheVar;
            case 6:
                return (byte) 1;
            default:
                lr6.p();
            case 7:
                return null;
        }
    }

    public final Map l() {
        return Collections.unmodifiableMap(this.preferences_);
    }

    public final xzj m() {
        xzj xzjVar = this.preferences_;
        if (xzjVar.b) {
            return xzjVar;
        }
        xzj xzjVarB = xzjVar.b();
        this.preferences_ = xzjVarB;
        return xzjVarB;
    }
}
