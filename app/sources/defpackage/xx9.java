package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class xx9 implements s96 {
    public final /* synthetic */ byte a;
    public Object b;

    public /* synthetic */ xx9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // defpackage.s96
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                ((s96) this.b).getClass();
                ((s96) this.b).accept(obj);
                return;
            case 1:
                tqd tqdVar = (tqd) obj;
                if (tqdVar == null) {
                    tqdVar = new tqd(-3);
                }
                ((i550) this.b).v(tqdVar);
                return;
            case 2:
                tqd tqdVar2 = (tqd) obj;
                synchronized (uqd.c) {
                    try {
                        obw obwVar = uqd.d;
                        ArrayList arrayList = (ArrayList) obwVar.get((String) this.b);
                        if (arrayList == null) {
                            return;
                        }
                        obwVar.remove((String) this.b);
                        for (int i = 0; i < arrayList.size(); i++) {
                            ((s96) arrayList.get(i)).accept(tqdVar2);
                        }
                        return;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            case 3:
                db3 db3Var = (db3) obj;
                ArrayList arrayList2 = new ArrayList();
                new ArrayList();
                ge5 ge5Var = (ge5) ((xi50) this.b).c;
                db3Var.getClass();
                ge5Var.S(new hcr(db3Var, arrayList2));
                return;
            default:
                ((kx50) this.b).o((db3) obj);
                return;
        }
    }
}
