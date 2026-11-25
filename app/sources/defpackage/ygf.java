package defpackage;

import android.util.SparseArray;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ygf {
    public final jbz a;
    public final boolean b;
    public final boolean c;
    public final mop f;
    public byte[] g;
    public int h;
    public int i;
    public long j;
    public long l;
    public long p;
    public long q;
    public boolean r;
    public boolean s;
    public final SparseArray d = new SparseArray();
    public final SparseArray e = new SparseArray();
    public xgf m = new xgf();
    public xgf n = new xgf();
    public boolean k = false;
    public boolean o = false;

    public ygf(jbz jbzVar, boolean z, boolean z2) {
        this.a = jbzVar;
        this.b = z;
        this.c = z2;
        byte[] bArr = new byte[128];
        this.g = bArr;
        this.f = new mop(bArr, 0, 0);
        xgf xgfVar = this.n;
        xgfVar.b = false;
        xgfVar.a = false;
    }
}
