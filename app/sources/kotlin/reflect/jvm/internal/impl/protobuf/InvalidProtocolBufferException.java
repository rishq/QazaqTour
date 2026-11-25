package kotlin.reflect.jvm.internal.impl.protobuf;

import defpackage.s4;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public class InvalidProtocolBufferException extends IOException {
    public s4 b;

    public InvalidProtocolBufferException(String str) {
        super(str);
        this.b = null;
    }

    public static InvalidProtocolBufferException a() {
        return new InvalidProtocolBufferException("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either than the input has been truncated or that an embedded message misreported its own length.");
    }
}
