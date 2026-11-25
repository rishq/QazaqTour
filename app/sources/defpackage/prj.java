package defpackage;

import com.qazaqtour.model.MapIdentifier;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public interface prj {
    static /* synthetic */ void f(prj prjVar, yrj yrjVar, boolean z, int i) {
        if ((i & 2) != 0) {
            z = false;
        }
        prjVar.c(yrjVar, z, ae0.Unknown);
    }

    void a(long j);

    void b(MapIdentifier mapIdentifier, String str);

    void c(yrj yrjVar, boolean z, ae0 ae0Var);

    void d(MapIdentifier mapIdentifier);

    void e(yrj yrjVar, Long l);

    void g(yrj yrjVar);
}
