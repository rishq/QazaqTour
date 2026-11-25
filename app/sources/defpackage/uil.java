package defpackage;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class uil {
    public static zt9 a(File file) {
        ch10 ch10Var = (ch10) til.b.get(file.getAbsolutePath());
        if (ch10Var != null) {
            return new zt9(ch10Var);
        }
        return null;
    }
}
