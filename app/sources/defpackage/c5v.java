package defpackage;

import com.qazaqtour.model.MapIdentifier;
import kotlin.coroutines.h;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class c5v implements osy {
    public final qgn b;
    public final qgn c;
    public final mlw d;

    public c5v(qgn qgnVar, qgn qgnVar2, mlw mlwVar) {
        qgnVar.getClass();
        qgnVar2.getClass();
        mlwVar.getClass();
        this.b = qgnVar;
        this.c = qgnVar2;
        this.d = mlwVar;
    }

    @Override // defpackage.osy
    public final ycd a() {
        return new efb(cn1.i(this.c), (byte) 10);
    }

    @Override // defpackage.osy
    public final qgn c(MapIdentifier mapIdentifier) {
        return cn1.j(new nfd(cn1.i(this.b), cn1.i(this.c), new b5v(mapIdentifier, this, null)), h.b);
    }

    @Override // defpackage.osy
    public final ycd d() {
        return new efb(cn1.i(this.b), (byte) 9);
    }
}
