package defpackage;

import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class hn2 extends x3b {
    public static final hn2 h;
    public static final wra i;

    static {
        gn2 gn2Var = gn2.LocalTimerPreviews;
        mn3 mn3Var = nn3.Companion;
        h = new hn2("authorized-feature-previews-android", gn2Var, new x5b(new LinkedHashMap()), new n5b(m5b.Remote), "Authorized Feature Previews", 34);
        i = gn2.getEntries();
    }

    @Override // defpackage.x3b
    public final List b() {
        return i;
    }
}
