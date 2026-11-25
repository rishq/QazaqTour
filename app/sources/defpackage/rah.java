package defpackage;

import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class rah extends jah {
    public String i;
    public boolean j;

    @Override // defpackage.jah
    public final k9h M() {
        return new bah((LinkedHashMap) this.h);
    }

    @Override // defpackage.jah
    public final void P(k9h k9hVar, String str) {
        str.getClass();
        k9hVar.getClass();
        if (!this.j) {
            LinkedHashMap linkedHashMap = (LinkedHashMap) this.h;
            String str2 = this.i;
            if (str2 == null) {
                Intrinsics.l("tag");
                throw null;
            }
            linkedHashMap.put(str2, k9hVar);
            this.j = true;
            return;
        }
        if (k9hVar instanceof hah) {
            this.i = ((hah) k9hVar).k();
            this.j = false;
        } else {
            if (k9hVar instanceof bah) {
                throw ut3.L(dah.b);
            }
            if (k9hVar instanceof w8h) {
                throw ut3.L(y8h.b);
            }
            k530.a();
        }
    }
}
