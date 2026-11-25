package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class tmg {
    public final /* synthetic */ byte a;
    public final s0g b;
    public final s0g c;
    public final s0g d;
    public final s0g e;
    public final Serializable f;

    /* JADX WARN: Multi-variable type inference failed */
    public tmg(tmg[] tmgVarArr) {
        byte b = 0;
        this.a = (byte) 0;
        this.f = tmgVarArr;
        int length = tmgVarArr.length;
        s0g[] s0gVarArr = new s0g[length];
        for (int i = 0; i < length; i++) {
            s0gVarArr[i] = ((tmg[]) this.f)[i].b();
        }
        byte b2 = 1;
        this.b = new s0g(new ag20(s0gVarArr, b), (byte) 1);
        int length2 = ((tmg[]) this.f).length;
        s0g[] s0gVarArr2 = new s0g[length2];
        for (int i2 = 0; i2 < length2; i2++) {
            s0gVarArr2[i2] = ((tmg[]) this.f)[i2].d();
        }
        this.c = new s0g(new r0g(s0gVarArr2, b), (byte) 0);
        int length3 = ((tmg[]) this.f).length;
        s0g[] s0gVarArr3 = new s0g[length3];
        for (int i3 = 0; i3 < length3; i3++) {
            s0gVarArr3[i3] = ((tmg[]) this.f)[i3].c();
        }
        this.d = new s0g(new ag20(s0gVarArr3, b2), (byte) 1);
        int length4 = ((tmg[]) this.f).length;
        s0g[] s0gVarArr4 = new s0g[length4];
        for (int i4 = 0; i4 < length4; i4++) {
            s0gVarArr4[i4] = ((tmg[]) this.f)[i4].a();
        }
        this.e = new s0g(new r0g(s0gVarArr4, b2), (byte) 0);
    }

    public final s0g a() {
        byte b = this.a;
        return this.e;
    }

    public final s0g b() {
        byte b = this.a;
        return this.b;
    }

    public final s0g c() {
        byte b = this.a;
        return this.d;
    }

    public final s0g d() {
        byte b = this.a;
        return this.c;
    }

    public final String toString() {
        byte b = this.a;
        Object obj = this.f;
        switch (b) {
            case 0:
                return w52.H((tmg[]) obj, null, "innermostOf(", ")", null, 57);
            default:
                return fbu.d(CoreConstants.RIGHT_PARENTHESIS_CHAR, "RectRulers(", (String) obj);
        }
    }

    public tmg(String str) {
        this.a = (byte) 1;
        this.f = str;
        this.b = new s0g(null, (byte) 1);
        this.c = new s0g(null, (byte) 0);
        this.d = new s0g(null, (byte) 1);
        this.e = new s0g(null, (byte) 0);
    }
}
