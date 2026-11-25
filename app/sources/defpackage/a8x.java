package defpackage;

import android.net.Uri;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class a8x implements d98 {
    public final d98 b;
    public long c;
    public Uri d;
    public Map e;

    public a8x(d98 d98Var) {
        d98Var.getClass();
        this.b = d98Var;
        this.d = Uri.EMPTY;
        this.e = Collections.EMPTY_MAP;
    }

    @Override // defpackage.d98
    public final void close() {
        this.b.close();
    }

    @Override // defpackage.d98
    public final long e(j98 j98Var) {
        d98 d98Var = this.b;
        this.d = j98Var.a;
        this.e = Collections.EMPTY_MAP;
        try {
            return d98Var.e(j98Var);
        } finally {
            Uri uri = d98Var.getUri();
            if (uri != null) {
                this.d = uri;
            }
            this.e = d98Var.h();
        }
    }

    @Override // defpackage.d98
    public final Uri getUri() {
        return this.b.getUri();
    }

    @Override // defpackage.d98
    public final Map h() {
        return this.b.h();
    }

    @Override // defpackage.d98
    public final void n(nl8 nl8Var) {
        nl8Var.getClass();
        this.b.n(nl8Var);
    }

    @Override // defpackage.s88
    public final int read(byte[] bArr, int i, int i2) {
        int i3 = this.b.read(bArr, i, i2);
        if (i3 != -1) {
            this.c += (long) i3;
        }
        return i3;
    }
}
