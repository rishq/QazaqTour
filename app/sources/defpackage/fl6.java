package defpackage;

import java.util.Collection;
import java.util.Collections;
import java.util.EnumSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class fl6 {
    public static final Set a = Collections.unmodifiableSet(EnumSet.of(w14.PASSIVE_FOCUSED, w14.PASSIVE_NOT_FOCUSED, w14.LOCKED_FOCUSED, w14.LOCKED_NOT_FOCUSED));
    public static final Set b = Collections.unmodifiableSet(EnumSet.of(y14.CONVERGED, y14.UNKNOWN));
    public static final Set c;
    public static final Set d;

    static {
        u14 u14Var = u14.CONVERGED;
        u14 u14Var2 = u14.FLASH_REQUIRED;
        u14 u14Var3 = u14.UNKNOWN;
        Set setUnmodifiableSet = Collections.unmodifiableSet(EnumSet.of(u14Var, u14Var2, u14Var3));
        c = setUnmodifiableSet;
        EnumSet enumSetCopyOf = EnumSet.copyOf((Collection) setUnmodifiableSet);
        enumSetCopyOf.remove(u14Var2);
        enumSetCopyOf.remove(u14Var3);
        d = Collections.unmodifiableSet(enumSetCopyOf);
    }
}
