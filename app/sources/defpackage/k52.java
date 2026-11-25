package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class k52 extends l3 {
    public int d = -1;
    public final /* synthetic */ l52 e;

    public k52(l52 l52Var) {
        this.e = l52Var;
    }

    @Override // defpackage.l3
    public final void a() {
        int i;
        Object[] objArr;
        do {
            i = this.d + 1;
            this.d = i;
            objArr = this.e.b;
            if (i >= objArr.length) {
                break;
            }
        } while (objArr[i] == null);
        if (i >= objArr.length) {
            this.b = (byte) 2;
            return;
        }
        Object obj = objArr[i];
        obj.getClass();
        this.c = obj;
        this.b = (byte) 1;
    }
}
