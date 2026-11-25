package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class c3p extends ut3 {
    public final String c;
    public final boolean d;

    public c3p(String str, boolean z) {
        Objects.requireNonNull(str, "name == null");
        this.c = str;
        this.d = z;
    }

    @Override // defpackage.ut3
    public final void S(v6t v6tVar, Object obj) {
        String string;
        if (obj == null || (string = obj.toString()) == null) {
            return;
        }
        v6tVar.c(this.c, string, this.d);
    }
}
