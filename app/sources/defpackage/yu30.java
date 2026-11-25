package defpackage;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class yu30 implements t74 {
    public final String b;
    public final Set c;

    public yu30(t74 t74Var) {
        String name = t74Var.getName();
        Set setG = t74Var.G();
        this.b = name;
        this.c = setG;
    }

    @Override // defpackage.t74
    public final Set G() {
        return this.c;
    }

    @Override // defpackage.t74
    public final String getName() {
        return this.b;
    }
}
