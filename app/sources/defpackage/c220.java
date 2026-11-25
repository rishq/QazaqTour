package defpackage;

import com.qazaqtour.model.MapIdentifier;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public interface c220 {
    default j120 a() {
        if (this instanceof b220) {
            return new j120(((b220) this).c);
        }
        if (this instanceof z120) {
            return new j120(((z120) this).c);
        }
        if (this instanceof a220) {
            return new j120(((a220) this).c);
        }
        if (equals(y120.a)) {
            return null;
        }
        k530.a();
        return null;
    }

    MapIdentifier b();
}
