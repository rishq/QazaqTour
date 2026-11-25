package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class evt {
    public final /* synthetic */ byte a;
    public final boolean b;
    public final String c;

    public evt(byte[] bArr) {
        this.a = (byte) 3;
        Objects.requireNonNull(bArr);
        this.c = null;
        this.b = true;
    }

    public String toString() {
        switch (this.a) {
            case 2:
                String str = this.b ? "Applink" : "Unclassified";
                String str2 = this.c;
                if (str2 == null) {
                    return str;
                }
                return str + CoreConstants.LEFT_PARENTHESIS_CHAR + ((Object) str2) + CoreConstants.RIGHT_PARENTHESIS_CHAR;
            default:
                return super.toString();
        }
    }

    public evt(String str, boolean z) {
        this.a = (byte) 2;
        this.c = str;
        this.b = z;
    }

    public evt(String str) {
        this.a = (byte) 3;
        this.c = str;
        this.b = false;
    }

    public /* synthetic */ evt(byte b, String str, boolean z) {
        this.a = b;
        this.b = z;
        this.c = str;
    }
}
