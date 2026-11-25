package defpackage;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.SerializationException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class mla implements nla {
    public static final lla Companion = new lla();
    public final String a;
    public final SerializationException b;

    public /* synthetic */ mla() {
        this.a = null;
        this.b = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mla)) {
            return false;
        }
        mla mlaVar = (mla) obj;
        return Intrinsics.f(this.a, mlaVar.a) && Intrinsics.f(this.b, mlaVar.b);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        SerializationException serializationException = this.b;
        return iHashCode + (serializationException != null ? serializationException.hashCode() : 0);
    }

    public final String toString() {
        return "Unknown(type=" + this.a + ", cause=" + this.b + ")";
    }

    public mla(String str, SerializationException serializationException) {
        this.a = str;
        this.b = serializationException;
    }
}
