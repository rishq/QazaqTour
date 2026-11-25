package defpackage;

import java.io.Serializable;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class yhe extends s4 implements Serializable {
    public static uhe g(s4 s4Var, s4 s4Var2, int i, c730 c730Var, Class cls) {
        return new uhe(s4Var, Collections.EMPTY_LIST, s4Var2, new the(i, c730Var, true), cls);
    }

    public static uhe h(s4 s4Var, Object obj, s4 s4Var2, int i, c730 c730Var, Class cls) {
        return new uhe(s4Var, obj, s4Var2, new the(i, c730Var, false), cls);
    }
}
