package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class div {
    public final whv a;
    public final kgl b;

    public div(civ civVar, kug kugVar) {
        this.a = civVar.d;
        List listJ = civ.j(4, civVar);
        this.b = new kgl(listJ.size());
        int size = listJ.size();
        for (int i = 0; i < size; i++) {
            civ civVar2 = (civ) listJ.get(i);
            if (kugVar.a(civVar2.f)) {
                this.b.a(civVar2.f);
            }
        }
    }

    public final kgl a() {
        return this.b;
    }

    public final whv b() {
        return this.a;
    }
}
