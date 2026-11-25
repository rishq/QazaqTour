package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class sj1 {
    public static final zbf a(a8v.a aVar) {
        int i = rj1.a[aVar.ordinal()];
        if (i == 1) {
            return zbf.Cover;
        }
        if (i == 2) {
            return zbf.Main;
        }
        if (i == 3) {
            return zbf.Sections;
        }
        if (i == 4) {
            return zbf.Trails;
        }
        if (i == 5) {
            return zbf.Recommendations;
        }
        k530.a();
        return null;
    }
}
