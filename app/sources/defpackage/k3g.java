package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class k3g {
    public final /* synthetic */ byte a = 1;
    public String b;
    public int c;
    public final Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;

    public k3g(blh blhVar, b3l b3lVar, String[] strArr, String[] strArr2, String[] strArr3, String str, int i) {
        blhVar.getClass();
        this.d = blhVar;
        this.e = b3lVar;
        this.f = strArr;
        this.g = strArr2;
        this.h = strArr3;
        this.b = str;
        this.c = i;
    }

    public String toString() {
        switch (this.a) {
            case 1:
                return ((blh) this.d) + " version=" + ((b3l) this.e);
            default:
                return super.toString();
        }
    }

    public k3g(mey meyVar) {
        meyVar.getClass();
        this.d = meyVar;
        this.h = m3g.a;
    }
}
