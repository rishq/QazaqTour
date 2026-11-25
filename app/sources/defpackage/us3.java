package defpackage;

import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class us3 extends pbt {
    public final th9 b;
    public final String c;
    public final String d;
    public final j1s e;

    public us3(th9 th9Var, String str, String str2) {
        this.b = th9Var;
        this.c = str;
        this.d = str2;
        this.e = new j1s(new lc3((tsw) th9Var.d.get(1), this));
    }

    @Override // defpackage.pbt
    public final long contentLength() {
        String str = this.d;
        if (str == null) {
            return -1L;
        }
        byte[] bArr = ua20.a;
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return -1L;
        }
    }

    @Override // defpackage.pbt
    public final usk contentType() {
        String str = this.c;
        if (str != null) {
            Pattern pattern = usk.e;
            try {
                return eo1.s(str);
            } catch (IllegalArgumentException unused) {
            }
        }
        return null;
    }

    @Override // defpackage.pbt
    public final ym3 source() {
        return this.e;
    }
}
