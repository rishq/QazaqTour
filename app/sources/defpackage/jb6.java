package defpackage;

import com.qazaqtour.model.MapIdentifier;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class jb6 implements asj, azj, osy {
    public final qgn b;

    public jb6(qgn qgnVar) {
        qgnVar.getClass();
        this.b = qgnVar;
    }

    @Override // defpackage.osy
    public final ycd a() {
        return new dm(new cb6(new ucb(cn1.i(this.b), tos.a.b(tyj.class), (byte) 9), (byte) 1), (byte) 4);
    }

    @Override // defpackage.azj
    public final qin b(MapIdentifier mapIdentifier) {
        mapIdentifier.getClass();
        p36 p36Var = new p36(new z64(mapIdentifier, (byte) 15), (byte) 19);
        qgn qgnVar = this.b;
        qgnVar.getClass();
        return new qin(qgnVar, p36Var, (byte) 0);
    }

    @Override // defpackage.osy
    public final qgn c(MapIdentifier mapIdentifier) {
        mapIdentifier.getClass();
        return b(mapIdentifier);
    }

    @Override // defpackage.osy
    public final ycd d() {
        return new dm(new cb6(new ucb(cn1.i(this.b), tos.a.b(tyj.class), (byte) 9), (byte) 0), (byte) 3);
    }
}
