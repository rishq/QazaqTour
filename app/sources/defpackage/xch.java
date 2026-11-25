package defpackage;

import java.lang.reflect.Field;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class xch extends hvo {
    public final Field l;

    public xch(Field field) {
        field.getClass();
        this.l = field;
    }

    @Override // defpackage.hvo
    public final String q() {
        return bti.V(this.l);
    }
}
