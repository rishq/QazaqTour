package defpackage;

import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class z1s extends pbt {
    public final /* synthetic */ byte b;
    public final long c;
    public final Object d;
    public final ym3 e;

    public /* synthetic */ z1s(Object obj, long j, ym3 ym3Var, byte b) {
        this.b = b;
        this.d = obj;
        this.c = j;
        this.e = ym3Var;
    }

    @Override // defpackage.pbt
    public final long contentLength() {
        switch (this.b) {
            case 0:
                break;
        }
        return this.c;
    }

    @Override // defpackage.pbt
    public final usk contentType() {
        byte b = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                String str = (String) obj;
                if (str == null) {
                    return null;
                }
                Pattern pattern = usk.e;
                try {
                    return eo1.s(str);
                } catch (IllegalArgumentException unused) {
                    return null;
                }
            default:
                return (usk) obj;
        }
    }

    @Override // defpackage.pbt
    public final ym3 source() {
        byte b = this.b;
        ym3 ym3Var = this.e;
        switch (b) {
            case 0:
                return (j1s) ym3Var;
            default:
                return ym3Var;
        }
    }
}
