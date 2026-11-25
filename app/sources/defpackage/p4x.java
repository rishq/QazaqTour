package defpackage;

import com.google.android.gms.measurement.internal.zzbf;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class p4x implements Runnable {
    public final /* synthetic */ byte b = 0;
    public final Object c;
    public final Object d;
    public final Object e;

    public p4x(wbr wbrVar, o4x o4xVar, c9j c9jVar) {
        wbrVar.getClass();
        this.c = wbrVar;
        this.d = o4xVar;
        this.e = c9jVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.e;
        switch (b) {
            case 0:
                ((wbr) obj2).h((o4x) obj, (c9j) obj3);
                break;
            default:
                zn60 zn60Var = (zn60) obj3;
                zn60Var.b.e0();
                zn60Var.b.p((zzbf) obj2, (String) obj);
                break;
        }
    }

    public p4x(zn60 zn60Var, zzbf zzbfVar, String str) {
        this.c = zzbfVar;
        this.d = str;
        this.e = zn60Var;
    }
}
