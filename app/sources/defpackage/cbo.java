package defpackage;

import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class cbo extends v3 implements RandomAccess {
    public static final /* synthetic */ int e = 0;
    public final cs3[] c;
    public final int[] d;

    public cbo(cs3[] cs3VarArr, int[] iArr) {
        this.c = cs3VarArr;
        this.d = iArr;
    }

    @Override // defpackage.x1, java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof cs3) {
            return super.contains((cs3) obj);
        }
        return false;
    }

    @Override // defpackage.x1
    public final int d() {
        return this.c.length;
    }

    @Override // java.util.List
    public final Object get(int i) {
        return this.c[i];
    }

    @Override // defpackage.v3, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof cs3) {
            return super.indexOf((cs3) obj);
        }
        return -1;
    }

    @Override // defpackage.v3, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof cs3) {
            return super.lastIndexOf((cs3) obj);
        }
        return -1;
    }
}
