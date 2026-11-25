package defpackage;

import java.util.Collection;
import java.util.Iterator;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class s9t {
    public static final s9t RESOLVED;
    public static final s9t UNRESOLVED;
    public static final /* synthetic */ s9t[] b;

    static {
        s9t s9tVar = new s9t("UNRESOLVED", 0);
        UNRESOLVED = s9tVar;
        s9t s9tVar2 = new s9t("RESOLVED", 1);
        RESOLVED = s9tVar2;
        b = new s9t[]{s9tVar, s9tVar2};
    }

    public static final s9t a(boolean z) {
        return z ? RESOLVED : UNRESOLVED;
    }

    public static final s9t b(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            s9t s9tVarJ = ((i2) it.next()).J();
            s9t s9tVar = UNRESOLVED;
            if (s9tVarJ == s9tVar) {
                return s9tVar;
            }
        }
        return RESOLVED;
    }

    public static s9t valueOf(String str) {
        return (s9t) Enum.valueOf(s9t.class, str);
    }

    public static s9t[] values() {
        return (s9t[]) b.clone();
    }
}
