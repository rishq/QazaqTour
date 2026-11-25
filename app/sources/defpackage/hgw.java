package defpackage;

import java.util.List;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class hgw {
    public final hb1 a;
    public final j210 b;
    public final oih c;

    public hgw(Object obj, List list) {
        this.a = cn3.a(list.indexOf(obj));
        uz6 uz6Var = wx9.a;
        this.b = uq50.o0(300, 0, uz6Var, 2);
        nih nihVar = new nih();
        nihVar.a = (short) 0;
        nihVar.a(1000, Float.valueOf(1.0f)).b = uz6Var;
        Unit unit = Unit.a;
        this.c = new oih(nihVar);
    }
}
