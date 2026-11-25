package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class c5n {
    public final cil a = new cil(new o4n[16]);
    public final ygl b = new ygl(10);

    public boolean a(qjj qjjVar, guh guhVar, dyg dygVar, boolean z) {
        cil cilVar = this.a;
        Object[] objArr = cilVar.b;
        int i = cilVar.d;
        boolean z2 = false;
        for (int i2 = 0; i2 < i; i2++) {
            z2 = ((o4n) objArr[i2]).a(qjjVar, guhVar, dygVar, z) || z2;
        }
        return z2;
    }

    public void b(dyg dygVar) {
        cil cilVar = this.a;
        int i = cilVar.d;
        while (true) {
            i--;
            if (-1 >= i) {
                return;
            }
            if (((o4n) cilVar.b[i]).d.b == 0) {
                cilVar.n(i);
            }
        }
    }
}
