package defpackage;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public interface ng5 {
    Cfor a(ftr ftrVar);

    Cfor b(ftr ftrVar);

    default Object c(ftr ftrVar) {
        Cfor cforB = b(ftrVar);
        if (cforB == null) {
            return null;
        }
        return cforB.get();
    }

    default Set d(ftr ftrVar) {
        return (Set) a(ftrVar).get();
    }

    default Cfor e(Class cls) {
        return b(ftr.a(cls));
    }

    abo f(ftr ftrVar);

    default Object get(Class cls) {
        return c(ftr.a(cls));
    }
}
