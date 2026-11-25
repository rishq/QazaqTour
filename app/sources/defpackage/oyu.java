package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class oyu implements aro {
    public final int b;
    public final List c;
    public Float d = null;
    public Float e = null;
    public byu f = null;
    public byu g = null;

    public oyu(int i, ArrayList arrayList) {
        this.b = i;
        this.c = arrayList;
    }

    @Override // defpackage.aro
    public final boolean e0() {
        return this.c.contains(this);
    }
}
