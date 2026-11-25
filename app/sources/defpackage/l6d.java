package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class l6d {
    public final int a;
    public final int b;

    public l6d(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public static k6d a(l6d l6dVar, rvg[] rvgVarArr) {
        return new k6d(l6dVar.a + l6dVar.b, rvgVarArr);
    }

    public static j6d b(l6d l6dVar) {
        return new j6d(l6dVar.a + l6dVar.b, 1);
    }

    public static j6d c() {
        return new j6d(0, 1);
    }

    public abstract Object d(int i);
}
