package defpackage;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class b9c {
    private final String source;
    private final String token;
    private final String tokenType;

    public /* synthetic */ b9c(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "facebook" : str, (i & 2) != 0 ? "access" : str2, str3);
    }

    public static /* synthetic */ b9c copy$default(b9c b9cVar, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = b9cVar.source;
        }
        if ((i & 2) != 0) {
            str2 = b9cVar.tokenType;
        }
        if ((i & 4) != 0) {
            str3 = b9cVar.token;
        }
        return b9cVar.copy(str, str2, str3);
    }

    public final String component1() {
        return this.source;
    }

    public final String component2() {
        return this.tokenType;
    }

    public final String component3() {
        return this.token;
    }

    public final b9c copy(String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        return new b9c(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b9c)) {
            return false;
        }
        b9c b9cVar = (b9c) obj;
        return Intrinsics.f(this.source, b9cVar.source) && Intrinsics.f(this.tokenType, b9cVar.tokenType) && Intrinsics.f(this.token, b9cVar.token);
    }

    public final String getSource() {
        return this.source;
    }

    public final String getToken() {
        return this.token;
    }

    public final String getTokenType() {
        return this.tokenType;
    }

    public int hashCode() {
        return this.token.hashCode() + fbu.a(this.source.hashCode() * 31, 31, this.tokenType);
    }

    public String toString() {
        String str = this.source;
        String str2 = this.tokenType;
        return u.p(rr4.w("FacebookTokenUploadForm(source=", str, ", tokenType=", str2, ", token="), this.token, ")");
    }

    public b9c(String str, String str2, String str3) {
        d6e.y(str, str2, str3);
        this.source = str;
        this.tokenType = str2;
        this.token = str3;
    }
}
