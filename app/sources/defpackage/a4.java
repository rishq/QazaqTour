package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class a4 extends x1 {
    public final /* synthetic */ byte b;
    public final b4 c;

    public /* synthetic */ a4(b4 b4Var, byte b) {
        this.b = b;
        this.c = b4Var;
    }

    @Override // defpackage.x1, java.util.Collection
    public final boolean contains(Object obj) {
        byte b = this.b;
        b4 b4Var = this.c;
        switch (b) {
            case 0:
                return b4Var.containsValue(obj);
            default:
                return ((r2q) b4Var).containsValue(obj);
        }
    }

    @Override // defpackage.x1
    public final int d() {
        byte b = this.b;
        b4 b4Var = this.c;
        switch (b) {
            case 0:
                return b4Var.c();
            default:
                return ((r2q) b4Var).f;
        }
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        byte b = this.b;
        b4 b4Var = this.c;
        switch (b) {
            case 0:
                return new y3(((x2q) b4Var.a()).iterator(), (byte) 1);
            default:
                zr00 zr00Var = ((r2q) b4Var).e;
                as00[] as00VarArr = new as00[8];
                for (int i = 0; i < 8; i++) {
                    as00VarArr[i] = new cs00((byte) 1);
                }
                return new a3q(zr00Var, as00VarArr);
        }
    }
}
