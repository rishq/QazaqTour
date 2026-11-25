package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class g2j extends bl20 {
    public static final ywd e = new ywd((byte) 1);
    public final yvw c = new yvw(0);
    public boolean d = false;

    @Override // defpackage.bl20
    public final void A6() {
        yvw yvwVar = this.c;
        int iD = yvwVar.d();
        for (int i = 0; i < iD; i++) {
            ((e2j) yvwVar.e(i)).l();
        }
        int i2 = yvwVar.e;
        Object[] objArr = yvwVar.d;
        for (int i3 = 0; i3 < i2; i3++) {
            objArr[i3] = null;
        }
        yvwVar.e = 0;
        yvwVar.b = false;
    }
}
