package defpackage;

import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import kotlin.reflect.jvm.internal.impl.protobuf.UninitializedMessageException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class b5 {
    static {
        z5c z5cVar = z5c.b;
    }

    public final s4 a(ByteArrayInputStream byteArrayInputStream, z5c z5cVar) throws InvalidProtocolBufferException {
        s4 s4Var;
        try {
            int i = byteArrayInputStream.read();
            if (i == -1) {
                s4Var = null;
            } else {
                if ((i & 128) != 0) {
                    i &= ModuleDescriptor.MODULE_VERSION;
                    int i2 = 7;
                    while (true) {
                        if (i2 < 32) {
                            int i3 = byteArrayInputStream.read();
                            if (i3 == -1) {
                                throw InvalidProtocolBufferException.a();
                            }
                            i |= (i3 & ModuleDescriptor.MODULE_VERSION) << i2;
                            if ((i3 & 128) == 0) {
                                break;
                            }
                            i2 += 7;
                        } else {
                            while (true) {
                                if (i2 >= 64) {
                                    throw new InvalidProtocolBufferException("CodedInputStream encountered a malformed varint.");
                                }
                                int i4 = byteArrayInputStream.read();
                                if (i4 == -1) {
                                    throw InvalidProtocolBufferException.a();
                                }
                                if ((i4 & 128) == 0) {
                                    break;
                                }
                                i2 += 7;
                            }
                        }
                    }
                }
                hs4 hs4Var = new hs4(new r4(byteArrayInputStream, i));
                s4Var = (s4) b(hs4Var, z5cVar);
                try {
                    hs4Var.a(0);
                } catch (InvalidProtocolBufferException e) {
                    e.b = s4Var;
                    throw e;
                }
            }
            if (s4Var == null || s4Var.a()) {
                return s4Var;
            }
            InvalidProtocolBufferException invalidProtocolBufferExceptionA = new UninitializedMessageException().a();
            invalidProtocolBufferExceptionA.b = s4Var;
            throw invalidProtocolBufferExceptionA;
        } catch (IOException e2) {
            throw new InvalidProtocolBufferException(e2.getMessage());
        }
    }

    public abstract Object b(hs4 hs4Var, z5c z5cVar);
}
