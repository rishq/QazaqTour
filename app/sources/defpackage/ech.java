package defpackage;

import java.lang.reflect.Method;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class ech extends o2o {
    public final List r;

    public ech(Class cls) {
        cls.getClass();
        Method[] declaredMethods = cls.getDeclaredMethods();
        declaredMethods.getClass();
        this.r = w52.P(declaredMethods, new lff((byte) 7));
    }

    @Override // defpackage.o2o
    public final String t() {
        return CollectionsKt.b0(this.r, "", "<init>(", ")V", x4h.f, 24);
    }
}
